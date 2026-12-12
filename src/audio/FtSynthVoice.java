package audio;

/** A single FT voice in the 32 kHz integer synthesis stage. */
final class FtSynthVoice {
    static final int BLOCK_FRAMES = 128;
    private static final int[] PITCH = {
        271, 287, 304, 322, 341, 362, 383, 406, 430, 456, 483, 512,
        271, 287, 304, 322, 341, 362, 383, 406, 430, 456, 483
    };

    private FtSynthPatch patch;
    private final Oscillator first;
    private final Oscillator second;
    private final Envelope amplitude;
    private final Envelope cutoff;
    private final int key;
    private final int firstGain;
    private final int secondGain;
    private final int noiseMode;
    private final int level;
    private int left;
    private int right;
    private int keyPitch;
    private int pitchFraction;
    private int filterLow;
    private int filterBand;
    private int noise = 0xFFFF;
    private int lfoShapeValue;
    private int lfoDirection = 1;
    private int lfoDelay;
    private int lfoDelayBlocks;
    private int lfoOutput;
    private int lfoPitchDepth;

    FtSynthVoice(FtSynthPatch patch, int key, int tuning, int modulation) {
        this.patch = patch;
        this.firstGain = patch.firstGain;
        this.secondGain = patch.secondGain;
        this.noiseMode = patch.second.mode;
        this.level = patch.level;
        this.key = key;
        this.first = new Oscillator(patch.first);
        this.second = new Oscillator(patch.second);
        this.amplitude = new Envelope(true);
        this.cutoff = new Envelope(false);
        this.lfoDelay = patch.lfoDelay;
        this.lfoShapeValue = patch.lfoShape == 2 ? 511 : patch.lfoShape == 3 ? -511 : 0;
        setPitch(patch.fixedKey < 0 ? key : patch.fixedKey, tuning);
        modulation(modulation);
    }

    boolean isActive() {
        return amplitude.stage != 0;
    }

    // Only the amplitude envelope determines when a voice ends. Skip oscillators,
    // filtering and panning when measuring duration or skipping pre-seek notes.
    void advanceEnvelopeBlock() {
        if (amplitude.stage == 7) {
            // Forced release advances on every even phase, starting at 120.
            for (int i = 0; i < BLOCK_FRAMES && isActive(); i += 2) {
                amplitude.advance((i + 120) & (BLOCK_FRAMES - 1), 0);
            }
        } else {
            // Startup takes two even phases. The remaining stages step at phase zero.
            if (amplitude.stage == 1) amplitude.advance(120, 0);
            if (amplitude.stage == 2) amplitude.advance(122, 0);
            amplitude.advance(0, 0);
        }
    }

    void gain(int left, int right) {
        this.left = left;
        this.right = right;
    }

    void pitch(int tuning) {
        setPitch(key, tuning);
    }

    private void setPitch(int note, int tuning) {
        // The FT engine clamps the unsigned key at note setup and reads it as signed during synthesis.
        keyPitch = (byte)Math.max(21, (note + (tuning >> 16)) & 255);
        pitchFraction = (tuning >> 11) & 31;
        updateOscillatorSteps();
    }

    void modulation(int modulation) {
        lfoPitchDepth = patch.lfoPitch + (modulation >> 2);
        updateOscillatorSteps();
    }

    void refreshPatch(FtSynthPatch current, int modulation) {
        patch = current;
        lfoDelay = current.lfoDelay;
        modulation(modulation);
    }

    void release(boolean forced) {
        if (isActive()) {
            amplitude.stage = forced ? 7 : 6;
            cutoff.stage = forced ? 7 : 6;
        }
    }

    int nextFrame(int phase) {
        if (!isActive()) return 0;
        if (secondGain > 0 && (noiseMode == 1 || noiseMode == 2)) advanceNoise();
        advanceLfo(phase);
        amplitude.advance(phase, 0);
        int tracking = patch.keyTrack * (patch.filterKey - keyPitch);
        cutoff.advance(phase, tracking);

        int sample = first.sample(firstGain, 0);
        if (secondGain > 0) {
            sample = saturate(sample + second.sample(secondGain, noiseMode));
        }
        int coefficient = cutoff.output >> 4;
        filterLow = saturate(filterLow + roundShift(coefficient * filterBand, 10));
        int high = saturate(sample + roundShift(filterBand * patch.resonance, 10) - filterLow);
        filterBand = saturate(filterBand + roundShift(high * coefficient, 10));
        int filtered = patch.filterMode == 1 ? high : patch.filterMode == 2 ? filterBand : filterLow;
        int amplitudeLevel = saturate(roundShift(amplitude.output * level * 32, 11));
        int l = output(filtered, amplitudeLevel, left);
        int r = output(filtered, amplitudeLevel, right);
        return (l & 0xFFFF) | (r << 16);
    }

    private static int output(int sample, int level, int channelGain) {
        int side = saturate(roundShift(level * ((channelGain >> 2) & ~3), 11));
        return saturate(roundShift(sample * ((side >> 3) & ~7), 9));
    }

    private void advanceNoise() {
        int feedback = (noise >>> 15) & 1;
        int feedbackMask = (feedback << 12) | (feedback << 3) | (feedback << 1);
        noise = (((noise << 1) | feedback) ^ feedbackMask) & 0xFFFF;
    }

    private void advanceLfo(int phase) {
        if (phase == 0) {
            if (lfoDelay != 0) {
                if (++lfoDelayBlocks == 24) {
                    lfoDelayBlocks = 0;
                    lfoDelay--;
                }
            } else if (patch.lfoShape <= 1) {
                lfoShapeValue = (short)(lfoShapeValue + lfoDirection * patch.lfoRate);
                if (Math.abs(lfoShapeValue) >= 511) {
                    lfoShapeValue = lfoDirection * 511;
                    lfoDirection = -lfoDirection;
                }
            } else if (patch.lfoShape == 2) {
                lfoShapeValue = Math.max(0, lfoShapeValue - patch.lfoRate);
            } else {
                lfoShapeValue = Math.min(0, lfoShapeValue + patch.lfoRate);
            }
            int nextOutput = patch.lfoShape == 1 ? lfoDirection * 511 : lfoShapeValue;
            if (lfoOutput != nextOutput) {
                lfoOutput = nextOutput;
                if (lfoPitchDepth != 0) updateOscillatorSteps();
            }
        }
    }

    // Pitch and LFO changes affect the phase step. Samples between those changes reuse it.
    private void updateOscillatorSteps() {
        int lfoPitch = saturate(roundShift(lfoPitchDepth * (lfoOutput << 6), 9)) >> 6;
        first.updateStep(lfoPitch);
        if (secondGain > 0 && noiseMode != 1 && noiseMode != 2) second.updateStep(lfoPitch);
    }

    private final class Oscillator {
        private final FtSynthPatch.Wave wave;
        private int position;
        private int step;

        Oscillator(FtSynthPatch.Wave wave) {
            this.wave = wave;
        }

        void updateStep(int lfoPitch) {
            int difference = keyPitch - wave.root;
            int semitones = difference + (pitchFraction >> 5);
            int octave = semitones / 12;
            int remainder = semitones % 12;
            int fractionStep = 2 * wave.step * (pitchFraction + 512) / 1024;
            int adjustedStep = (short)((lfoPitch + 512) * fractionStep / 512);
            step = ((PITCH[11 + remainder] * adjustedStep) >> 7) & ~7;
            if (difference <= 0) {
                if (octave < 0) step >>= -octave;
            } else {
                step <<= remainder == 0 ? octave : octave + 1;
            }
        }

        int sample(int gain, int mode) {
            if (gain <= 0) return 0;
            int value;
            if (mode == 1 || mode == 2) {
                int bits = (noise >> (2 * (mode - 1))) & 63;
                value = (Integer.reverse(bits) >> 26) << 6;
            } else {
                int[] coefficients = FtSynthTables.INTERPOLATION;
                int fraction = (position >> 3) & 511;
                int index = position >> 12;
                value = (wave.samples[index] * coefficients[512 + fraction]
                        + wave.samples[index + 1] * coefficients[fraction]
                        + wave.samples[index + 2] * coefficients[512 - fraction]
                        + wave.samples[index + 3] * coefficients[1024 - fraction]) >> 9;
                position += step;
                if (position >= wave.loopEnd) {
                    position = wave.loopStart + (position - wave.loopStart) % (wave.loopEnd - wave.loopStart);
                }
            }
            return saturate(roundShift(value * gain, 9));
        }
    }

    private final class Envelope {
        private final boolean isAmplitude;
        int stage = 1;
        int previous;
        int target;
        int value;
        int output;

        Envelope(boolean isAmplitude) {
            this.isAmplitude = isAmplitude;
        }

        void advance(int phase, int tracking) {
            int attack = isAmplitude ? patch.attack : patch.filterAttack;
            int decay = isAmplitude ? patch.decay : patch.filterDecay;
            int release = isAmplitude ? patch.release : patch.filterRelease;
            int sustain = isAmplitude ? patch.sustain : patch.filterSustain;
            if (stage <= 2 || stage == 7 ? (phase & 1) == 0 : phase == 0) {
                previous = target;
                switch (stage) {
                    case 0:
                    case 1:
                        stage++;
                        value = isAmplitude ? interpolate(0, phase) : 0;
                        target = 0;
                        output = isAmplitude ? amplitudeWithLfo() : cutoffBase(tracking);
                        return;
                    case 2:
                        target = attack;
                        if (!isAmplitude && target >= 31744) {
                            target = 31744;
                            stage = 4;
                        } else {
                            stage = 3;
                        }
                        value = target;
                        break;
                    case 3:
                        target = saturate(attack + shiftTowardZero(2047 * target, 11));
                        value = isAmplitude ? interpolate(target, phase) : target;
                        if (target >= 31744) {
                            if (!isAmplitude || value >= 31744) value = target = 31744;
                            stage = 4;
                        }
                        break;
                    case 4:
                        target = (short)shiftTowardZero(decay * target, 11);
                        value = isAmplitude ? interpolate(target, phase) : target;
                        if (target <= sustain) {
                            target = sustain;
                            if (!isAmplitude) value = sustain;
                            stage = 5;
                        }
                        break;
                    case 5:
                        value = target;
                        break;
                    case 6:
                    case 7:
                        target = (short)shiftTowardZero((stage == 7 ? 2012 : release) * target, 11);
                        value = isAmplitude ? interpolate(target, phase) : target;
                        if (value <= 0) {
                            stage = 0;
                            value = 0;
                        }
                        break;
                    default:
                        throw new IllegalStateException("Invalid FT envelope stage");
                }
            } else if (phase != 120) {
                return;
            }
            output = isAmplitude ? amplitudeWithLfo()
                    : (short)(cutoffBase(tracking) + roundShift(value * patch.filterDepth, 11));
        }

        private int interpolate(int end, int phase) {
            return (short)(previous + shiftTowardZero(2 * phase * (end - previous), 8));
        }

        private int amplitudeWithLfo() {
            int lfo = saturate(roundShift((value >> 4) * (lfoOutput << 6), 11));
            int tremolo = saturate(roundShift(lfo * 4 * patch.lfoAmplitude, 11));
            return saturate(tremolo + roundShift(2047 * value, 11));
        }

        private int cutoffBase(int tracking) {
            return saturate(patch.cutoff + roundShift(tracking, 1));
        }
    }

    private static int roundShift(int value, int bits) {
        return (value >> bits) + ((value >> (bits - 1)) & 1);
    }

    private static int shiftTowardZero(int value, int bits) {
        return (value >> bits) + (value < 0 ? 1 : 0);
    }

    private static int saturate(int value) {
        return Math.max(Short.MIN_VALUE, Math.min(Short.MAX_VALUE, value));
    }
}
