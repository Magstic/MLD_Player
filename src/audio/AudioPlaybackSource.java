package audio;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.Function;
import java.util.function.IntPredicate;

import mld.semantic.LoopModel;
import mld.semantic.NativeLoopRuntime;
import mld.semantic.NativeProgram;

/** Immutable PCM voice schedule used by offline and transport rendering. */
public final class AudioPlaybackSource {
    public static final int NATIVE_SAMPLE_RATE = 32000;

    private final LoopModel loop;
    private final long loopStartMicros;
    private final long loopEndMicros;
    private final List<Voice> voices;
    private final Set<Integer> replacedNoteOrders;
    private final long linearFrameCount;
    private final Auxiliary3dTimeline spatial;
    private final NativeProgram continuingProgram;
    private final AudioRenderer.SynthBackend synth;

    AudioPlaybackSource(
            long semanticEndMicros,
            LoopModel loop,
            long loopStartMicros,
            long loopEndMicros,
            List<Voice> voices,
            Set<Integer> replacedNoteOrders,
            Auxiliary3dTimeline spatial,
            NativeProgram continuingProgram,
            AudioRenderer.SynthBackend synth) {
        this.loop = loop;
        this.loopStartMicros = Math.max(0L, loopStartMicros);
        this.loopEndMicros = Math.max(this.loopStartMicros + 1L, loopEndMicros);
        this.voices = Collections.unmodifiableList(new ArrayList<Voice>(voices));
        this.replacedNoteOrders = Collections.unmodifiableSet(new HashSet<Integer>(replacedNoteOrders));
        this.spatial = spatial;
        this.continuingProgram = continuingProgram;
        this.synth = synth;
        long end = Math.max(1L, microsToFrameCeil(semanticEndMicros, NATIVE_SAMPLE_RATE));
        for (Voice voice : voices) {
            end = Math.max(end, safeAdd(voice.startFrame, voice.frameCount));
        }
        this.linearFrameCount = end;
    }

    public int getSampleRate() {
        return NATIVE_SAMPLE_RATE;
    }

    public boolean rendersNote(int order) {
        return replacedNoteOrders.contains(order);
    }

    public Function<NativeLoopRuntime.Cycle, IntPredicate> liveSynthNotes() {
        if (continuingProgram == null || synth == AudioRenderer.SynthBackend.NONE) return cycle -> order -> false;
        if (synth == AudioRenderer.SynthBackend.NORMAL) {
            return cycle -> {
                Set<Integer> notes = new HashSet<Integer>();
                NormalSynthRenderer.collectReplacedOrders(cycle.program, notes);
                return notes::contains;
            };
        }
        FtSynthRenderer probe = new FtSynthRenderer(null);
        int initialEnd = continuingProgram.nativeLoop.initialEndRawTick();
        probe.addEvents(continuingProgram, 0, initialEnd);
        probe.collectNoteOrders(SynthEvent.ftFrameAt(continuingProgram.nativeLoop.initialEndMicros()), new HashSet<Integer>());
        return cycle -> {
            Set<Integer> notes = new HashSet<Integer>();
            probe.addEvents(cycle.program, cycle.transportStartMicros, Integer.MAX_VALUE);
            long nextFrame = SynthEvent.ftFrameAt(cycle.transportEndMicros) + FtSynthVoice.BLOCK_FRAMES;
            probe.collectNoteOrders(nextFrame, notes);
            return notes::contains;
        };
    }

    public long getLinearDurationMicros() {
        return frameToMicrosCeil(linearFrameCount, NATIVE_SAMPLE_RATE);
    }

    boolean hasVoices() {
        return !voices.isEmpty();
    }

    public StereoPcm renderLinear() {
        if (continuingProgram != null) return new AudioRenderer().render(continuingProgram);
        if (linearFrameCount > (Integer.MAX_VALUE / 2L) - 8L) {
            throw new IllegalArgumentException("rendered MLD PCM is too large");
        }
        int frames = (int)Math.max(1L, linearFrameCount);
        MfiAudioMixer.Buses buses = new MfiAudioMixer.Buses(frames);
        for (Voice voice : voices) {
            mixVoice(buses, 0L, frames, voice, voice.startFrame);
        }
        if (spatial != null) buses.positionAuxiliary(spatial, 0L, 0L);
        short[] interleaved = new short[frames * 2];
        for (int frame = 0; frame < frames; frame++) {
            int pcm = buses.pcmFrame(frame);
            interleaved[frame * 2] = (short)pcm;
            interleaved[frame * 2 + 1] = (short)(pcm >>> 16);
        }
        return new StereoPcm(NATIVE_SAMPLE_RATE, interleaved);
    }

    public AudioPcmTimeline forTransport(int requestedLoopCount, long wholePassMicros) {
        return new AudioPcmTimeline(
                NATIVE_SAMPLE_RATE,
                voices,
                loop != null && loop.hasInfiniteLoop(),
                loopStartMicros,
                loopEndMicros,
                requestedLoopCount,
                Math.max(1L, wholePassMicros),
                linearFrameCount,
                spatial,
                continuingProgram == null ? null : new NativePcmLoop(continuingProgram, synth));
    }

    public long transportDurationMicros(int requestedLoopCount, long wholePassMicros) {
        AudioPcmTimeline timeline = forTransport(requestedLoopCount, wholePassMicros);
        return timeline.isInfinite()
                ? Long.MAX_VALUE
                : frameToMicrosCeil(timeline.getTotalFrames(), NATIVE_SAMPLE_RATE);
    }

    static long playbackMicrosAt(NativeProgram program, int rawTick) {
        LoopModel.InfiniteRegion loop = program.loop.infiniteRegion;
        if (loop == null || rawTick < loop.parserCycleStartRawTick) {
            return program.timing.rawTickToMicros(rawTick);
        }
        int start = loop.parserCycleStartRawTick;
        return program.timing.rawTickToMicros(start) + program.timing.rawIntervalToMicros(start, rawTick);
    }

    abstract static class Voice {
        final long startMicros;
        final long startFrame;
        final int frameCount;
        private final int frameAlignment;

        Voice(long startMicros, long startFrame, int frameCount, int frameAlignment) {
            this.startMicros = Math.max(0L, startMicros);
            this.startFrame = Math.max(0L, startFrame);
            this.frameCount = frameCount;
            this.frameAlignment = frameAlignment;
        }

        long alignFrame(long frame) {
            return frame - frame % frameAlignment;
        }

        abstract void mix(MfiAudioMixer.Buses buses, int sourceIndex, int targetIndex, int count);
    }

    static final class SampledVoice extends Voice {
        private final DecodedSampledResource resource;
        private final List<GainSegment> gainSegments;

        SampledVoice(long startMicros, long startFrame, DecodedSampledResource resource,
                int frameCount, List<GainSegment> gainSegments) {
            super(startMicros, startFrame, frameCount, 1);
            if (resource == null) throw new IllegalArgumentException("resource == null");
            if (gainSegments == null || gainSegments.isEmpty()) {
                throw new IllegalArgumentException("gainSegments is empty");
            }
            if (frameCount < 0 || frameCount > resource.getFrameCount()) {
                throw new IllegalArgumentException("invalid voice frame count");
            }
            this.resource = resource;
            this.gainSegments = new ArrayList<GainSegment>(gainSegments);
            if (this.gainSegments.get(0).sourceFrame != 0) {
                throw new IllegalArgumentException("first gain segment must start at source frame 0");
            }
        }

        @Override
        void mix(MfiAudioMixer.Buses buses, int sourceIndex, int targetIndex, int count) {
            mixSampled(buses, resource, gainSegments, sourceIndex, targetIndex, count);
        }
    }

    static final class SynthVoice extends Voice {
        private final int[] samples;
        private final int route;

        SynthVoice(long startMicros, long startFrame, int frameAlignment, int[] samples, int sampleCount, int route) {
            super(startMicros, startFrame, sampleCount / 2, frameAlignment);
            this.samples = Arrays.copyOf(samples, sampleCount);
            this.route = route;
        }

        @Override
        void mix(MfiAudioMixer.Buses buses, int sourceIndex, int targetIndex, int count) {
            mixSynth(buses, samples, route, sourceIndex, targetIndex, count);
        }
    }

    static void mixSynth(MfiAudioMixer.Buses buses, int[] samples, int route,
            int sourceIndex, int targetIndex, int count) {
        int sourceOffset = sourceIndex * 2;
        for (int i = 0; i < count; i++, sourceOffset += 2) {
            buses.add(targetIndex + i, route, samples[sourceOffset], samples[sourceOffset + 1]);
        }
    }

    static final class GainSegment {
        final int sourceFrame;
        final int leftGain;
        final int rightGain;
        final int route;

        GainSegment(int sourceFrame, int leftGain, int rightGain, int route) {
            if (sourceFrame < 0) throw new IllegalArgumentException("sourceFrame < 0");
            this.sourceFrame = sourceFrame;
            this.leftGain = leftGain;
            this.rightGain = rightGain;
            this.route = route;
        }
    }

    static void mixVoice(
            MfiAudioMixer.Buses buses,
            long chunkStartFrame,
            long chunkEndFrame,
            Voice voice,
            long instanceStartFrame) {
        long voiceEnd = safeAdd(instanceStartFrame, voice.frameCount);
        long overlapStart = Math.max(chunkStartFrame, instanceStartFrame);
        long overlapEnd = Math.min(chunkEndFrame, voiceEnd);
        if (overlapStart >= overlapEnd) return;

        int sourceIndex = (int)(overlapStart - instanceStartFrame);
        int targetIndex = (int)(overlapStart - chunkStartFrame);
        int count = (int)(overlapEnd - overlapStart);
        voice.mix(buses, sourceIndex, targetIndex, count);
    }

    static void mixSampled(MfiAudioMixer.Buses buses, DecodedSampledResource resource,
            List<GainSegment> gainSegments, int sourceIndex, int targetIndex, int count) {
        int segmentIndex = gainSegmentAt(gainSegments, sourceIndex);
        GainSegment segment = gainSegments.get(segmentIndex);
        for (int i = 0; i < count; i++) {
            int sourceFrame = sourceIndex + i;
            while (segmentIndex + 1 < gainSegments.size()
                    && gainSegments.get(segmentIndex + 1).sourceFrame <= sourceFrame) {
                segment = gainSegments.get(++segmentIndex);
            }
            int left = MfiAudioMixer.applyVoiceGain(resource.leftAt(sourceFrame), segment.leftGain);
            int right = MfiAudioMixer.applyVoiceGain(resource.rightAt(sourceFrame), segment.rightGain);
            buses.add(targetIndex + i, segment.route, left, right);
        }
    }

    private static int gainSegmentAt(List<GainSegment> segments, int sourceFrame) {
        int low = 0;
        int high = segments.size() - 1;
        while (low < high) {
            int mid = (low + high + 1) >>> 1;
            if (segments.get(mid).sourceFrame <= sourceFrame) low = mid;
            else high = mid - 1;
        }
        return low;
    }

    static byte[] interleavedBytes(MfiAudioMixer.Buses buses, int frames) {
        byte[] bytes = new byte[frames * 4];
        for (int frame = 0; frame < frames; frame++) {
            int pcm = buses.pcmFrame(frame);
            int offset = frame * 4;
            bytes[offset] = (byte)pcm;
            bytes[offset + 1] = (byte)(pcm >>> 8);
            bytes[offset + 2] = (byte)(pcm >>> 16);
            bytes[offset + 3] = (byte)(pcm >>> 24);
        }
        return bytes;
    }

    static long microsToFrameFloor(long micros, int sampleRate) {
        if (micros <= 0L) return 0L;
        long whole = micros / 1000000L;
        long remainder = micros % 1000000L;
        if (whole > Long.MAX_VALUE / sampleRate) return Long.MAX_VALUE;
        return whole * sampleRate + (remainder * sampleRate) / 1000000L;
    }

    static long microsToFrameCeil(long micros, int sampleRate) {
        if (micros <= 0L) return 0L;
        long whole = micros / 1000000L;
        long remainder = micros % 1000000L;
        if (whole > Long.MAX_VALUE / sampleRate) return Long.MAX_VALUE;
        long frames = whole * sampleRate;
        long fractional = remainder * sampleRate;
        return frames + (fractional + 999999L) / 1000000L;
    }

    static long frameToMicrosCeil(long frame, int sampleRate) {
        if (frame <= 0L) return 0L;
        long whole = frame / sampleRate;
        long remainder = frame % sampleRate;
        if (whole > Long.MAX_VALUE / 1000000L) return Long.MAX_VALUE;
        long micros = whole * 1000000L;
        long fractional = remainder * 1000000L;
        return micros + (fractional + sampleRate - 1L) / sampleRate;
    }

    static int clamp(int value, int min, int max) {
        return value < min ? min : (value > max ? max : value);
    }

    static long safeMultiply(long left, long right) {
        if (left <= 0L || right <= 0L) return 0L;
        if (left > Long.MAX_VALUE / right) return Long.MAX_VALUE;
        return left * right;
    }

    static long safeAdd(long left, long right) {
        if (right > 0L && left > Long.MAX_VALUE - right) return Long.MAX_VALUE;
        return left + right;
    }
}
