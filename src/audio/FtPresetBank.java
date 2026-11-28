package audio;

/** Factory tone tables and waveform data packaged with the player. */
final class FtPresetBank {
    private final Preset[][] banks;

    private FtPresetBank(Preset[][] banks) {
        this.banks = banks;
    }

    static FtPresetBank bundled() {
        return Bundled.BANK;
    }

    private static final class Bundled {
        static final FtPresetBank BANK = new FtPresetBank(FtPresetData.load());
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

    static final class Preset {
        final int lowestKey;
        final int[] highestKeys;
        final FtSynthPatch[] regions;

        Preset(int lowestKey, int[] highestKeys, FtSynthPatch[] regions) {
            this.lowestKey = lowestKey;
            this.highestKeys = highestKeys;
            this.regions = regions;
        }
    }
}
