package audio;

/** A 32 kHz normal-bank oscillator, filter and envelope. */
final class NormalSynthVoice {
    static final int BLOCK_FRAMES = 128;
    private static final int PHASE_BITS = 12;
    private static final int PHASE_ONE = 1 << PHASE_BITS;
    private static final int PITCH_OCTAVE = 12 << 16;

    private final Region region;
    private final Envelope amplitude;
    private final Envelope cutoffEnvelope;
    private final int key;
    private final int cutoff;
    private final int minCutoff;
    private final int maxCutoff;
    private final int damping;
    private final int loopStart;
    private final int loopEnd;
    private final int loopLength;
    private int position;
    private int pitchStep;
    private int filterLow;
    private int filterBand;
    private int lfoPhase = 0x40000000;
    private int lfoStep;
    private int lfoDepth;
    private boolean lfoDelay = true;
    private int left;
    private int right;
    private int previousLeft;
    private int previousRight;

    NormalSynthVoice(Region region, int key, int tuning, int modulation, int left, int right) {
        this.region = region;
        this.key = key;
        amplitude = new Envelope(region.amplitude);
        cutoffEnvelope = new Envelope(region.filterEnvelope);
        int pitchFromFilterKey = key - region.filterKey;
        int filterIndex = region.tracking == 0 ? region.cutoff + pitchFromFilterKey
                : region.cutoff - (pitchFromFilterKey >> (region.tracking - 1));
        filterIndex = Math.max(16, Math.min(112, filterIndex)) - 16;
        int[] cutoffTable = NormalSynthData.CUTOFF[region.filterTable];
        cutoff = cutoffTable[filterIndex];
        minCutoff = cutoffTable[0];
        maxCutoff = cutoffTable[96];
        damping = NormalSynthData.DAMPING[region.filterTable][filterIndex];
        loopStart = region.loopStart << PHASE_BITS;
        loopEnd = region.loopEnd << PHASE_BITS;
        loopLength = loopEnd - loopStart;
        pitch(tuning);
        modulation(modulation);
        gain(left, right);
        previousLeft = q15(this.left, amplitude.value);
        previousRight = q15(this.right, amplitude.value);
    }

    void pitch(int tuning) {
        int pitch = (((byte) key + region.transpose - 129) << 16) + tuning;
        int shift = 6;
        if (pitch < 0) {
            int octaves = (-1 - pitch) / PITCH_OCTAVE + 1;
            pitch += octaves * PITCH_OCTAVE;
            shift += octaves;
        }
        int coefficient = NormalSynthData.PITCH[pitch >> 9];
        int upper = ((region.rate >>> 16) * coefficient) >>> shift;
        int lower = shift >= 16 ? 0 : ((region.rate & 0xFFFF) * coefficient) >>> (shift + 16);
        pitchStep = upper + lower;
    }

    void modulation(int modulation) {
        lfoDepth = NormalSynthData.MODULATION_DEPTH[modulation];
        lfoDelay = true;
    }

    void gain(int left, int right) {
        this.left = q15(left, region.gain);
        this.right = q15(right, region.gain);
    }

    void release(boolean forced) {
        amplitude.release(forced);
        if (!forced) cutoffEnvelope.release(false);
    }

    int priority() {
        return amplitude.attacking() ? 32767 : amplitude.value;
    }

    boolean renderBlock(int[] samples, int offset) {
        lfoPhase += lfoStep;
        int triangle = ((lfoPhase < 0 ? ~lfoPhase : lfoPhase) >> 16) - 0x4000;
        int bend = lfoDepth * triangle >> 14;
        int step = q13(pitchStep, bend + 8192);
        if (lfoDelay) {
            lfoStep = region.lfoStep;
            lfoDelay = false;
        }

        int coefficient = Math.max(minCutoff, Math.min(maxCutoff, q13(cutoff, cutoffEnvelope.value)));
        cutoffEnvelope.advance();
        amplitude.advance();
        int nextLeft = q15(left, amplitude.value);
        int nextRight = q15(right, amplitude.value);
        int leftGain = previousLeft << 16;
        int rightGain = previousRight << 16;
        int leftStep = ((nextLeft - previousLeft) << 16) / BLOCK_FRAMES;
        int rightStep = ((nextRight - previousRight) << 16) / BLOCK_FRAMES;
        previousLeft = nextLeft;
        previousRight = nextRight;
        for (int i = 0; i < BLOCK_FRAMES; i++) {
            int index = position >> PHASE_BITS;
            int fraction = position & (PHASE_ONE - 1);
            int raw = region.samples[index] * (PHASE_ONE - fraction) + region.samples[index + 1] * fraction;
            position += step;
            if (position >= loopEnd) {
                if (loopLength < step) return false;
                position -= loopLength;
            }
            filterLow += q16(4 * filterBand, coefficient);
            int high = raw - q16(4 * filterBand, damping) - filterLow;
            filterBand += q16(4 * high, coefficient);
            int filtered = region.filterMode == 1 ? filterLow : high;
            samples[offset++] += q16(filtered, leftGain >> 16) << 4;
            samples[offset++] += q16(filtered, rightGain >> 16) << 4;
            leftGain += leftStep;
            rightGain += rightStep;
        }
        return amplitude.attacking() || amplitude.value >= 32;
    }

    static int q15(int sample, int gain) {
        return (int)(((long)sample * (short)gain) >> 15);
    }

    private static int q13(int sample, int gain) {
        return (int)(((long)sample * (short)gain) >> 13);
    }

    private static int q16(int sample, int gain) {
        return (int)(((long)sample * (short)gain) >> 16);
    }

    static final class Region {
        final int highestKey;
        final byte[] samples;
        final int loopStart;
        final int loopEnd;
        final int rate;
        final int transpose;
        final int filterKey;
        final int cutoff;
        final int filterMode;
        final int tracking;
        final int filterTable;
        final int gain;
        final int lfoStep;
        final EnvelopeSpec amplitude;
        final EnvelopeSpec filterEnvelope;

        Region(int highestKey, byte[] samples, int loopStart, int loopEnd, int rate, int transpose,
                int filterKey, int cutoff, int filterMode, int tracking, int filterTable, int gain, int lfoStep,
                EnvelopeSpec amplitude, EnvelopeSpec filterEnvelope) {
            this.highestKey = highestKey;
            this.samples = samples;
            this.loopStart = loopStart;
            this.loopEnd = loopEnd;
            this.rate = rate;
            this.transpose = transpose;
            this.filterKey = filterKey;
            this.cutoff = cutoff;
            this.filterMode = filterMode;
            this.tracking = tracking;
            this.filterTable = filterTable;
            this.gain = gain;
            this.lfoStep = lfoStep;
            this.amplitude = amplitude;
            this.filterEnvelope = filterEnvelope;
        }
    }

    static final class EnvelopeSpec {
        final int initial;
        final int peak;
        final int sustain;
        final int released;
        final int delay;
        final int attackRate;
        final int decayRate;
        final int releaseRate;

        EnvelopeSpec(int initial, int peak, int sustain, int released, int delay,
                int attackRate, int decayRate, int releaseRate) {
            this.initial = initial;
            this.peak = peak;
            this.sustain = sustain;
            this.released = released;
            this.delay = delay;
            this.attackRate = attackRate;
            this.decayRate = decayRate;
            this.releaseRate = releaseRate;
        }
    }

    private static final class Envelope {
        private final EnvelopeSpec spec;
        private int value;
        private int target;
        private int rate;
        private int delay;

        Envelope(EnvelopeSpec spec) {
            this.spec = spec;
            value = spec.initial;
            target = spec.peak;
            rate = spec.attackRate;
            delay = spec.delay;
        }

        void advance() {
            value += q15(rate, target - value);
            if (delay >= 0 && delay-- == 0) {
                rate = spec.decayRate;
                target = spec.sustain;
            }
        }

        boolean attacking() {
            return delay >= 0;
        }

        void release(boolean forced) {
            delay = -1;
            rate = forced ? 32767 : spec.releaseRate;
            target = spec.released;
        }
    }
}
