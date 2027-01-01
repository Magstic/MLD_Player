package audio;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Deque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;

import mld.semantic.FtPatchCommand;
import mld.semantic.MachineSynthCommand;
import mld.semantic.MachineSynthCommand.FtAuxiliaryVoice;
import mld.semantic.MachineSynthCommand.FtPatchBinding;
import mld.semantic.MachineSynthCommand.FtVelocityControl;
import mld.semantic.MelodyProgram;
import mld.semantic.NativeProgram;
import mld.semantic.TimingModel;

/** Executes FT tone edits and independent auxiliary lanes on the shared PCM timeline. */
final class FtSynthRenderer implements SynthPass {
    private static final int BLOCK = FtSynthVoice.BLOCK_FRAMES;
    private static final long BLOCK_MICROS = BLOCK * 1000000L / AudioPlaybackSource.NATIVE_SAMPLE_RATE;
    private static final int MAX_VOICES = 96;
    private static final int MAX_DELAYED_ACTIONS = 140;
    private static final int MAIN_CHANNELS = 16;

    private enum Mode { PROBE, MEASURE, OFFLINE, PLAYBACK, CONTINUING }

    private final Mode mode;
    private final List<AudioPlaybackSource.Voice> rendered;
    private final List<Long> voiceEnds;
    private final long shiftMicros;
    private final Deque<SynthEvent> events = new ArrayDeque<SynthEvent>();
    private final FtSynthPatch.Wave[] waves = new FtSynthPatch.Wave[16];
    private final Tone[] tones = new Tone[16];
    private final Map<Integer, Integer> bindings = new HashMap<Integer, Integer>();
    private final Aux[] auxiliary = new Aux[4];
    private final Lane[] channels = new Lane[MAIN_CHANNELS];
    private final List<Voice> active = new ArrayList<Voice>();
    private final PriorityQueue<Delayed> queue = new PriorityQueue<Delayed>(
            Comparator.comparingLong((Delayed n) -> n.frame)
                    .thenComparingInt(n -> n.slot).thenComparingInt(n -> n.event.order));
    private int masterVolume = 127;
    private int masterPan;
    private long frame;
    private long discardBefore;
    private long skipBeforeMicros;
    private int nextVoice;

    static FtSynthRenderer probe() {
        return new FtSynthRenderer(Mode.PROBE, null, null, 0L);
    }

    static FtSynthRenderer continuing() {
        return new FtSynthRenderer(Mode.CONTINUING, new ArrayList<AudioPlaybackSource.Voice>(), null, 0L);
    }

    private FtSynthRenderer(Mode mode, List<AudioPlaybackSource.Voice> rendered,
            List<Long> voiceEnds, long shiftMicros) {
        this.mode = mode;
        this.rendered = rendered;
        this.voiceEnds = voiceEnds;
        this.shiftMicros = shiftMicros;
        for (int i = 0; i < tones.length; i++) tones[i] = new Tone();
        resetChannels();
    }

    /** The same events drive the duration scan and each independent playback pass. */
    static final class Plan implements SynthPass.Plan {
        private final List<SynthEvent> events;
        private final List<Long> voiceEnds = new ArrayList<Long>();
        private final long endMicros;

        Plan(NativeProgram program, Set<Integer> replacedNoteOrders) {
            events = SynthEvent.timeline(program, true, 0L, Integer.MAX_VALUE);
            FtSynthRenderer scan = new FtSynthRenderer(Mode.MEASURE, null, voiceEnds, 0L);
            scan.events.addAll(events);
            scan.advance(Long.MAX_VALUE, replacedNoteOrders);
            long last = 0L;
            for (long end : voiceEnds) last = Math.max(last, end);
            endMicros = last;
        }

        public long endFrameAt(long shiftMicros) {
            return SynthEvent.blockFrameAt(AudioPlaybackSource.safeAdd(shiftMicros, endMicros));
        }

        public FtSynthRenderer startPass(long shiftMicros) {
            FtSynthRenderer pass = new FtSynthRenderer(Mode.PLAYBACK, new ArrayList<AudioPlaybackSource.Voice>(),
                    voiceEnds, shiftMicros);
            pass.events.addAll(events);
            return pass;
        }
    }

    private static boolean hasFtCommands(NativeProgram program) {
        if (program.melody.noteActions.isEmpty()) return false;
        for (MachineSynthCommand command : program.melody.machineSynthCommands) {
            if (command.ftEffect == MachineSynthCommand.FtEffect.BIND_PATCH
                    || (command.auxiliaryVoice != null && command.auxiliaryVoice.enabled)
                    || (command.velocityControl != null && command.velocityControl.enabled)) {
                return true;
            }
        }
        return false;
    }

    static boolean hasFtSound(NativeProgram program) {
        if (!hasFtCommands(program)) return false;
        FtSynthRenderer probe = probe();
        probe.addEvents(program, 0, Integer.MAX_VALUE);
        return probe.advance(Long.MAX_VALUE, null);
    }

    static void render(NativeProgram program, List<AudioPlaybackSource.Voice> voices, Set<Integer> replacedNoteOrders) {
        FtSynthRenderer renderer = new FtSynthRenderer(Mode.OFFLINE, voices, null, 0L);
        renderer.addEvents(program, 0, Integer.MAX_VALUE);
        renderer.advance(Long.MAX_VALUE, replacedNoteOrders);
    }

    public void addEvents(NativeProgram program, long startMicros, int lastRawTick) {
        events.addAll(SynthEvent.timeline(program, true, startMicros, lastRawTick));
    }

    public void collectNoteOrders(long end, Set<Integer> orders) {
        advance(end, orders);
    }

    public boolean canContinue(long start, long firstVoiceMicros) {
        return start >= discardBefore && firstVoiceMicros >= skipBeforeMicros;
    }

    public void mix(MfiAudioMixer.Buses buses, long start, long end, long firstVoiceMicros) {
        discardBefore = start;
        if (mode == Mode.PLAYBACK) skipBeforeMicros = firstVoiceMicros;
        for (Voice voice : active) voice.discardBefore(start);
        advance(end - SynthEvent.blockFrameAt(shiftMicros), null);
        AudioPlaybackSource.mixFinishedVoices(rendered, buses, start, end, firstVoiceMicros);
        for (Voice voice : active) {
            long first = Math.max(start, voice.frame);
            long last = Math.min(end, voice.frame + voice.frameCount);
            if (first < last && voice.micros >= firstVoiceMicros)
                mixFrames(buses, voice.buffer, voice.route, (int)(first - voice.frame),
                        (int)(first - start), (int)(last - first));
        }
    }

    // Store two signed 16-bit samples per stereo frame and restore the FT bus scale during mixing.
    private static void mixFrames(MfiAudioMixer.Buses buses, int[] frames, int route,
            int sourceIndex, int targetIndex, int count) {
        int stored = Math.min(count, Math.max(0, frames.length - sourceIndex));
        for (int i = 0; i < stored; i++) {
            int stereo = frames[sourceIndex + i];
            buses.add(targetIndex + i, route, ((short)stereo) << 7, (stereo >> 16) << 7);
        }
        for (int i = stored; i < count; i++) {
            buses.add(targetIndex + i, route, 0, 0);
        }
    }

    private boolean advance(long end, Set<Integer> noteOrders) {
        boolean finish = mode != Mode.CONTINUING && mode != Mode.PROBE;
        while (frame < end && (!events.isEmpty() || !queue.isEmpty() || !active.isEmpty())) {
            if (active.isEmpty()) {
                long next = events.isEmpty() ? Long.MAX_VALUE : events.getFirst().frame;
                if (!queue.isEmpty()) next = Math.min(next, queue.peek().frame);
                frame = Math.max(frame, next);
            }
            if (frame >= end) break;
            while (!events.isEmpty() && events.getFirst().frame <= frame) {
                SynthEvent event = events.removeFirst();
                if (event.machine != null) {
                    machine(event.machine);
                } else {
                    int channel = event.channel();
                    if (channel >= 0 && channel < MAIN_CHANNELS) {
                        if (dispatch(event, channel, channels[channel], null, frame, event.micros, noteOrders)) return true;
                        enqueue(event.timing, event, channel, frame);
                    } else if (channel < 0 && event.control != null) {
                        globalControl(event.control);
                    }
                }
            }
            while (!queue.isEmpty() && queue.peek().frame <= frame) {
                Delayed delayed = queue.remove();
                Aux aux = auxiliary[delayed.slot];
                long micros = delayed.event.micros % BLOCK_MICROS + frame / BLOCK * BLOCK_MICROS;
                if (dispatch(delayed.event, MAIN_CHANNELS + delayed.slot, aux.lane, aux.spec, frame, micros, noteOrders)) {
                    return true;
                }
            }
            for (Iterator<Voice> iterator = active.iterator(); iterator.hasNext();) {
                Voice voice = iterator.next();
                if (mode == Mode.MEASURE || voice.micros < skipBeforeMicros || voice.endFrame <= discardBefore) {
                    voice.synth.advanceEnvelopeBlock();
                } else {
                    voice.renderBlock(frame + voice.frameOffset, discardBefore);
                }
                if (!voice.synth.isActive()) {
                    finishVoice(voice, frame + BLOCK);
                    iterator.remove();
                }
            }
            if (finish && events.isEmpty() && queue.isEmpty()) {
                // A final sustain control has no future gate event to release its held keys.
                for (Voice voice : active) {
                    if (!voice.released) voice.release(false);
                }
            }
            frame += BLOCK;
        }
        return false;
    }

    private void finishVoice(Voice voice, long endFrame) {
        if (mode == Mode.MEASURE) {
            // Retain the original sub-block time so repeated passes round exactly once.
            long duration = (endFrame - voice.frame) / BLOCK * BLOCK_MICROS;
            voiceEnds.set(voice.index, AudioPlaybackSource.safeAdd(voice.micros, duration));
        } else if (mode == Mode.OFFLINE || voice.frameCount > 0) {
            rendered.add(voice.freeze());
        }
    }

    private void machine(MachineSynthCommand command) {
        switch (command.ftEffect) {
            case WAVE_CLEAR:
                Arrays.fill(waves, null);
                break;
            case WAVE_DEFINE:
            case WAVE_APPEND:
                int waveId = command.waveform.waveId;
                if (waveId < waves.length && command.waveformUpdate != null) {
                    if (command.waveformUpdate.invalidated) {
                        waves[waveId] = null;
                    } else if (command.ftEffect == MachineSynthCommand.FtEffect.WAVE_DEFINE) {
                        waves[waveId] = FtSynthPatch.Wave.allocate(command.waveform);
                    } else if (waves[waveId] != null) {
                        command.waveform.copySamplesTo(waves[waveId].samples,
                                command.waveformUpdate.offset, command.waveformUpdate.count);
                    }
                }
                break;
            case PATCH_PARAMETERS:
                edit(command.patchCommand);
                for (Voice voice : active) {
                    if (voice.tone == command.patchCommand.slot) {
                        voice.synth.refreshPatch(tones[voice.tone].patch, voice.modulation);
                    }
                }
                break;
            case BIND_PATCH:
            case UNBIND_PATCH:
                binding(command);
                break;
            case AUXILIARY_VOICE:
                int slot = command.auxiliaryVoice.slot;
                if (command.auxiliaryVoice.releaseExisting) {
                    queue.removeIf(delayed -> delayed.slot == slot);
                    for (Voice voice : active) {
                        if (voice.channel == MAIN_CHANNELS + slot) voice.release(true);
                    }
                }
                if (command.auxiliaryVoice.enabled) {
                    auxiliary[slot] = new Aux(command.auxiliaryVoice, channels[command.auxiliaryVoice.sourceChannel]);
                } else if (auxiliary[slot] != null) {
                    auxiliary[slot].enabled = false;
                }
                break;
            case VELOCITY_CONTROL:
                channels[command.velocityControl.channel].velocityControl = command.velocityControl;
                break;
            default:
                break;
        }
    }

    private void binding(MachineSynthCommand command) {
        FtPatchBinding binding = command.patchBinding;
        if (binding.patchSlot >= tones.length || !tones[binding.patchSlot].initialized()) return;
        int key = bindingKey(binding.kind, binding.program, binding.note);
        if (command.ftEffect == MachineSynthCommand.FtEffect.UNBIND_PATCH) {
            bindings.remove(key);
        } else if (bindings.size() < 16 || bindings.containsKey(key)) {
            bindings.put(key, binding.patchSlot);
        }
    }

    private void edit(FtPatchCommand command) {
        Tone tone = tones[command.slot];
        for (FtPatchCommand.Edit edit : command.edits) {
            switch (edit.operation) {
                case RESET:
                    tone.patch = new FtSynthPatch();
                    tone.preset = null;
                    tone.sourceWave = -1;
                    tone.secondTone = -1;
                    break;
                case RESTORE_PRESET:
                    if (tone.preset != null) tone.restorePreset();
                    break;
                case SELECT_SOURCE:
                    if (edit.value(0) == 1) {
                        int id = edit.value(1);
                        tone.sourceWave = id < waves.length && waves[id] != null ? id : -1;
                        tone.preset = null;
                        if (tone.sourceWave >= 0) {
                            tone.patch.first = tone.patch.first.withSamples(waves[id]);
                            tone.patch.fixedKey = -1;
                        }
                    } else {
                        tone.sourceWave = -1;
                        tone.preset = FtPresetBank.bundled().lookup(edit.value(1), edit.value(2), edit.value(3));
                        if (tone.preset != null) {
                            tone.presetOscillator = edit.value(4);
                            tone.restorePreset();
                        }
                    }
                    break;
                case SELECT_SECOND:
                    tone.secondTone = edit.value(0);
                    break;
                default:
                    tone.patch.apply(edit);
                    break;
            }
        }
    }

    private FtSynthPatch customTone(int slot) {
        Tone tone = tones[slot];
        if (!tone.initialized() || (tone.sourceWave >= 0 && waves[tone.sourceWave] == null)) return null;
        FtSynthPatch patch = tone.patch.copy();
        if (tone.secondTone >= 0) {
            Tone second = tones[tone.secondTone];
            if (second.sourceWave >= 0 && waves[second.sourceWave] == null) return null;
            patch.second = second.patch.first;
        }
        return patch;
    }

    private void enqueue(TimingModel timing, SynthEvent event, int channel, long frame) {
        if (event.control != null && !supportsAuxiliaryControl(event.control.sourceCommand)) return;
        TimingModel.Point current = null;
        for (int slot = 0; slot < auxiliary.length; slot++) {
            Aux aux = auxiliary[slot];
            if (aux == null || !aux.enabled || aux.spec.sourceChannel != channel) continue;
            if (current == null) {
                current = timing.points.get(0);
                for (TimingModel.Point point : timing.points) {
                    if (point.rawTick > event.tick) break;
                    current = point;
                }
            }
            long mpqn = current.synthetic ? 500000L : 60000000L / current.tempo;
            long blocks = (aux.spec.delayTicks * mpqn) / (BLOCK_MICROS * current.timebase);
            if (queue.size() == MAX_DELAYED_ACTIONS) {
                Delayed expired = null;
                for (Delayed pending : queue) {
                    if (pending.slot == slot && (expired == null || queue.comparator().compare(pending, expired) < 0)) {
                        expired = pending;
                    }
                }
                if (expired == null) continue;
                queue.remove(expired);
            }
            queue.add(new Delayed(frame + blocks * BLOCK, slot, event));
        }
    }

    private static boolean supportsAuxiliaryControl(int code) {
        return code == 0xBA || code == 0xFF || (code >= 0xE0 && code <= 0xEA && code != 0xE5 && code != 0xE9);
    }

    private boolean dispatch(SynthEvent event, int channel, Lane lane, FtAuxiliaryVoice aux,
            long frame, long micros, Set<Integer> noteOrders) {
        if (event.control != null) {
            channelControl(event.control, channel, lane, aux);
            return false;
        }
        MelodyProgram.NoteAction note = event.note;
        int key = (note.channel.percussion ? 35 : 45) + note.pitchOffset;
        if (!note.noteOn) {
            for (Voice voice : active) {
                if (voice.channel == channel && voice.key == key && !voice.released) {
                    if (lane.sustain) voice.held = true;
                    else voice.release(false);
                }
            }
            return false;
        }
        int kind = aux == null ? note.channel.nativeKind : lane.kind;
        int program = aux == null ? note.channel.nativeValue : lane.program;
        int sub = aux == null ? note.channel.nativeSub : lane.sub;
        boolean percussion = (kind & 1) == 0;
        int selectedKey = percussion ? key : -1;
        Integer slot = sub == 0 ? bindings.get(bindingKey(kind, program, selectedKey)) : null;
        FtSynthPatch patch = slot == null || (!percussion && (key < 21 || key > 120)) ? null : customTone(slot);
        int tone = patch == null ? -1 : slot;
        if (patch == null && kind != 255
                && (aux != null || (!percussion && lane.hasVelocityControl()))) {
            patch = FtPresetBank.bundled().lookup(kind, program, key);
        }
        if (patch == null) return false;
        if (aux == null && noteOrders != null) noteOrders.add(note.order);
        if (mode == Mode.PROBE) return noteOrders == null;
        for (Voice voice : active) {
            if (voice.channel == channel && voice.key == key && !voice.released) voice.release(true);
        }
        int synthKey = tone >= 0 && percussion ? 60 : key;
        FtSynthVoice synth = new FtSynthVoice(patch, synthKey, lane.tuning(aux), lane.modulation);
        applyGain(synth, lane, lane.velocity(note.velocity, key, percussion));
        if (active.size() == MAX_VOICES) finishVoice(active.remove(0), frame);
        int route = aux == null ? note.synthRoute : 0;
        Voice voice = new Voice(frame, micros, shiftMicros, channel, key, note.velocity,
                percussion, tone, lane, synth, route);
        // Auxiliary notes can share an event. Pair starts and ends in dispatch order.
        if (mode == Mode.MEASURE) {
            voice.index = voiceEnds.size();
            voiceEnds.add(0L);
        } else if (mode == Mode.PLAYBACK) {
            // A clock correction may start inside a held note. Rebuild its filter
            // history, but skip the waveforms of notes that have already ended.
            long end = voiceEnds.get(nextVoice++);
            voice.endFrame = SynthEvent.blockFrameAt(AudioPlaybackSource.safeAdd(shiftMicros, end));
        }
        active.add(voice);
        return false;
    }

    private void globalControl(MelodyProgram.NativeControl control) {
        switch (control.sourceCommand) {
            case 0xB0:
            case 0xBD:
                masterVolume = control.masterVolume;
                break;
            case 0xB1:
                masterPan = control.value - 64;
                break;
            case 0xBE:
            case 0xBF:
                for (Voice voice : active) voice.release(true);
                queue.clear();
                if (control.sourceCommand == 0xBF) {
                    resetChannels();
                    Arrays.fill(auxiliary, null);
                    bindings.clear();
                    masterVolume = 127;
                    masterPan = 0;
                }
                return;
            default:
                return;
        }
        for (Voice voice : active) {
            applyGain(voice.synth, voice.lane, voice.lane.velocity(voice.velocity, voice.key, voice.percussion));
        }
    }

    private void channelControl(
            MelodyProgram.NativeControl control, int channel, Lane lane, FtAuxiliaryVoice aux) {
        MelodyProgram.ChannelSnapshot state = control.channel;
        switch (control.sourceCommand) {
            case 0xBA:
            case 0xE0:
            case 0xE1:
                if (control.sourceCommand == 0xE0 || state.mode == 1) lane.patch(state, aux);
                return;
            case 0xE2:
            case 0xE6:
                lane.level = 2 * state.level;
                if (aux != null) lane.level = lane.level * aux.levelNumerator / 127;
                break;
            case 0xE3:
                lane.pan = clamp(2 * state.pan + (aux == null ? 0 : aux.panOffset)) - 64;
                break;
            case 0xE4:
            case 0xE8:
                lane.bend = (32 * state.pitchCoarse + state.pitchFine) * 8 - 256 - 8192;
                break;
            case 0xE7:
                lane.range = state.pitchRange;
                return;
            case 0xEA:
                lane.modulation = clamp(2 * state.modulation + (aux == null ? 0 : aux.modulationOffset));
                break;
            case 0xFF:
                lane.sustain = control.value >= 64;
                break;
            default:
                return;
        }
        for (Voice voice : active) {
            if (voice.channel != channel) continue;
            switch (control.sourceCommand) {
                case 0xE2:
                case 0xE6:
                case 0xE3:
                    applyGain(voice.synth, lane, lane.velocity(voice.velocity, voice.key, voice.percussion));
                    break;
                case 0xE4:
                case 0xE8:
                    if (!voice.released) voice.synth.pitch(lane.tuning(aux));
                    break;
                case 0xEA:
                    voice.modulation = lane.modulation;
                    voice.synth.modulation(lane.modulation);
                    break;
                case 0xFF:
                    if (!lane.sustain && voice.held) voice.release(false);
                    break;
                default:
                    break;
            }
        }
    }

    private void applyGain(FtSynthVoice synth, Lane lane, int velocity) {
        int[] gain = FtSynthTables.GAIN;
        int[] pan = FtSynthTables.PAN;
        int level = (gain[127] * gain[lane.level]) >> 15;
        level = (level * gain[velocity]) >> 15;
        level = (level * gain[127]) >> 15;
        level = (level * gain[masterVolume]) >> 15;
        level = (level * gain[64]) >> 15;
        int left = (level * pan[64 - masterPan]) >> 15;
        int right = (level * pan[64 + masterPan]) >> 15;
        synth.gain(2 * ((left * pan[64 - lane.pan]) >> 15), 2 * ((right * pan[64 + lane.pan]) >> 15));
    }

    private void resetChannels() {
        for (int i = 0; i < channels.length; i++) channels[i] = new Lane();
    }

    private static int bindingKey(int kind, int program, int note) {
        return (kind << 16) | (program << 8) | (note & 255);
    }

    private static int clamp(int value) {
        return Math.max(0, Math.min(127, value));
    }

    private static final class Delayed {
        final long frame;
        final int slot;
        final SynthEvent event;

        Delayed(long frame, int slot, SynthEvent event) {
            this.frame = frame;
            this.slot = slot;
            this.event = event;
        }
    }

    private static final class Tone {
        FtSynthPatch patch = new FtSynthPatch();
        int sourceWave = -1;
        int secondTone = -1;
        FtSynthPatch preset;
        int presetOscillator;

        boolean initialized() {
            return sourceWave >= 0 || preset != null;
        }

        void restorePreset() {
            patch = preset.copy();
            patch.first = presetOscillator == 0 ? preset.first : preset.second;
            patch.firstGain = 511;
            patch.second = FtSynthPatch.SILENT_WAVE;
            patch.secondGain = 0;
        }
    }

    private static final class Lane {
        int kind = 125;
        int program;
        int sub;
        int level = 100;
        int pan;
        int bend;
        int range = 2;
        int modulation;
        boolean sustain;
        FtVelocityControl velocityControl;

        void patch(MelodyProgram.ChannelSnapshot state, FtAuxiliaryVoice aux) {
            kind = state.nativeKind;
            program = state.nativeValue;
            sub = state.nativeSub;
            applyOverride(aux);
        }

        void applyOverride(FtAuxiliaryVoice aux) {
            if (aux != null && aux.patchKind >= 0) {
                kind = aux.patchKind;
                program = aux.patchProgram;
                sub = 0;
            }
        }

        int tuning(FtAuxiliaryVoice aux) {
            if (aux == null) return (bend * range) << 3;
            int offset = (1000 * aux.tuningOffset / 3125) << 8;
            int combined = Math.max(-8192, Math.min(8191, (bend * range + offset) / 24));
            return combined * 192;
        }

        int velocity(int original, int key, boolean percussion) {
            if (percussion || !hasVelocityControl()) return original;
            int offset = (velocityControl.referenceNote - key) * velocityControl.slope64;
            return clamp(original + ((offset + 32) >> 6));
        }

        boolean hasVelocityControl() {
            return velocityControl != null && velocityControl.enabled;
        }
    }

    private static final class Aux {
        final FtAuxiliaryVoice spec;
        final Lane lane = new Lane();
        boolean enabled = true;

        Aux(FtAuxiliaryVoice spec, Lane source) {
            this.spec = spec;
            lane.kind = source.kind;
            lane.program = source.program;
            lane.sub = source.sub;
            lane.applyOverride(spec);
            lane.level = source.level * spec.levelNumerator / 127;
            lane.pan = clamp(source.pan + 64 + spec.panOffset) - 64;
            lane.bend = source.bend;
            lane.range = source.range;
            lane.modulation = clamp(source.modulation + spec.modulationOffset);
            lane.sustain = source.sustain;
            lane.velocityControl = source.velocityControl;
        }
    }

    private static final class Voice {
        private static final int[] EMPTY = new int[0];

        long frame;
        final long micros;
        final long frameOffset;
        int index;
        long endFrame = Long.MAX_VALUE;
        final int channel;
        final int key;
        final int velocity;
        final boolean percussion;
        final int tone;
        final FtSynthVoice synth;
        final Lane lane;
        final int route;
        int modulation;
        boolean held;
        boolean released;
        int[] buffer = EMPTY;
        int frameCount;

        Voice(long frame, long micros, long shiftMicros, int channel, int key, int velocity, boolean percussion,
                int tone, Lane lane, FtSynthVoice synth, int route) {
            this.micros = AudioPlaybackSource.safeAdd(micros, shiftMicros);
            this.frame = shiftMicros == 0L ? frame : SynthEvent.blockFrameAt(this.micros);
            this.frameOffset = this.frame - frame;
            this.channel = channel;
            this.key = key;
            this.velocity = velocity;
            this.percussion = percussion;
            this.tone = tone;
            this.lane = lane;
            this.modulation = lane.modulation;
            this.synth = synth;
            this.route = route;
        }

        void release(boolean forced) {
            synth.release(forced);
            held = false;
            released = true;
        }

        void discardBefore(long start) {
            int skip = (int)Math.min(frameCount, Math.max(0, start - frame));
            if (skip == 0) return;
            System.arraycopy(buffer, skip, buffer, 0, frameCount - skip);
            frame += skip;
            frameCount -= skip;
        }

        void renderBlock(long blockFrame, long discardBefore) {
            if (blockFrame + BLOCK <= discardBefore) {
                for (int i = 0; i < BLOCK; i++) synth.nextFrame((i + 120) & (BLOCK - 1));
                return;
            }
            if (frameCount == 0) frame = blockFrame;
            int size = frameCount + BLOCK;
            if (size > buffer.length) buffer = Arrays.copyOf(buffer, Math.max(size, buffer.length * 2));
            for (int i = 0; i < BLOCK; i++) {
                buffer[frameCount++] = synth.nextFrame((i + 120) & (BLOCK - 1));
            }
        }

        AudioPlaybackSource.Voice freeze() {
            // Keep the full release length in the schedule. Trailing zero samples need no storage.
            int stored = frameCount;
            while (stored > 0 && buffer[stored - 1] == 0) stored--;
            return new RenderedVoice(micros, frame, frameCount, Arrays.copyOf(buffer, stored), route);
        }
    }

    private static final class RenderedVoice extends AudioPlaybackSource.Voice {
        private final int[] frames;
        private final int route;

        RenderedVoice(long micros, long frame, int frameCount, int[] frames, int route) {
            super(micros, frame, frameCount, BLOCK);
            this.frames = frames;
            this.route = route;
        }

        @Override
        void mix(MfiAudioMixer.Buses buses, int sourceIndex, int targetIndex, int count) {
            mixFrames(buses, frames, route, sourceIndex, targetIndex, count);
        }
    }
}
