package audio;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import mld.semantic.MelodyProgram;
import mld.semantic.NativeProgram;

/** ROHM playback and replacement tones share the same 64 voices. */
final class NormalSynthRenderer implements SynthPass {
    private static final int BLOCK = NormalSynthVoice.BLOCK_FRAMES;
    private static final int CHANNELS = 16;
    private static final int DRUM_CHANNEL = 9;
    private static final int MAX_VOICES = 64;

    private final RohmToneBank tones;
    private final boolean replacementsOnly;
    private final long releaseFrame;
    private final long shiftMicros;
    private final List<Voice> block = new ArrayList<Voice>();
    private final Deque<SynthEvent> events = new ArrayDeque<SynthEvent>();
    private final List<Voice> active = new ArrayList<Voice>();
    private final Lane[] lanes = new Lane[CHANNELS];
    private int masterVolume;
    private int masterPan;
    private long frame;
    private long lastBlock = -1;
    private long soundEnd;

    private NormalSynthRenderer(RohmPresetBank bank, boolean replacementsOnly,
            long releaseFrame, long shiftMicros) {
        tones = new RohmToneBank(bank);
        this.replacementsOnly = replacementsOnly;
        this.releaseFrame = releaseFrame;
        this.shiftMicros = shiftMicros;
        resetControls();
    }

    static final class Plan implements SynthPass.Plan {
        private final RohmPresetBank bank;
        private final boolean replacementsOnly;
        private final List<SynthEvent> events;
        private final long frames;
        private final long releaseFrame;

        Plan(NativeProgram program, RohmPresetBank bank, boolean replacementsOnly, Set<Integer> orders) {
            this.bank = bank;
            this.replacementsOnly = replacementsOnly;
            releaseFrame = SynthEvent.blockFrameAt(
                    AudioPlaybackSource.playbackMicrosAt(program, program.semanticEndRawTick));
            events = SynthEvent.timeline(program, false, 0L, Integer.MAX_VALUE);
            NormalSynthRenderer scan = startPass(0L);
            scan.advance(null, 0L, Long.MAX_VALUE, 0L, replacementsOnly ? null : orders);
            frames = scan.soundEnd;
        }

        public long endFrameAt(long shiftMicros) {
            return AudioPlaybackSource.safeAdd(SynthEvent.blockFrameAt(shiftMicros), frames);
        }

        public NormalSynthRenderer startPass(long shiftMicros) {
            NormalSynthRenderer pass = new NormalSynthRenderer(bank, replacementsOnly, releaseFrame, shiftMicros);
            pass.events.addAll(events);
            return pass;
        }
    }

    static NormalSynthRenderer continuing(RohmPresetBank bank) {
        return new NormalSynthRenderer(bank, false, Long.MAX_VALUE, 0L);
    }

    public void addEvents(NativeProgram program, long micros, int lastTick) {
        events.addAll(SynthEvent.timeline(program, false, micros, lastTick));
    }

    public void collectNoteOrders(long endFrame, Set<Integer> orders) {
        while (!events.isEmpty() && events.getFirst().frame < endFrame) {
            SynthEvent event = events.removeFirst();
            if (event.machine != null) tones.apply(event.machine.rohm);
            if (event.note != null && event.note.noteOn && tones.select(event.note) != null) {
                orders.add(event.note.order);
            }
        }
    }

    static boolean hasReplacement(NativeProgram program) {
        for (MelodyProgram.NoteAction note : program.melody.noteActions) {
            if (note.noteOn && note.normalReplacementKey >= 0) return true;
        }
        return false;
    }

    public boolean canContinue(long start, long firstVoiceMicros) {
        return start >= SynthEvent.blockFrameAt(shiftMicros) + lastBlock;
    }

    public void mix(MfiAudioMixer.Buses buses, long start, long end, long firstVoiceMicros) {
        long shift = SynthEvent.blockFrameAt(shiftMicros);
        advance(buses, start - shift, end - shift, firstVoiceMicros, null);
    }

    private void advance(MfiAudioMixer.Buses buses, long start, long end, long firstVoiceMicros,
            Set<Integer> orders) {
        if (buses != null && lastBlock >= 0) mixBlock(buses, start, end, firstVoiceMicros);
        while (frame < end && (!events.isEmpty() || !active.isEmpty())) {
            if (active.isEmpty()) frame = Math.max(frame, events.getFirst().frame);
            if (frame >= end) break;
            block.clear();
            while (!events.isEmpty() && events.getFirst().frame <= frame) {
                SynthEvent event = events.removeFirst();
                if (event.machine != null) {
                    if (!replacementsOnly) tones.apply(event.machine.rohm);
                } else if (event.note != null) note(event, buses != null, orders);
                else control(event.control);
            }
            block.addAll(active);
            for (Iterator<Voice> iterator = active.iterator(); iterator.hasNext();) {
                Voice voice = iterator.next();
                if (!voice.renderBlock(buses != null)) iterator.remove();
                // Sustain can remain down when the linear program ends.
                else if (frame >= releaseFrame && events.isEmpty() && !voice.released) voice.release(false);
            }
            lastBlock = frame;
            frame += BLOCK;
            if (!block.isEmpty()) soundEnd = frame;
            if (buses != null) mixBlock(buses, start, end, firstVoiceMicros);
        }
    }

    // A transport read can end in the middle of a block, even after a voice stopped.
    private void mixBlock(MfiAudioMixer.Buses buses, long start, long end, long firstVoiceMicros) {
        long first = Math.max(start, lastBlock);
        long limit = Math.min(end, lastBlock + BLOCK);
        if (first >= limit) return;
        for (Voice voice : block) {
            if (AudioPlaybackSource.safeAdd(voice.micros, shiftMicros) >= firstVoiceMicros) {
                AudioPlaybackSource.mixSynth(buses, voice.buffer, voice.route, (int)(first - lastBlock),
                        (int)(first - start), (int)(limit - first));
            }
        }
    }

    private void note(SynthEvent event, boolean rendering, Set<Integer> orders) {
        MelodyProgram.NoteAction note = event.note;
        int channel = note.logicalChannel;
        if (channel < 0 || channel >= CHANNELS) return;
        Lane lane = lanes[channel];
        if (!note.noteOn) {
            for (Voice voice : active) {
                if (voice.channel == channel && voice.key == note.nativeKey && !voice.released) {
                    if (lane.sustain) voice.held = true;
                    else voice.release(false);
                }
            }
            return;
        }
        if (replacementsOnly && note.normalReplacementKey < 0) return;
        RohmToneBank.Tone tone = tones.select(note);
        if (tone == null) return;
        if (orders != null) orders.add(note.order);
        if (tone.drum) stopDrums(tone.key);
        startVoice(event, lane, tone, tone.first, rendering);
        if (tone.second != null) startVoice(event, lane, tone, tone.second, rendering);
    }

    // Stop related keys across all drum channels before starting either layer.
    private void stopDrums(int key) {
        int first = NormalSynthData.DRUM_CUT[key * 2];
        int second = NormalSynthData.DRUM_CUT[key * 2 + 1];
        for (Voice voice : active) {
            if (voice.drum && (voice.key == first || voice.key == second
                    || (voice.key == key && NormalSynthData.DRUM_RETRIGGER[key] != 0))) {
                voice.release(true);
            }
        }
    }

    private void startVoice(SynthEvent event, Lane lane, RohmToneBank.Tone tone,
            NormalSynthVoice.Region region, boolean rendering) {
        if (active.size() == MAX_VOICES) {
            Voice quietest = active.get(MAX_VOICES - 1);
            for (int i = MAX_VOICES - 2; i >= 0; i--) {
                Voice candidate = active.get(i);
                if (candidate.priority() < quietest.priority()) quietest = candidate;
            }
            active.remove(quietest);
            quietest.release(true);
            quietest.renderBlock(rendering);
            block.add(quietest);
        }
        MelodyProgram.NoteAction note = event.note;
        int level = level(lane, note.velocity);
        int pan = pan(lane, tone.drum, tone.key);
        NormalSynthVoice synth = new NormalSynthVoice(region, tone.key, lane.tuning, lane.modulation,
                side(level, 64 - pan), side(level, 64 + pan));
        active.add(new Voice(event, tone, synth));
    }

    private void control(MelodyProgram.NativeControl control) {
        int command = control.sourceCommand;
        int channel = control.logicalChannel;
        if (channel < 0) {
            if (command == 0xB0 || command == 0xBD) masterVolume = control.masterVolume;
            else if (command == 0xB1) masterPan = control.value - 64;
            else if (command == 0xBE || command == 0xBF) {
                for (Voice voice : active) voice.release(true);
                if (command == 0xBF) resetControls();
                return;
            } else return;
            for (Voice voice : active) updateGain(voice, lanes[voice.channel]);
            return;
        }
        if (channel >= CHANNELS) return;
        Lane lane = lanes[channel];
        MelodyProgram.ChannelSnapshot state = control.channel;
        switch (command) {
            case 0xE2:
            case 0xE6:
                lane.level = 2 * state.level;
                break;
            case 0xE3:
                lane.pan = 2 * state.pan - 64;
                break;
            case 0xE4:
            case 0xE8:
                lane.tuning = ((32 * state.pitchCoarse + state.pitchFine) * 8 - 256 - 8192)
                        * (state.pitchRange << 3);
                break;
            case 0xEA:
                lane.modulation = 2 * state.modulation;
                break;
            case 0xFF:
                lane.sustain = control.value >= 64;
                break;
            default:
                return;
        }
        for (Voice voice : active) {
            if (voice.channel != channel) continue;
            switch (command) {
                case 0xE2:
                case 0xE6:
                case 0xE3:
                    updateGain(voice, lane);
                    break;
                case 0xE4:
                case 0xE8:
                    voice.synth.pitch(lane.tuning);
                    break;
                case 0xEA:
                    voice.synth.modulation(lane.modulation);
                    break;
                case 0xFF:
                    if (!lane.sustain && voice.held) voice.release(false);
                    break;
                default:
                    throw new AssertionError(command);
            }
        }
    }

    private void updateGain(Voice voice, Lane lane) {
        int level = level(lane, voice.velocity);
        int pan = pan(lane, voice.drum, voice.key);
        voice.synth.gain(side(level, 64 - pan), side(level, 64 + pan));
    }

    private int level(Lane lane, int velocity) {
        int[] gain = NormalSynthData.GAIN;
        int result = NormalSynthVoice.q15(gain[velocity], gain[64]);
        result = NormalSynthVoice.q15(result, gain[127]);
        result = NormalSynthVoice.q15(result, gain[127]);
        result = NormalSynthVoice.q15(result, gain[masterVolume]);
        result = NormalSynthVoice.q15(result, gain[lane.level]);
        return NormalSynthVoice.q15(result, gain[127]);
    }

    private int pan(Lane lane, boolean drum, int key) {
        int offset = drum && key >= 35 && key <= 81 ? NormalSynthData.DRUM_PAN[key - 35] - 64 : 0;
        return Math.max(-64, Math.min(63, masterPan + lane.pan + offset));
    }

    private static int side(int level, int pan) {
        return NormalSynthVoice.q15(level, NormalSynthData.PAN[pan]) >> 1;
    }

    private void resetControls() {
        for (int i = 0; i < CHANNELS; i++) lanes[i] = new Lane();
        masterVolume = 100;
        masterPan = 0;
    }

    private static final class Lane {
        int level = 126;
        int pan;
        int tuning;
        int modulation;
        boolean sustain;
    }

    private static final class Voice {
        final long micros;
        final int channel;
        final int key;
        final boolean drum;
        final int velocity;
        final int route;
        final NormalSynthVoice synth;
        boolean held;
        boolean released;
        private int[] buffer;

        Voice(SynthEvent event, RohmToneBank.Tone tone, NormalSynthVoice synth) {
            micros = event.micros;
            channel = event.note.logicalChannel;
            key = tone.key;
            drum = tone.drum;
            velocity = event.note.velocity;
            route = event.note.synthRoute;
            this.synth = synth;
        }

        void release(boolean forced) {
            synth.release(forced);
            held = false;
            released = true;
        }

        int priority() {
            return synth.priority() + (channel == 0 || channel == DRUM_CHANNEL ? 8192 : 0);
        }

        boolean renderBlock(boolean rendering) {
            if (rendering) {
                if (buffer == null) buffer = new int[BLOCK * 2];
                else Arrays.fill(buffer, 0);
            }
            return synth.renderBlock(buffer, 0);
        }
    }
}
