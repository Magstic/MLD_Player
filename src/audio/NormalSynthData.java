package audio;

import java.io.IOException;

/** Fixed-point coefficients for the ROHM synthesizer. */
final class NormalSynthData {
    static final int[] GAIN;
    static final int[] PAN;
    static final int[] PITCH;
    static final int[] MODULATION_DEPTH;
    static final int[] DELAY;
    static final int[] RATE;
    static final int[] ENVELOPE;
    static final int[] LFO_STEP;
    static final int[] LFO_POSITIVE;
    static final int[] LFO_NEGATIVE;
    static final int[] CUTOFF;
    static final int[] DAMPING;
    static final int[] DRUM_PAN;
    static final int[] DRUM_CUT;
    static final int[] DRUM_RETRIGGER;

    static {
        try (SynthData input = new SynthData("rohm-tables.bin")) {
            input.requireHeader("RHT2");
            GAIN = input.readUnsignedShorts(128);
            PAN = input.readUnsignedShorts(129);
            PITCH = input.readUnsignedShorts(8192);
            MODULATION_DEPTH = input.readUnsignedShorts(128);
            DELAY = input.readUnsignedShorts(128);
            RATE = input.readUnsignedShorts(128);
            ENVELOPE = input.readUnsignedShorts(256);
            LFO_STEP = new int[128];
            for (int i = 0; i < LFO_STEP.length; i++) LFO_STEP[i] = input.readInt();
            LFO_POSITIVE = input.readUnsignedShorts(128);
            LFO_NEGATIVE = input.readUnsignedShorts(128);
            CUTOFF = input.readUnsignedShorts(1552);
            DAMPING = input.readUnsignedShorts(1552);
            DRUM_PAN = input.readSignedBytes(47);
            DRUM_CUT = input.readSignedBytes(256);
            DRUM_RETRIGGER = input.readSignedBytes(128);
            input.requireEnd();
        } catch (IOException e) {
            throw new IllegalStateException("Cannot load ROHM coefficients", e);
        }
    }

    private NormalSynthData() {}
}
