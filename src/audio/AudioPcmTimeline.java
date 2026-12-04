package audio;

import java.util.List;

/** PCM source configured for one transport session. */
public final class AudioPcmTimeline {
    private final List<AudioPlaybackSource.Voice> voices;
    private final int requestedWholeLoopCount;
    private final int totalWholePasses;
    private final long wholePassMicros;
    private final long linearFrameCount;
    private final boolean infinite;
    private final long totalFrames;
    private final Auxiliary3dTimeline spatial;
    private final NativePcmLoop continuingPcm;
    private final MelodyActivity melody;

    AudioPcmTimeline(
            List<AudioPlaybackSource.Voice> voices,
            int requestedWholeLoopCount,
            long wholePassMicros,
            long linearFrameCount,
            Auxiliary3dTimeline spatial,
            NativePcmLoop continuingPcm,
            MelodyActivity melody) {
        this.voices = voices;
        this.requestedWholeLoopCount = requestedWholeLoopCount;
        this.totalWholePasses = requestedWholeLoopCount < 0 ? -1 : Math.max(1, requestedWholeLoopCount + 1);
        this.wholePassMicros = Math.max(1L, wholePassMicros);
        this.linearFrameCount = Math.max(1L, linearFrameCount);
        this.infinite = continuingPcm != null || requestedWholeLoopCount < 0;
        this.totalFrames = infinite ? Long.MAX_VALUE : finiteTotalFrames();
        this.continuingPcm = continuingPcm;
        this.melody = melody;
        if (spatial == null || continuingPcm != null) {
            this.spatial = null;
        } else if (requestedWholeLoopCount != 0) {
            this.spatial = spatial.repeating(this.wholePassMicros, totalWholePasses);
        } else {
            this.spatial = spatial;
        }
    }

    public int getSampleRate() { return AudioPlaybackSource.NATIVE_SAMPLE_RATE; }
    public boolean isInfinite() { return infinite; }
    public long getTotalFrames() { return totalFrames; }

    public long frameAtMicros(long micros) {
        return AudioPlaybackSource.microsToFrameFloor(micros, getSampleRate());
    }

    public byte[] renderFrames(long transportStartFrame, int requestedFrames) {
        return renderFrames(transportStartFrame, requestedFrames, 0L);
    }

    /** Renders voices started at or after the most recent transport seek. */
    public byte[] renderFrames(long transportStartFrame, int requestedFrames, long firstStartMicros) {
        if (transportStartFrame < 0L || requestedFrames <= 0) return new byte[0];
        long remaining = totalFrames == Long.MAX_VALUE
                ? requestedFrames : Math.max(0L, totalFrames - transportStartFrame);
        int frames = (int) Math.min((long) requestedFrames, remaining);
        if (frames <= 0) return new byte[0];
        MfiAudioMixer.Buses buses = new MfiAudioMixer.Buses(frames);
        long chunkEnd = AudioPlaybackSource.safeAdd(transportStartFrame, frames);
        if (continuingPcm != null) {
            continuingPcm.mix(buses, transportStartFrame, chunkEnd, firstStartMicros);
        } else {
            buses.balanceSamples(melody, transportStartFrame, wholePassMicros, totalWholePasses);
            for (AudioPlaybackSource.Voice voice : voices) {
                mixVoiceInstances(buses, transportStartFrame, chunkEnd, voice, firstStartMicros);
            }
            if (spatial != null) buses.positionAuxiliary(spatial, transportStartFrame, firstStartMicros);
        }
        return AudioPlaybackSource.interleavedBytes(buses, frames);
    }

    private void mixVoiceInstances(
            MfiAudioMixer.Buses buses, long chunkStart, long chunkEnd,
            AudioPlaybackSource.Voice voice, long firstStartMicros) {
        if (requestedWholeLoopCount != 0) {
            mixRepeated(buses, chunkStart, chunkEnd, voice, firstStartMicros);
        } else if (voice.startMicros >= firstStartMicros) {
            AudioPlaybackSource.mixVoice(buses, chunkStart, chunkEnd, voice, voice.startFrame);
        }
    }

    private void mixRepeated(
            MfiAudioMixer.Buses buses, long chunkStart, long chunkEnd,
            AudioPlaybackSource.Voice voice, long firstStartMicros) {
        long voiceLength = voice.frameCount;
        long approximateShift = Math.max(1L, frameAtMicros(wholePassMicros));
        long firstPass = Math.max(0L, Math.floorDiv(chunkStart - voiceLength - voice.startFrame, approximateShift) + 1L);
        while (firstPass > 0L
                && AudioPlaybackSource.safeAdd(instanceStartFrame(voice, firstPass), voiceLength) > chunkStart) {
            firstPass--;
        }
        while (AudioPlaybackSource.safeAdd(instanceStartFrame(voice, firstPass), voiceLength) <= chunkStart) {
            firstPass++;
        }
        if (firstStartMicros > voice.startMicros) {
            long firstEligiblePass = 1L + (firstStartMicros - voice.startMicros - 1L) / wholePassMicros;
            firstPass = Math.max(firstPass, firstEligiblePass);
        }
        long lastPass = Math.max(0L, Math.floorDiv((chunkEnd - 1L) - voice.startFrame, approximateShift));
        while (lastPass > 0L && instanceStartFrame(voice, lastPass) >= chunkEnd) lastPass--;
        while (lastPass < Long.MAX_VALUE - 1L && instanceStartFrame(voice, lastPass + 1L) < chunkEnd) lastPass++;
        if (totalWholePasses >= 0) lastPass = Math.min(lastPass, totalWholePasses - 1L);
        if (firstPass > lastPass) return;
        for (long pass = firstPass; pass <= lastPass; pass++) {
            AudioPlaybackSource.mixVoice(
                    buses, chunkStart, chunkEnd, voice, instanceStartFrame(voice, pass));
            if (pass == Long.MAX_VALUE) break;
        }
    }

    private long instanceStartFrame(AudioPlaybackSource.Voice voice, long pass) {
        if (pass <= 0L) return voice.startFrame;
        long absoluteMicros = AudioPlaybackSource.safeAdd(
                voice.startMicros, AudioPlaybackSource.safeMultiply(pass, wholePassMicros));
        return voice.alignFrame(frameAtMicros(absoluteMicros));
    }

    private long finiteTotalFrames() {
        if (requestedWholeLoopCount == 0) return linearFrameCount;
        long nominalMicros = AudioPlaybackSource.safeMultiply(wholePassMicros, Math.max(1, totalWholePasses));
        long end = Math.max(1L, AudioPlaybackSource.microsToFrameCeil(nominalMicros, getSampleRate()));
        for (AudioPlaybackSource.Voice voice : voices) {
            long lastStart = instanceStartFrame(voice, totalWholePasses - 1L);
            end = Math.max(end, AudioPlaybackSource.safeAdd(lastStart, voice.frameCount));
        }
        return end;
    }
}
