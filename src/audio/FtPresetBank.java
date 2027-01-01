package audio;

import java.io.IOException;

/** Factory tone tables and waveform data packaged with the player. */
final class FtPresetBank {
    private static final FtPresetBank BANK = new FtPresetBank();
    private final Preset[][] banks = new Preset[128][];

    static FtPresetBank bundled() {
        return BANK;
    }

    private FtPresetBank() {
        try (SynthData input = new SynthData("fuetrek.bin")) {
            input.requireHeader("FTP2");
            byte[][] waves = input.readWaveforms();
            FtSynthPatch.Wave[] oscillators = new FtSynthPatch.Wave[input.readUnsignedShort()];
            for (int i = 0; i < oscillators.length; i++) oscillators[i] = readWave(input, waves);
            int count = input.readUnsignedShort();
            for (int i = 0; i < count; i++) {
                int kind = input.readUnsignedByte();
                int program = input.readUnsignedByte();
                if (kind >= banks.length || program >= 128) throw new IOException("Invalid Fuetrek instrument");
                if (banks[kind] == null) banks[kind] = new Preset[128];
                banks[kind][program] = new Preset(input, oscillators);
            }
            input.requireEnd();
        } catch (IOException e) {
            throw new IllegalStateException("Cannot load Fuetrek instruments", e);
        }
    }

    FtSynthPatch lookup(int kind, int program, int key) {
        if (key < 0 || key > 127 || program < 0 || program > 127) return null;
        boolean melodic = (kind & 1) != 0;
        int index = melodic ? program : key;
        Preset[] bank = kind >= 0 && kind < banks.length ? banks[kind] : null;
        Preset[] fallback = banks[melodic ? 121 : 120];
        if (bank != null && bank != fallback) {
            FtSynthPatch patch = lookup(bank[index], key);
            if (patch != null) return patch;
        }
        return lookup(fallback[index], key);
    }

    private static FtSynthPatch lookup(Preset preset, int key) {
        if (preset == null || key < preset.lowestKey) return null;
        for (int i = 0; i < preset.regions.length; i++) {
            if (key <= preset.highestKeys[i]) return preset.regions[i];
        }
        return null;
    }

    private static final class Preset {
        final int lowestKey;
        final int[] highestKeys;
        final FtSynthPatch[] regions;

        Preset(SynthData input, FtSynthPatch.Wave[] oscillators) throws IOException {
            lowestKey = input.readUnsignedByte();
            int count = input.readUnsignedByte();
            highestKeys = new int[count];
            regions = new FtSynthPatch[count];
            for (int i = 0; i < count; i++) {
                highestKeys[i] = input.readUnsignedByte();
                regions[i] = readPatch(input, oscillators);
            }
        }
    }

    private static FtSynthPatch readPatch(SynthData input, FtSynthPatch.Wave[] oscillators) throws IOException {
        FtSynthPatch patch = new FtSynthPatch();
        patch.first = oscillators[input.readIndex(oscillators.length)];
        patch.second = oscillators[input.readIndex(oscillators.length)];
        patch.firstGain = input.readShort();
        patch.secondGain = input.readShort();
        patch.level = input.readShort();
        patch.fixedKey = input.readShort();
        patch.attack = input.readShort();
        patch.decay = input.readShort();
        patch.release = input.readShort();
        patch.sustain = input.readShort();
        patch.filterAttack = input.readShort();
        patch.filterDecay = input.readShort();
        patch.filterRelease = input.readShort();
        patch.filterSustain = input.readShort();
        patch.filterMode = input.readShort();
        patch.cutoff = input.readShort();
        patch.resonance = input.readShort();
        patch.filterDepth = input.readShort();
        patch.filterKey = input.readShort();
        patch.keyTrack = input.readShort();
        patch.lfoShape = input.readShort();
        patch.lfoPitch = input.readShort();
        patch.lfoRate = input.readShort();
        patch.lfoDelay = input.readShort();
        patch.lfoAmplitude = input.readShort();
        return patch;
    }

    private static FtSynthPatch.Wave readWave(SynthData input, byte[][] waves) throws IOException {
        byte[] samples = waves[input.readIndex(waves.length)];
        // Factory loop points are integral sample positions. Playback uses 12 fractional bits.
        int start = input.readUnsignedShort() << 12;
        int end = input.readUnsignedShort() << 12;
        int root = input.readUnsignedByte();
        int step = input.readUnsignedShort();
        int mode = input.readUnsignedByte();
        return new FtSynthPatch.Wave(samples, start, end, root, step, mode);
    }
}
