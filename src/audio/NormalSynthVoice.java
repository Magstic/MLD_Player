package audio;

/** A 32 kHz normal-bank oscillator, filter and envelope. */
final class NormalSynthVoice {
    static final int BLOCK_FRAMES = SynthEvent.BLOCK_FRAMES;
    private static final int PHASE_BITS = 12;
    private static final int PHASE_ONE = 1 << PHASE_BITS;
    private static final int PITCH_OCTAVE = 12 << 16;

    private final Region region;
    private final Envelope pitchEnvelope;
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
    private int lfoDelay;
    private int left;
    private int right;
    private int previousLeft;
    private int previousRight;

    NormalSynthVoice(Region region, int key, int tuning, int modulation, int left, int right) {
        this.region = region;
        this.key = (byte) key;
        pitchEnvelope = new Envelope(region.pitchEnvelope);
        lfoDelay = region.lfoDelay;
        amplitude = new Envelope(region.amplitude);
        cutoffEnvelope = new Envelope(region.filterEnvelope);
        int pitchFromFilterKey = trackedKey() - region.filterKey;
        int filterIndex = region.tracking == 0 ? region.cutoff + pitchFromFilterKey
                : region.cutoff - (pitchFromFilterKey >> (region.tracking - 1));
        filterIndex = Math.max(16, Math.min(112, filterIndex)) - 16;
        int base = region.filterTable * 97;
        cutoff = NormalSynthData.CUTOFF[base + filterIndex];
        minCutoff = NormalSynthData.CUTOFF[base];
        maxCutoff = NormalSynthData.CUTOFF[base + 96];
        damping = NormalSynthData.DAMPING[base + filterIndex];
        loopStart = region.loopStart << PHASE_BITS;
        loopEnd = region.loopEnd << PHASE_BITS;
        loopLength = loopEnd - loopStart;
        setPitch(tuning, false);
        lfoDepth = depth(modulation);
        gain(left, right);
        previousLeft = q15(this.left, amplitude.value);
        previousRight = q15(this.right, amplitude.value);
    }

    private int trackedKey() {
        if (region.pitchMode == 2) return 64;
        if (region.pitchMode == 1) return 64 + (key - region.transpose - 64) / 4;
        return key;
    }

    void pitch(int tuning) {
        setPitch(tuning, true);
    }

    private void setPitch(int tuning, boolean update) {
        int note = trackedKey() + region.transpose;
        if (region.pitchMode == 1) {
            // A live pitch bend applies the transpose a second time.
            if (update) note += region.transpose;
            tuning += ((key - region.transpose - 64) % 4) << 14;
        }
        int pitch = ((note - 129) << 16) + (region.fine << 10) + tuning;
        int shift = 6;
        if (pitch < 0) {
            int octaves = (-1 - pitch) / PITCH_OCTAVE + 1;
            pitch += octaves * PITCH_OCTAVE;
            shift += octaves;
        }
        if ((pitch >> 9) >= 8192) {
            pitchStep = -1;
            return;
        }
        int coefficient = NormalSynthData.PITCH[pitch >> 9];
        int upper = ((region.rate >>> 16) * coefficient) >>> shift;
        int lower = shift >= 16 ? 0 : ((region.rate & 0xFFFF) * coefficient) >>> (shift + 16);
        pitchStep = upper + lower;
    }

    private int depth(int modulation) {
        return NormalSynthData.MODULATION_DEPTH[Math.min(127, modulation + region.vibrato)];
    }

    void modulation(int modulation) {
        lfoDepth = depth(modulation);
        lfoDelay = 0;
    }

    void gain(int left, int right) {
        this.left = q15(left, region.gain);
        this.right = q15(right, region.gain);
    }

    void release(boolean forced) {
        amplitude.release(forced);
        if (!forced) {
            pitchEnvelope.release(false);
            cutoffEnvelope.release(false);
        }
    }

    int priority() {
        return amplitude.attacking() ? 32767 : amplitude.value;
    }

    boolean renderBlock(int[] samples, int offset) {
        if (pitchStep < 0) return false;
        lfoPhase += lfoStep;
        int triangle = ((lfoPhase < 0 ? ~lfoPhase : lfoPhase) >> 16) - 0x4000;
        int bend = lfoDepth * triangle >> 14;
        int step = q13(q13(pitchStep, bend + 8192), pitchEnvelope.value);
        if (step < 0) return false;
        if (lfoDelay >= 0 && lfoDelay-- == 0) lfoStep = region.lfoStep;
        int[] depth = triangle < 0 ? NormalSynthData.LFO_NEGATIVE : NormalSynthData.LFO_POSITIVE;
        int level = 8192 + (depth[region.tremolo] * triangle >> 14);
        int modulated = q13(cutoff, 8192 + (depth[region.filterDepth] * triangle >> 14));
        int coefficient = Math.max(minCutoff, Math.min(maxCutoff, q13(modulated, cutoffEnvelope.value)));
        pitchEnvelope.advance();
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
        if (samples == null) {
            // The duration scan needs the exact loop crossings but no filter history.
            long end = position + (long) step * BLOCK_FRAMES;
            if (end >= loopEnd) {
                if (loopLength < step) return false;
                end = loopStart + (end - loopStart) % loopLength;
            }
            position = (int) end;
            return amplitude.attacking() || amplitude.value >= 32;
        }
        for (int i = 0; i < BLOCK_FRAMES; i++) {
            int index = region.sampleOffset + (position >> PHASE_BITS);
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
            int filtered;
            switch (region.filterMode) {
                case 1: filtered = filterLow; break;
                case 2: filtered = high; break;
                case 3: filtered = filterBand; break;
                default: filtered = raw;
            }
            samples[offset++] += q16(q16(filtered, leftGain >> 16) << 7, level);
            samples[offset++] += q16(q16(filtered, rightGain >> 16) << 7, level);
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
        final boolean last;
        final byte[] samples;
        final int sampleOffset, loopStart, loopEnd, rate;
        final int transpose, fine, pitchMode;
        final int filterKey, cutoff, filterMode, tracking, filterTable;
        final int gain, lfoStep, vibrato, filterDepth, tremolo, lfoDelay;
        final EnvelopeSpec pitchEnvelope, amplitude, filterEnvelope;

        Region(byte[] row, byte[] samples, int[] info) {
            this(row, samples, 0, info[0], info[1], info[2]);
        }

        Region(byte[] row, byte[] samples, int sampleOffset, int loopStart, int loopEnd, int rate) {
            this.samples = samples;
            this.sampleOffset = sampleOffset;
            this.loopStart = loopStart;
            this.loopEnd = loopEnd;
            this.rate = rate;
            highestKey = row[0] & 127;
            last = row[0] < 0;
            filterKey = row[2] & 255;
            fine = row[3];
            transpose = row[4];
            pitchMode = ((row[28] & 255) >> 6) | ((row[5] & 128) >> 7) | ((row[6] & 128) >> 6);
            lfoStep = NormalSynthData.LFO_STEP[row[5] & 127] << 7;
            vibrato = row[6] & 127;
            filterDepth = row[7] & 127;
            tremolo = row[8] & 127;
            lfoDelay = NormalSynthData.DELAY[row[9]];
            pitchEnvelope = new EnvelopeSpec(row, 10, 13);
            cutoff = row[17] & 255;
            filterEnvelope = new EnvelopeSpec(row, 18, 21);
            amplitude = new EnvelopeSpec(row, 25, 28);
            gain = NormalSynthData.GAIN[row[30]];
            filterMode = row[31] & 3;
            tracking = (row[31] >> 2) & 3;
            filterTable = (row[31] & 255) >> 4;
        }
    }

    private static final class EnvelopeSpec {
        final int initial, peak, sustain, released;
        final int delay, attackRate, decayRate, releaseRate;

        EnvelopeSpec(byte[] row, int rates, int levels) {
            delay = NormalSynthData.DELAY[row[rates]];
            attackRate = NormalSynthData.RATE[row[rates]];
            decayRate = NormalSynthData.RATE[row[rates + 1]];
            releaseRate = NormalSynthData.RATE[row[rates + 2]];
            if (levels == 28) {
                initial = NormalSynthData.GAIN[(row[28] & 63) * 2];
                peak = 32767;
                sustain = NormalSynthData.GAIN[row[29]];
                released = 0;
            } else {
                int[] table = NormalSynthData.ENVELOPE;
                initial = table[row[levels] & 255];
                sustain = table[row[levels + 1] & 255];
                released = table[row[levels + 2] & 255];
                peak = table[row[levels + 3] & 255];
            }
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
