package audio;

import mld.semantic.FtPatchCommand;
import mld.semantic.MachineSynthCommand.WaveformTransfer;

/** FT oscillator references and the coefficients read by a synthesis voice. */
final class FtSynthPatch implements Cloneable {
    static final Wave SILENT_WAVE = new Wave(new byte[5], 0, 1 << 12, 64, 1024, 0);

    Wave first = SILENT_WAVE;
    Wave second = SILENT_WAVE;
    int firstGain;
    int secondGain;
    int level;
    int fixedKey = -1;
    int attack;
    int decay;
    int release;
    int sustain;
    int filterAttack;
    int filterDecay;
    int filterRelease;
    int filterSustain;
    int filterMode;
    int cutoff;
    int resonance;
    int filterDepth;
    int filterKey;
    int keyTrack;
    int lfoShape;
    int lfoPitch;
    int lfoRate;
    int lfoDelay;
    int lfoAmplitude;

    FtSynthPatch copy() {
        try {
            return (FtSynthPatch)super.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    void apply(FtPatchCommand.Edit edit) {
        int value = edit.value(0);
        switch (edit.operation) {
            case TUNE:
                first = first.tune(value, 1024 + FtSynthTables.TUNE[edit.value(1) - 29]);
                break;
            case OSCILLATOR_MIX:
                firstGain = value < 128 ? 511 : 4 * (255 - value);
                secondGain = value < 128 ? 4 * value : 511;
                break;
            case LEVEL:
                level = value;
                break;
            case AMPLITUDE_ENVELOPE:
                attack = quantize(FtSynthTables.ATTACK, value) << 4;
                decay = quantize(FtSynthTables.DECAY, edit.value(1));
                release = quantize(FtSynthTables.RELEASE, edit.value(2));
                sustain = edit.value(3) << 10;
                break;
            case FILTER_ENVELOPE:
                filterAttack = quantize(FtSynthTables.FILTER_ATTACK, value) << 4;
                filterDecay = quantize(FtSynthTables.FILTER_DECAY, edit.value(1));
                filterRelease = quantize(FtSynthTables.FILTER_RELEASE, edit.value(2));
                filterSustain = edit.value(3) << 10;
                break;
            case FILTER_MODE:
                filterMode = value;
                break;
            case CUTOFF:
                cutoff = quantize(FtSynthTables.CUTOFF, value) << 4;
                break;
            case RESONANCE:
                resonance = quantize(FtSynthTables.RESONANCE, value);
                break;
            case FILTER_DEPTH:
                filterDepth = quantize(FtSynthTables.FILTER_DEPTH, value);
                break;
            case KEY_TRACK:
                filterKey = value;
                keyTrack = edit.value(1) << 4;
                break;
            case LFO_SHAPE:
                lfoShape = value;
                break;
            case LFO_RATE:
                lfoRate = quantize(FtSynthTables.LFO_RATE, value);
                break;
            case LFO_PITCH:
                lfoPitch = quantize(FtSynthTables.LFO_PITCH, value);
                break;
            case LFO_AMPLITUDE:
                lfoAmplitude = quantize(FtSynthTables.LFO_AMPLITUDE, value);
                break;
            case LFO_DELAY:
                lfoDelay = value;
                break;
            default:
                throw new IllegalArgumentException("FT source edits require tone state");
        }
    }

    private static int quantize(int[] table, int value) {
        int index = 0;
        while (index + 1 < table.length && table[index] < value) index++;
        return table[index];
    }

    static final class Wave {
        final byte[] samples;
        final int loopStart;
        final int loopEnd;
        final int root;
        final int step;
        final int mode;

        Wave(byte[] samples, int loopStart, int loopEnd, int root, int step, int mode) {
            this.samples = samples;
            this.loopStart = loopStart;
            this.loopEnd = loopEnd;
            this.root = root;
            this.step = step;
            this.mode = mode;
        }

        static Wave allocate(WaveformTransfer waveform) {
            // The interpolation window reads three points ahead of the integer phase.
            int length = Math.max(waveform.sampleCount, waveform.loopEnd + 3);
            return new Wave(new byte[length],
                    waveform.loopStart << 12, waveform.loopEnd << 12, 64, 1024, 0);
        }

        Wave tune(int root, int step) {
            return new Wave(samples, loopStart, loopEnd, root, step, mode);
        }

        Wave withSamples(Wave source) {
            return new Wave(source.samples, source.loopStart, source.loopEnd, root, step, mode);
        }
    }
}
