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

/** Renders the factory instruments selected by normal-synth replacement keys. */
final class NormalSynthRenderer {
    private static final int BLOCK = NormalSynthVoice.BLOCK_FRAMES;
    private static final int CHANNELS = 16;
    private static final int DRUM_CHANNEL = 9;
    private static final int MAX_VOICES = 64;

    private final List<AudioPlaybackSource.Voice> rendered;
    private final Deque<SynthEvent> events = new ArrayDeque<SynthEvent>();
    private final List<Voice> active = new ArrayList<Voice>();
    private final Lane[] lanes = new Lane[CHANNELS];
    private int masterVolume;
    private int masterPan;
    private long frame;

    NormalSynthRenderer(List<AudioPlaybackSource.Voice> rendered) {
        this.rendered = rendered;
        resetControls();
    }

    static boolean hasReplacement(NativeProgram program) {
        for (MelodyProgram.NoteAction note : program.melody.noteActions) {
            if (note.noteOn && note.normalReplacementKey >= 0) return true;
        }
        return false;
    }

    static void collectReplacedOrders(NativeProgram program, Set<Integer> replacedOrders) {
        for (MelodyProgram.NoteAction note : program.melody.noteActions) {
            if (note.noteOn && note.normalReplacementKey >= 0) replacedOrders.add(note.order);
        }
    }

    void enqueue(NativeProgram program, long startMicros, int lastRawTick) {
        events.addAll(SynthEvent.timeline(program, false, startMicros, lastRawTick));
    }

    void renderUntil(long endFrame) {
        while (frame < endFrame && (!events.isEmpty() || !active.isEmpty())) {
            if (active.isEmpty()) frame = Math.max(frame, SynthEvent.normalFrameAt(events.getFirst().micros));
            if (frame >= endFrame) return;
            while (!events.isEmpty() && SynthEvent.normalFrameAt(events.getFirst().micros) <= frame) {
                SynthEvent event = events.removeFirst();
                if (event.note != null) note(event, frame);
                else control(event.control);
            }
            for (Iterator<Voice> iterator = active.iterator(); iterator.hasNext();) {
                Voice voice = iterator.next();
                if (!voice.renderBlock()) {
                    rendered.add(voice.freeze());
                    iterator.remove();
                }
            }
            frame += BLOCK;
        }
    }

    void mix(MfiAudioMixer.Buses buses, long start, long end, long firstVoiceMicros) {
        renderUntil(end);
        for (Iterator<AudioPlaybackSource.Voice> iterator = rendered.iterator(); iterator.hasNext();) {
            AudioPlaybackSource.Voice voice = iterator.next();
            if (voice.startFrame + voice.frameCount <= start) iterator.remove();
            else if (voice.startMicros >= firstVoiceMicros) AudioPlaybackSource.mixVoice(
                    buses, start, end, voice, voice.startFrame);
        }
        for (Voice voice : active) {
            if (voice.micros >= firstVoiceMicros) voice.mix(buses, start, end);
        }
    }

    private void note(SynthEvent event, long frame) {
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
        int key = note.normalReplacementKey;
        if (key < 0) return;
        if (channel == DRUM_CHANNEL) {
            for (NormalSynthVoice.Region region : Presets.DRUM) {
                startVoice(event, frame, lane, region, key);
            }
        } else if (key >= 9) {
            for (NormalSynthVoice.Region region : Presets.PIANO) {
                if (key <= region.highestKey) {
                    startVoice(event, frame, lane, region, key);
                    break;
                }
            }
        }
    }

    private void startVoice(SynthEvent event, long frame, Lane lane, NormalSynthVoice.Region region, int key) {
        if (active.size() == MAX_VOICES) {
            Voice quietest = active.get(MAX_VOICES - 1);
            for (int i = MAX_VOICES - 2; i >= 0; i--) {
                Voice candidate = active.get(i);
                if (candidate.priority() < quietest.priority()) quietest = candidate;
            }
            active.remove(quietest);
            quietest.release(true);
            quietest.renderBlock();
            rendered.add(quietest.freeze());
        }
        MelodyProgram.NoteAction note = event.note;
        int level = level(lane, note.velocity);
        int pan = pan(lane);
        NormalSynthVoice synth = new NormalSynthVoice(region, key, lane.tuning, lane.modulation,
                side(level, 64 - pan), side(level, 64 + pan));
        active.add(new Voice(event, frame, key, synth));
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
        int pan = pan(lane);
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

    private int pan(Lane lane) {
        return Math.max(-64, Math.min(63, masterPan + lane.pan));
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

    private static final class Presets {
        static final NormalSynthVoice.Region[] PIANO = NormalSynthData.piano();
        static final NormalSynthVoice.Region[] DRUM = NormalSynthData.bassDrum();
    }

    private static final class Voice {
        final long frame;
        final long micros;
        final int channel;
        final int key;
        final int velocity;
        final int route;
        final NormalSynthVoice synth;
        boolean held;
        boolean released;
        private int[] buffer = new int[BLOCK * 2];
        private int length;

        Voice(SynthEvent event, long frame, int key, NormalSynthVoice synth) {
            this.frame = frame;
            micros = event.micros;
            channel = event.note.logicalChannel;
            this.key = key;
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

        boolean renderBlock() {
            int size = length + BLOCK * 2;
            if (size > buffer.length) buffer = Arrays.copyOf(buffer, Math.max(size, buffer.length * 2));
            boolean sounding = synth.renderBlock(buffer, length);
            length = size;
            return sounding;
        }

        AudioPlaybackSource.Voice freeze() {
            return new AudioPlaybackSource.SynthVoice(micros, frame, BLOCK, buffer, length, route);
        }

        void mix(MfiAudioMixer.Buses buses, long start, long end) {
            long first = Math.max(frame, start);
            long last = Math.min(frame + length / 2, end);
            if (last > first) AudioPlaybackSource.mixSynth(buses, buffer, route,
                    (int)(first - frame), (int)(first - start), (int)(last - first));
        }
    }
}
