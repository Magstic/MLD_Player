package audio;

import java.io.IOException;

/** Fixed-point coefficients for the Fuetrek synthesizer. */
final class FtSynthTables {
    static final int[] INTERPOLATION;
    static final int[] GAIN;
    static final int[] PAN;
    static final int[] TUNE;
    static final int[] ATTACK;
    static final int[] DECAY;
    static final int[] RELEASE;
    static final int[] CUTOFF;
    static final int[] RESONANCE;
    static final int[] FILTER_ATTACK;
    static final int[] FILTER_DECAY;
    static final int[] FILTER_RELEASE;
    static final int[] FILTER_DEPTH;
    static final int[] LFO_RATE;
    static final int[] LFO_PITCH;
    static final int[] LFO_AMPLITUDE;
    static final int[] PITCH;

    static {
        try (SynthData input = new SynthData("fuetrek-tables.bin")) {
            input.requireHeader("FTT2");
            INTERPOLATION = input.readShorts(1025);
            GAIN = input.readShorts(128);
            PAN = input.readShorts(129);
            TUNE = input.readShorts(100);
            ATTACK = input.readShorts(32);
            DECAY = input.readShorts(97);
            RELEASE = input.readShorts(128);
            CUTOFF = input.readShorts(63);
            RESONANCE = input.readShorts(32);
            FILTER_ATTACK = input.readShorts(32);
            FILTER_DECAY = input.readShorts(62);
            FILTER_RELEASE = input.readShorts(32);
            FILTER_DEPTH = input.readShorts(56);
            LFO_RATE = input.readShorts(46);
            LFO_PITCH = input.readShorts(63);
            LFO_AMPLITUDE = input.readShorts(29);
            PITCH = input.readShorts(23);
            input.requireEnd();
        } catch (IOException e) {
            throw new IllegalStateException("Cannot load Fuetrek coefficients", e);
        }
    }

    private FtSynthTables() {}
}
