package mld.api;

import audio.StereoPcm;

/** Immutable interleaved signed PCM16 result exposed by the stable conversion API. */
public final class MldPcm16 {
    private final StereoPcm pcm;

    MldPcm16(StereoPcm pcm) {
        this.pcm = pcm;
    }

    public int getSampleRate() {
        return pcm.getSampleRate();
    }

    public int getChannels() {
        return 2;
    }

    public int getFrameCount() {
        return pcm.getFrameCount();
    }

    public short[] copyInterleavedSamples() {
        return pcm.copyInterleavedPcm16();
    }
}
