package audio;

import java.io.IOException;

/** Selects the waveform for each instrument, key range and layer in one ROHM sound set. */
final class RohmPresetBank {
    private static final RohmPresetBank[] BANKS = load();
    private final int[][] tones;
    private final byte[][] waves;
    private final int[][] info;
    private final NormalSynthVoice.Region[] regions = new NormalSynthVoice.Region[640];

    static RohmPresetBank bundled(int set) {
        if (set < 0 || set >= BANKS.length) throw new IllegalArgumentException("Unknown factory set");
        return BANKS[set];
    }

    private static RohmPresetBank[] load() {
        try (SynthData input = new SynthData("rohm.bin")) {
            input.requireHeader("RHP2");
            byte[][] samples = input.readWaveforms();
            byte[][] waves = new byte[input.readUnsignedShort()][];
            int[][] info = new int[waves.length][3];
            for (int i = 0; i < waves.length; i++) {
                waves[i] = samples[input.readIndex(samples.length)];
                info[i][0] = input.readUnsignedShort();
                info[i][1] = input.readUnsignedShort();
                info[i][2] = input.readInt();
            }

            // Region 0 is empty. The shared descriptor index replaces the local wave number at byte 1.
            NormalSynthVoice.Region[] regions = new NormalSynthVoice.Region[input.readUnsignedShort() + 1];
            byte[] row = new byte[32];
            for (int i = 1; i < regions.length; i++) {
                int wave = input.readIndex(waves.length);
                row[0] = input.readByte();
                input.readFully(row, 2, 30);
                regions[i] = new NormalSynthVoice.Region(row, waves[wave], info[wave]);
            }

            int[][][] tables = new int[input.readUnsignedByte()][256][3];
            for (int[][] table : tables) {
                for (int[] tone : table) {
                    tone[0] = input.readUnsignedByte();
                    tone[1] = input.readUnsignedShort();
                    tone[2] = input.readUnsignedShort();
                }
            }
            RohmPresetBank[] banks = new RohmPresetBank[5];
            for (int i = 0; i < banks.length; i++) {
                banks[i] = new RohmPresetBank(input, waves, info, regions, tables);
            }
            input.requireEnd();
            return banks;
        } catch (IOException e) {
            throw new IllegalStateException("Cannot load ROHM instruments", e);
        }
    }

    private RohmPresetBank(SynthData input, byte[][] sharedWaves, int[][] sharedInfo,
            NormalSynthVoice.Region[] sharedRegions, int[][][] tables) throws IOException {
        // Resolve all references on load so custom tones and notes keep using set-local indices.
        waves = new byte[input.readUnsignedShort()][];
        info = new int[waves.length][];
        for (int i = 0; i < waves.length; i++) {
            int index = input.readIndex(sharedWaves.length);
            waves[i] = sharedWaves[index];
            info[i] = sharedInfo[index];
        }
        for (int i = 0; i < regions.length; i++) {
            regions[i] = sharedRegions[input.readIndex(sharedRegions.length)];
        }
        int table = input.readUnsignedByte();
        if (table >= tables.length) throw new IOException("Invalid ROHM tone table " + table);
        tones = tables[table];
    }

    NormalSynthVoice.Region factoryWave(byte[] row) {
        int wave = row[1] & 255;
        return wave < waves.length ? new NormalSynthVoice.Region(row, waves[wave], info[wave]) : null;
    }

    NormalSynthVoice.Region lookup(int kind, int program, int key, int layer) {
        if (key < 0 || key > 127 || program < 0 || program > 127 || kind == 255) return null;
        int index = toneIndex(kind, program, key);
        NormalSynthVoice.Region region = region(index, key, layer);
        if (region != null || (layer == 1 && region(index, key, 0) != null)) return region;
        // A missing bank-52 key falls back to the melodic program, not the standard drum kit.
        if (kind == 120 || kind == 121) return null;
        return region(program, key, layer);
    }

    private NormalSynthVoice.Region region(int index, int key, int layer) {
        if (index < 0) return null;
        int[] tone = tones[index];
        if (index >= 128 && index <= 221) key = tone[0] & 127;
        if (key < tone[0]) return null;
        for (int i = 1; i < tone.length; i++) {
            int row = tone[i];
            if (row == 0xFFF) break;
            while (row < regions.length) {
                NormalSynthVoice.Region region = regions[row++];
                if (region == null) break;
                if (key <= region.highestKey) {
                    if (layer-- == 0) return region;
                    break;
                }
                if (region.last) break;
            }
        }
        return null;
    }

    static int toneIndex(int kind, int program, int key) {
        if (program < 0 || program > 127) return -1;
        switch (kind) {
            case 121: return program;
            case 120:
                if (key < 35 || key > 81) return -1;
                if (program == 25) {
                    if (key <= 36) return key + 172;
                    if (key >= 38 && key <= 50) return key + 171;
                }
                return key + 93;
            case 20: return key >= 35 && key <= 66 ? key + 140 : -1;
            case 125: return program <= 5 ? 222 + program : -1;
            case 17: return program < 16 ? 228 + program : -1;
            default: return -1;
        }
    }
}
