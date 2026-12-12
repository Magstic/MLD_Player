package export;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/** Handset matches documented for the sampled layouts the converter writes. */
final class SampledMldHandsets {
    private SampledMldHandsets() {}

    static List<String> forOutput(SampledMldTarget.Version version, SampledMldTarget.Codec codec,
            int rate, int channels) {
        switch (codec) {
            case NEC:
                return Arrays.asList("N503i", "N210i", "N211i", "N503iS", "N504i", "N504iS", "N251i", "N251iS");
            case F503:
                return Arrays.asList("F503i", "F503iS", "F211i");
            case P211:
                return Arrays.asList("P211i", "P504i", "P251i", "P900i", "P901i");
            case D211_G726_2:
            case D211_G726_4:
                return Arrays.asList("D211i", "D504i", "D251i");
            case DEVICE_ADPCM:
                return Collections.singletonList("SH505i");
            case P900_ADPCM:
                return Arrays.asList("P900i", "P901i", "P902i", "P700i", "P701i", "P702i");
            case N505_AWC2:
                return Arrays.asList("N505i", "N505iS", "N506i", "N900i", "N901iC", "N902i");
            case P505_G726_2:
            case P505_G726_4:
                return Arrays.asList("P505i", "P505iS", "P252i", "P252iS", "P506iC", "P213i");
            case D505_G726_2:
            case D505_G726_4:
                if (channels == 1 && rate == 8000) {
                    return Arrays.asList("D505i", "D505iS", "D506i", "D900i", "D252i");
                }
                return Arrays.asList("D505i", "D505iS", "D506i", "D900i");
            case SO505IS_G726_2:
            case SO505IS_G726_4:
                return Arrays.asList("SO505iS", "SO506iC", "premini-II");
            case ADPCM:
                if (version != SampledMldTarget.Version.MFI_4 || rate > 16000 || (rate == 4000 && channels == 2)) break;
                if (rate <= 8000 && channels == 1) return Arrays.asList("SA700i", "SA700iS", "SA800i");
                return Collections.singletonList("SA700i");
            case G726_2:
            case G726_4:
                return adatG726(version, codec.bits, rate, channels);
            case IMA:
                if (version == SampledMldTarget.Version.MFI_4 && channels == 1 && rate <= 16000) {
                    return Collections.singletonList("M702 series");
                }
                break;
            default:
                break;
        }
        return Collections.emptyList();
    }

    private static List<String> adatG726(SampledMldTarget.Version version, int bits, int rate, int channels) {
        // The authoring tools encode their 4 kHz option as 8 kHz, 2-bit mono.
        boolean narrowBand = rate == 8000 && channels == 1;
        if (bits == 2 && !narrowBand && (rate != 32000 || channels != 1)) {
            return Collections.emptyList();
        }
        if (rate == 32000 && channels == 2) return Collections.emptyList();
        if (version == SampledMldTarget.Version.MFI_5) return Arrays.asList("P903i", "N905i");
        if (bits == 4 && rate == 16000 && channels == 2) {
            return Arrays.asList("SA702i", "D903i", "SO706i");
        }
        if (channels == 2 || rate == 32000) {
            if (bits == 2) return Collections.singletonList("SA702i");
            return Arrays.asList("SA702i", "D903i");
        }
        return Arrays.asList("SA702i", "SA702iS", "D903i", "D903iTV", "P903i", "P903iTV", "P903iX",
                "F903i", "F903iX", "F903iBSC", "P904i", "F904i", "D904i", "N905i", "D905i", "P905i",
                "F905i", "P906i", "F906i", "SO906i", "SO703i", "F704i", "SO704i", "L704i", "D704i",
                "L705i", "L705iX", "SO706i", "L852i");
    }
}
