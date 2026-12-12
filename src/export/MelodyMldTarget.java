package export;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

/** Handsets that can share one melody layout and arrangement policy. */
public enum MelodyMldTarget {
    P502(MfiVersion.MFI_1, "P502 / P209 / D502 / D209 / SO502", 3, 5 * 1024, Sound.PRESET, Bend.NONE),
    N502(MfiVersion.MFI_1, "N502 / N209 / F209", 4, 5 * 1024, Sound.MA1, Bend.NONE),

    P503(MfiVersion.MFI_2, "P503 / P210 / D503 / D210", 16, 10 * 1024, Sound.PCM, Bend.NONE),
    SO503(MfiVersion.MFI_2, "SO503 / SO210", 16, 10 * 1024, Sound.PCM, Bend.SONY),
    N503(MfiVersion.MFI_2, "N503 / N210", 16, 10 * 1024, Sound.MA2, Bend.NEC),
    F503(MfiVersion.MFI_2, "F503 / F210", 16, 10_000, Sound.MA2, Bend.FUJITSU),
    R692(MfiVersion.MFI_2, "R692", 16, 10_000, Sound.MA2, Bend.R692),
    P211(MfiVersion.MFI_2, "P211", 32, 10 * 1024, Sound.PCM, Bend.NONE),
    D211(MfiVersion.MFI_2, "D211", 24, 10 * 1024, Sound.PCM, Bend.NONE),

    P504(MfiVersion.MFI_3_0, "P504 / F504 / F2051 / F251", 32, 10 * 1024, Sound.PCM, Bend.NONE),
    D504(MfiVersion.MFI_3_0, "D504 / SH251 / D251", 32, 10 * 1024, Sound.PCM, Bend.NONE),
    N504(MfiVersion.MFI_3_0, "N504 / N2051 / P2102 / N251", 16, 10 * 1024, Sound.MA3, Bend.STANDARD),
    SO504(MfiVersion.MFI_3_0, "SO504", 16, 10 * 1024, Sound.MA3, Bend.STANDARD),
    D252(MfiVersion.MFI_3_0, "D252", 64, 20 * 1024, Sound.PCM, Bend.NONE),

    F505(MfiVersion.MFI_3_1, "F505 / F900 / SH505 / P900 / F506 / F900iT / F900iC / P900iV",
            64, 20 * 1024, Sound.PCM, Bend.NONE),
    P505(MfiVersion.MFI_3_1, "P505 / D505 / SH252 / SO505iS / P506 / D505iS / D506 / D900"
            + " / SH505iS / SH506 / SH900 / SO506", 64, 20 * 1024, Sound.PCM, Bend.NONE),
    N505(MfiVersion.MFI_3_1, "N505 / N506 / N900 / N900iV", 16, 20 * 1024, Sound.MA5, Bend.STANDARD),
    SO505(MfiVersion.MFI_3_1, "SO505", 16, 20 * 1024, Sound.MA3, Bend.STANDARD),
    N905(MfiVersion.MFI_3_1, "N905i", 128, 100 * 1024, Sound.PCM, Bend.NONE),

    P901(MfiVersion.MFI_4, "P901i / D901i / F901iC / SA700i / P902i / D902i / F902i",
            64, 100 * 1024, Sound.PCM, Bend.NONE),
    SH901(MfiVersion.MFI_4, "SH901iC", 64, 100 * 1024, Sound.PCM, Bend.NONE),
    SH902(MfiVersion.MFI_4, "SH902i / SO902i", 128, 100 * 1024, Sound.PCM, Bend.NONE),
    N901(MfiVersion.MFI_4, "N901iC", 16, 100 * 1024, Sound.MA5, Bend.STANDARD),
    N902(MfiVersion.MFI_4, "N902i", 16, 100 * 1024, Sound.MA7, Bend.STANDARD);

    enum Sound { PRESET, MA1, MA2, MA3, MA5, MA7, PCM }

    enum Bend { NONE, NEC, FUJITSU, R692, SONY, STANDARD }

    public final MfiVersion version;
    final Sound sound;
    final Bend bend;
    final int voices;
    final int maxBytes;
    private final List<String> models;
    private final String label;

    MelodyMldTarget(MfiVersion version, String models, int voices, int maxBytes,
            Sound sound, Bend bend) {
        this.version = version;
        this.models = Collections.unmodifiableList(Arrays.asList(models.split(" / ")));
        this.voices = voices;
        this.sound = sound;
        this.bend = bend;
        this.maxBytes = maxBytes;
        String size = maxBytes % 1024 == 0 ? maxBytes / 1024 + " KiB"
                : String.format(Locale.ROOT, "%,d B", maxBytes);
        String voiceCount = pcmVoices() > 0 ? voices + " FM + " + pcmVoices() + " PCM" : voices + " voices";
        label = this.models.get(0) + " · " + voiceCount + " · ≤ " + size;
    }

    public static MelodyMldTarget[] forVersion(MfiVersion version) {
        return Arrays.stream(values()).filter(target -> target.version == version).toArray(MelodyMldTarget[]::new);
    }

    boolean legacy() { return version == MfiVersion.MFI_1; }

    int pcmVoices() { return sound == Sound.MA3 ? 8 : sound == Sound.MA5 ? 16 : 0; }

    int timebase() {
        switch (this) {
            case D504:
            case D252:
            case P505:
            case SH901:
            case SH902:
                return 48;
            default:
                return legacy() || reservesEffectsLane() ? 48 : 120;
        }
    }

    boolean reservesEffectsLane() { return this == P503 || this == SO503; }

    int extendedStatus() {
        if (version == MfiVersion.MFI_4) return 1;
        if (!version.isVersion3()) return -1;
        return this == N504 || this == N505 ? 1 : 0;
    }

    int lowestKey(boolean drum) {
        if (legacy()) return 45;
        if (!drum) return 21;
        return sound == Sound.MA2 ? 24 : yamahaToneRange() ? 13 : 35;
    }

    int highestKey(boolean drum) {
        if (legacy()) return 107;
        if (drum) return sound == Sound.MA2 ? 84 : yamahaToneRange() ? 91 : 81;
        return yamahaToneRange() ? 114 : 119;
    }

    private boolean yamahaToneRange() {
        return pcmVoices() > 0 || sound == Sound.MA7;
    }

    public List<String> modelNames() {
        return models;
    }

    @Override
    public String toString() {
        return label;
    }
}
