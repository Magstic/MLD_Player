package audio;

/** Immutable interleaved signed PCM16 stereo render product. */
public final class StereoPcm {
    private final int sampleRate;
    private final short[] interleavedPcm16;

    public StereoPcm(int sampleRate, short[] interleavedPcm16) {
        this(sampleRate, interleavedPcm16, true);
    }

    /** Only for freshly rendered buffers that the producer will never touch again. */
    static StereoPcm takeOwnership(int sampleRate, short[] samples) {
        return new StereoPcm(sampleRate, samples, false);
    }

    private StereoPcm(int sampleRate, short[] interleavedPcm16, boolean copy) {
        if (sampleRate <= 0) throw new IllegalArgumentException("sampleRate <= 0");
        if (interleavedPcm16 == null) throw new IllegalArgumentException("interleavedPcm16 == null");
        if ((interleavedPcm16.length & 1) != 0) {
            throw new IllegalArgumentException("stereo PCM length must be even");
        }
        this.sampleRate = sampleRate;
        this.interleavedPcm16 = copy ? interleavedPcm16.clone() : interleavedPcm16;
    }

    public int getSampleRate() {
        return sampleRate;
    }

    public int getFrameCount() {
        return interleavedPcm16.length / 2;
    }

    public short sampleAt(int interleavedIndex) {
        return interleavedPcm16[interleavedIndex];
    }

    public short[] copyInterleavedPcm16() {
        return interleavedPcm16.clone();
    }
}
