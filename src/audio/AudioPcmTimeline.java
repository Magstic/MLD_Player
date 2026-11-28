package audio;

import java.util.List;

/** PCM source configured for one transport session. */
public final class AudioPcmTimeline {
    private final int sampleRate;
    private final List<AudioPlaybackSource.Voice> voices;
    private final boolean nativeInfiniteLoop;
    private final long loopStartMicros;
    private final long loopEndMicros;
    private final long loopBodyMicros;
    private final int requestedWholeLoopCount;
    private final int totalWholePasses;
    private final long wholePassMicros;
    private final long linearFrameCount;
    private final boolean infinite;
    private final long totalFrames;
    private final Auxiliary3dTimeline spatial;
    private final NativeSampledLoop continuingSamples;

    AudioPcmTimeline(
            int sampleRate,
            List<AudioPlaybackSource.Voice> voices,
            boolean nativeInfiniteLoop,
            long loopStartMicros,
            long loopEndMicros,
            int requestedWholeLoopCount,
            long wholePassMicros,
            long linearFrameCount,
            Auxiliary3dTimeline spatial,
            NativeSampledLoop continuingSamples) {
        this.sampleRate = sampleRate;
        this.voices = voices;
        this.nativeInfiniteLoop = nativeInfiniteLoop;
        this.loopStartMicros = Math.max(0L, loopStartMicros);
        this.loopEndMicros = Math.max(this.loopStartMicros + 1L, loopEndMicros);
        this.loopBodyMicros = Math.max(1L, this.loopEndMicros - this.loopStartMicros);
        this.requestedWholeLoopCount = requestedWholeLoopCount;
        this.totalWholePasses = requestedWholeLoopCount < 0 ? -1 : Math.max(1, requestedWholeLoopCount + 1);
        this.wholePassMicros = Math.max(1L, wholePassMicros);
        this.linearFrameCount = Math.max(1L, linearFrameCount);
        this.infinite = nativeInfiniteLoop || requestedWholeLoopCount < 0;
        this.totalFrames = infinite ? Long.MAX_VALUE : finiteTotalFrames();
        this.continuingSamples = continuingSamples;
        if (spatial == null || continuingSamples != null) {
            this.spatial = null;
        } else if (nativeInfiniteLoop) {
            this.spatial = spatial.repeating(this.loopStartMicros, loopBodyMicros, -1);
        } else if (requestedWholeLoopCount != 0) {
            this.spatial = spatial.repeating(0L, this.wholePassMicros, totalWholePasses);
        } else {
            this.spatial = spatial;
        }
    }

    public int getSampleRate() { return sampleRate; }
    public boolean isInfinite() { return infinite; }
    public long getTotalFrames() { return totalFrames; }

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
        if (continuingSamples != null) {
            continuingSamples.mix(buses, transportStartFrame, chunkEnd, firstStartMicros);
        } else {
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
        if (nativeInfiniteLoop && voice.startMicros >= loopStartMicros) {
            if (voice.startMicros < loopEndMicros) {
                mixRepeated(buses, chunkStart, chunkEnd, voice, loopBodyMicros, -1, firstStartMicros);
            }
        } else if (!nativeInfiniteLoop && requestedWholeLoopCount != 0) {
            mixRepeated(buses, chunkStart, chunkEnd, voice, wholePassMicros, totalWholePasses, firstStartMicros);
        } else if (voice.startMicros >= firstStartMicros) {
            AudioPlaybackSource.mixVoice(buses, chunkStart, chunkEnd, voice, voice.startFrame);
        }
    }

    private void mixRepeated(
            MfiAudioMixer.Buses buses, long chunkStart, long chunkEnd,
            AudioPlaybackSource.Voice voice, long passMicros, int passes, long firstStartMicros) {
        long voiceLength = voice.frameCount;
        long approximateShift = Math.max(1L, AudioPlaybackSource.microsToFrameFloor(passMicros, sampleRate));
        long firstPass = Math.max(0L, Math.floorDiv(chunkStart - voiceLength - voice.startFrame, approximateShift) + 1L);
        while (firstPass > 0L
                && AudioPlaybackSource.safeAdd(instanceStartFrame(voice, firstPass, passMicros), voiceLength) > chunkStart) {
            firstPass--;
        }
        while (AudioPlaybackSource.safeAdd(instanceStartFrame(voice, firstPass, passMicros), voiceLength) <= chunkStart) {
            firstPass++;
        }
        if (firstStartMicros > voice.startMicros) {
            long firstEligiblePass = 1L + (firstStartMicros - voice.startMicros - 1L) / passMicros;
            firstPass = Math.max(firstPass, firstEligiblePass);
        }
        long lastPass = Math.max(0L, Math.floorDiv((chunkEnd - 1L) - voice.startFrame, approximateShift));
        while (lastPass > 0L && instanceStartFrame(voice, lastPass, passMicros) >= chunkEnd) lastPass--;
        while (lastPass < Long.MAX_VALUE - 1L && instanceStartFrame(voice, lastPass + 1L, passMicros) < chunkEnd) lastPass++;
        if (passes >= 0) lastPass = Math.min(lastPass, passes - 1L);
        if (firstPass > lastPass) return;
        for (long pass = firstPass; pass <= lastPass; pass++) {
            AudioPlaybackSource.mixVoice(
                    buses, chunkStart, chunkEnd, voice, instanceStartFrame(voice, pass, passMicros));
            if (pass == Long.MAX_VALUE) break;
        }
    }

    long instanceStartFrameForAudit(long voiceStartMicros, long pass, long passMicros) {
        long absoluteMicros = AudioPlaybackSource.safeAdd(
                Math.max(0L, voiceStartMicros), AudioPlaybackSource.safeMultiply(Math.max(0L, pass), passMicros));
        return AudioPlaybackSource.microsToFrameFloor(absoluteMicros, sampleRate);
    }

    private long instanceStartFrame(AudioPlaybackSource.Voice voice, long pass, long passMicros) {
        if (pass <= 0L) return voice.startFrame;
        return voice.alignFrame(instanceStartFrameForAudit(voice.startMicros, pass, passMicros));
    }

    private long finiteTotalFrames() {
        if (requestedWholeLoopCount == 0) return linearFrameCount;
        long nominalMicros = AudioPlaybackSource.safeMultiply(wholePassMicros, Math.max(1, totalWholePasses));
        long end = Math.max(1L, AudioPlaybackSource.microsToFrameCeil(nominalMicros, sampleRate));
        for (AudioPlaybackSource.Voice voice : voices) {
            long lastStart = instanceStartFrame(voice, Math.max(0, totalWholePasses - 1), wholePassMicros);
            end = Math.max(end, AudioPlaybackSource.safeAdd(lastStart, voice.frameCount));
        }
        return end;
    }
}
