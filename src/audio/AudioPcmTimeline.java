package audio;

import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Mixes the part of a PCM schedule that overlaps each requested frame window. */
public final class AudioPcmTimeline {
    private static final int RENDER_BLOCK = 8192;

    private final AudioPlaybackSource.Voice[] voices;
    private final long[] endThrough;
    private final int totalWholePasses;
    private final long wholePassMicros;
    private final long totalFrames;
    private final Auxiliary3dTimeline spatial;
    private final NativePcmLoop continuingPcm;
    private final SynthPass.Plan synthPlan;
    private final Map<Long, SynthPass> synthPasses;
    private final MelodyActivity melody;

    AudioPcmTimeline(
            List<AudioPlaybackSource.Voice> schedule,
            int requestedWholeLoopCount,
            long wholePassMicros,
            long linearFrameCount,
            Auxiliary3dTimeline spatial,
            NativePcmLoop continuingPcm,
            SynthPass.Plan synthPlan,
            MelodyActivity melody) {
        this.totalWholePasses = requestedWholeLoopCount < 0 ? -1 : Math.max(1, requestedWholeLoopCount + 1);
        this.wholePassMicros = Math.max(1L, wholePassMicros);
        this.continuingPcm = continuingPcm;
        this.synthPlan = synthPlan;
        this.synthPasses = synthPlan == null ? null : new HashMap<Long, SynthPass>();
        this.melody = melody;
        this.spatial = spatial != null && continuingPcm == null && totalWholePasses != 1
                ? spatial.repeating(this.wholePassMicros, totalWholePasses) : spatial;

        // A continuing native loop schedules its own voices as the program evolves.
        voices = continuingPcm == null
                ? schedule.toArray(new AudioPlaybackSource.Voice[0]) : new AudioPlaybackSource.Voice[0];
        Arrays.sort(voices, Comparator.comparingLong(this::earliestStart));
        endThrough = new long[voices.length];
        long end = 0;
        for (int i = 0; i < voices.length; i++) {
            AudioPlaybackSource.Voice voice = voices[i];
            long start = voice.startFrame;
            if (totalWholePasses != 1) {
                start = Math.max(start, AudioPlaybackSource.microsToFrameCeil(voice.startMicros, getSampleRate()));
            }
            end = Math.max(end, AudioPlaybackSource.safeAdd(start, voice.frameCount));
            endThrough[i] = end;
        }
        totalFrames = isInfinite() ? Long.MAX_VALUE : finiteTotalFrames(linearFrameCount);
    }

    public int getSampleRate() { return AudioPlaybackSource.NATIVE_SAMPLE_RATE; }
    public boolean isInfinite() { return continuingPcm != null || totalWholePasses < 0; }
    public long getTotalFrames() { return totalFrames; }

    public long frameAtMicros(long micros) {
        return AudioPlaybackSource.microsToFrameFloor(micros, getSampleRate());
    }

    /** Offline exports retain only the final PCM and one block of mixing buffers. */
    StereoPcm renderLinear() {
        if (totalFrames > (Integer.MAX_VALUE / 2L) - 8L) {
            throw new IllegalArgumentException("rendered MLD PCM is too large");
        }
        short[] samples = new short[(int) totalFrames * 2];
        for (int start = 0; start < totalFrames; start += RENDER_BLOCK) {
            int count = Math.min(RENDER_BLOCK, (int) totalFrames - start);
            MfiAudioMixer.Buses buses = mix(start, count, 0L);
            for (int i = 0; i < count; i++) {
                int pcm = buses.pcmFrame(i);
                samples[2 * (start + i)] = (short) pcm;
                samples[2 * (start + i) + 1] = (short) (pcm >>> 16);
            }
        }
        return StereoPcm.takeOwnership(getSampleRate(), samples);
    }

    public byte[] renderFrames(long transportStartFrame, int requestedFrames) {
        return renderFrames(transportStartFrame, requestedFrames, 0L);
    }

    /** Renders voices started at or after the most recent transport seek. */
    public byte[] renderFrames(long start, int requestedFrames, long firstStartMicros) {
        if (start < 0L || requestedFrames <= 0 || start >= totalFrames) return new byte[0];
        int frames = (int) Math.min(requestedFrames, totalFrames - start);
        return AudioPlaybackSource.interleavedBytes(mix(start, frames, firstStartMicros), frames);
    }

    private MfiAudioMixer.Buses mix(long start, int frames, long firstStartMicros) {
        MfiAudioMixer.Buses buses = new MfiAudioMixer.Buses(frames);
        long end = start + frames;
        if (continuingPcm != null) {
            continuingPcm.mix(buses, start, end, firstStartMicros);
            return buses;
        }

        buses.balanceSamples(melody, start, wholePassMicros, totalWholePasses);
        if (totalWholePasses == 1) {
            mixPass(buses, start, end, 0L, firstStartMicros);
        } else if (voices.length > 0) {
            // A release can extend into another pass. Select every pass that can
            // overlap the window, always deriving its shift from absolute time.
            long first = passAtOrAfter(start - endThrough[voices.length - 1] + 1);
            long limit = passLimit(end - earliestStart(voices[0]));
            for (long pass = first; pass < limit; pass++) {
                mixPass(buses, start, end, AudioPlaybackSource.safeMultiply(pass, wholePassMicros), firstStartMicros);
            }
        }
        if (synthPlan != null) mixSynth(buses, start, end, firstStartMicros);
        if (spatial != null) buses.positionAuxiliary(spatial, start, firstStartMicros);
        return buses;
    }

    private synchronized void mixSynth(MfiAudioMixer.Buses buses, long start, long end, long firstStartMicros) {
        // Consecutive passes can share a block while the previous release fades out.
        long first = passAtOrAfter(start - synthPlan.endFrameAt(0L) - SynthEvent.BLOCK_FRAMES + 1);
        long limit = passLimit(AudioPlaybackSource.safeAdd(end, SynthEvent.BLOCK_FRAMES - 1));
        synthPasses.keySet().removeIf(pass -> pass < first || pass >= limit);
        for (long pass = first; pass < limit; pass++) {
            long shift = AudioPlaybackSource.safeMultiply(pass, wholePassMicros);
            if (start >= synthPlan.endFrameAt(shift) || end <= SynthEvent.blockFrameAt(shift)) continue;
            SynthPass renderer = synthPasses.get(pass);
            if (renderer == null || !renderer.canContinue(start, firstStartMicros)) {
                renderer = synthPlan.startPass(shift);
                synthPasses.put(pass, renderer);
            }
            renderer.mix(buses, start, end, firstStartMicros);
        }
    }

    private long passAtOrAfter(long frame) {
        if (frame <= 0) return 0L;
        long micros = AudioPlaybackSource.frameToMicrosCeil(frame, getSampleRate());
        return 1L + (micros - 1L) / wholePassMicros;
    }

    private long passLimit(long frame) {
        long limit = passAtOrAfter(frame);
        return totalWholePasses < 0 ? limit : Math.min(limit, totalWholePasses);
    }

    // Repeated synth notes can be rounded down to their DSP block boundary.
    private long earliestStart(AudioPlaybackSource.Voice voice) {
        if (totalWholePasses == 1) return voice.startFrame;
        return Math.min(voice.startFrame, frameAtMicros(voice.startMicros) - (voice.frameAlignment - 1));
    }

    private void mixPass(MfiAudioMixer.Buses buses, long start, long end, long shiftMicros, long firstStartMicros) {
        long shift = frameAtMicros(shiftMicros);
        // The prefix maximum keeps long voices in range even if shorter ones have ended.
        int low = 0;
        int high = voices.length;
        while (low < high) {
            int mid = (low + high) >>> 1;
            if (endThrough[mid] <= start - shift) low = mid + 1;
            else high = mid;
        }
        for (int i = low; i < voices.length; i++) {
            AudioPlaybackSource.Voice voice = voices[i];
            if (earliestStart(voice) >= end - shift) break;
            if (voice.startMicros < firstStartMicros - shiftMicros) continue;
            AudioPlaybackSource.mixVoice(buses, start, end, voice, instanceStartFrame(voice, shiftMicros));
        }
    }

    private long instanceStartFrame(AudioPlaybackSource.Voice voice, long shiftMicros) {
        if (shiftMicros == 0L) return voice.startFrame;
        return voice.alignFrame(frameAtMicros(AudioPlaybackSource.safeAdd(voice.startMicros, shiftMicros)));
    }

    private long finiteTotalFrames(long linearFrameCount) {
        if (totalWholePasses == 1) return Math.max(1L, linearFrameCount);
        long nominalMicros = AudioPlaybackSource.safeMultiply(wholePassMicros, totalWholePasses);
        long end = Math.max(1L, AudioPlaybackSource.microsToFrameCeil(nominalMicros, getSampleRate()));
        long lastShift = AudioPlaybackSource.safeMultiply(wholePassMicros, totalWholePasses - 1L);
        if (synthPlan != null) end = Math.max(end, synthPlan.endFrameAt(lastShift));
        for (AudioPlaybackSource.Voice voice : voices) {
            long lastStart = instanceStartFrame(voice, lastShift);
            end = Math.max(end, AudioPlaybackSource.safeAdd(lastStart, voice.frameCount));
        }
        return end;
    }
}
