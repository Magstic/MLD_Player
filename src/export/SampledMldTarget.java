package export;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import mld.semantic.AudioProgram.AudioType;

/** Sample export choices backed by a verified codec and container layout. */
public final class SampledMldTarget {
    public enum Version {
        MFI_2("MFi 2", "0200", Codec.NEC, Codec.F503, Codec.P211, Codec.D211_G726_4, Codec.D211_G726_2),
        MFI_3_0("MFi 3.0", "0300", Codec.DEVICE_ADPCM, Codec.N505_AWC2, Codec.P505_G726_4, Codec.P505_G726_2,
                Codec.D505_G726_4, Codec.D505_G726_2),
        MFI_3_1("MFi 3.1", "0301", Codec.P900_ADPCM, Codec.SO505IS_G726_4, Codec.SO505IS_G726_2),
        MFI_4("MFi 4", "0400", Codec.ADPCM, Codec.G726_4, Codec.G726_2, Codec.AWC2, Codec.IMA),
        MFI_5("MFi 5", "0500", Codec.ADPCM, Codec.G726_4, Codec.G726_2, Codec.AWC2, Codec.IMA);

        private final String label;
        final String header;
        private final Codec[] codecs;

        Version(String label, String header, Codec... codecs) {
            this.label = label;
            this.header = header;
            this.codecs = codecs;
        }

        public Codec[] codecs() { return codecs.clone(); }

        @Override
        public String toString() { return label; }
    }

    enum Layout {
        ADAT, LEGACY_GATE, INLINE_ADPCM, CACHED_ADPCM, INLINE_G726, COUNTED_G726, COMPACT_AWC2
    }

    public enum Codec {
        NEC("N503i · ADPCM", AudioType.NEC_LEGACY_ADPCM, Layout.LEGACY_GATE, 0x11, 4, 0, 4000, 8000),
        F503("F503i · ADPCM", AudioType.NEC_LEGACY_ADPCM, Layout.LEGACY_GATE, 0x21, 4, 0, 4000, 8000),
        P211("P211i · ADPCM", AudioType.MFI_8000, Layout.INLINE_ADPCM, 0x41, 4, 0, 4000, 8000),
        D211_G726_4("D211i · G.726 4-bit", AudioType.MFI_8001, Layout.INLINE_G726, 0x61, 4, 0, 8000),
        D211_G726_2("D211i · G.726 2-bit", AudioType.MFI_8001, Layout.INLINE_G726, 0x61, 2, 0, 8000),
        DEVICE_ADPCM("SH505i · ADPCM", AudioType.MFI_8000, Layout.CACHED_ADPCM, 0x71, 4, 0, 4000, 8000, 16000),
        P900_ADPCM("P900i · ADPCM", AudioType.MFI_8000, Layout.CACHED_ADPCM, 0x41, 4, 0, 4000, 8000, 16000),
        D505_G726_4("D505i · G.726 4-bit", AudioType.MFI_8001, Layout.INLINE_G726, 0x61, 4, 16000, 8000, 16000, 32000),
        D505_G726_2("D505i · G.726 2-bit", AudioType.MFI_8001, Layout.INLINE_G726, 0x61, 2, 0, 32000),
        P505_G726_4("P505i · G.726 4-bit", AudioType.MFI_8001, Layout.COUNTED_G726, 0x41, 4, 16000, 8000, 16000, 32000),
        P505_G726_2("P505i · G.726 2-bit", AudioType.MFI_8001, Layout.COUNTED_G726, 0x41, 2, 0, 32000),
        SO505IS_G726_4("SO505iS · G.726 4-bit", AudioType.MFI_8001, Layout.COUNTED_G726, 0x31, 4, 16000, 8000, 16000, 32000),
        SO505IS_G726_2("SO505iS · G.726 2-bit", AudioType.MFI_8001, Layout.COUNTED_G726, 0x31, 2, 0, 32000),
        N505_AWC2("N505i · AWC2", AudioType.MFI_8002, Layout.COMPACT_AWC2, 0x11, 4, 16000, 4000, 8000, 16000),
        ADPCM("ADPCM · 4-bit", AudioType.MFI_8000, Layout.ADAT, 0x80, 4, 32000, 4000, 8000, 16000, 32000),
        G726_4("G.726 · 4-bit", AudioType.MFI_8001, Layout.ADAT, 0x81, 4, 32000, 8000, 16000, 32000),
        G726_2("G.726 · 2-bit", AudioType.MFI_8001, Layout.ADAT, 0x81, 2, 32000, 8000, 16000, 32000),
        AWC2("AWC2 · 4-bit", AudioType.MFI_8002, Layout.ADAT, 0x82, 4, 32000, 4000, 8000, 16000, 32000),
        IMA("IMA ADPCM · 4-bit", AudioType.MFI_8003, Layout.ADAT, 0x83, 4, 32000, 8000, 16000, 32000);

        private final String label;
        final AudioType type;
        final Layout layout;
        final int prefix;
        final int bits;
        private final int maxStereoRate;
        private final int[] sampleRates;

        Codec(String label, AudioType type, Layout layout, int prefix, int bits, int maxStereoRate,
                int... sampleRates) {
            this.label = label;
            this.type = type;
            this.layout = layout;
            this.prefix = prefix;
            this.bits = bits;
            this.maxStereoRate = maxStereoRate;
            this.sampleRates = sampleRates;
        }

        public int[] sampleRates() { return sampleRates.clone(); }

        public boolean supportsStereo(int sampleRate) {
            return sampleRate >= (layout == Layout.ADAT ? 4000 : 8000) && sampleRate <= maxStereoRate;
        }

        @Override
        public String toString() { return label; }
    }

    final Version version;
    final Codec codec;
    final int sampleRate;
    final int channels;

    public SampledMldTarget(Version version, Codec codec, int sampleRate, int channels) {
        if (!supports(version, codec, sampleRate, channels)) {
            throw new IllegalArgumentException("Unsupported MFi version, codec, rate, or channel combination.");
        }
        this.version = version;
        this.codec = codec;
        this.sampleRate = sampleRate;
        this.channels = channels;
    }

    /** Handsets documented for this exact output; an empty list indicates no known match. */
    public static List<String> documentedHandsets(Version version, Codec codec, int sampleRate, int channels) {
        return supports(version, codec, sampleRate, channels)
                ? Collections.unmodifiableList(SampledMldHandsets.forOutput(version, codec, sampleRate, channels))
                : Collections.emptyList();
    }

    private static boolean supports(Version version, Codec codec, int sampleRate, int channels) {
        return Arrays.asList(version.codecs).contains(codec)
                && Arrays.binarySearch(codec.sampleRates, sampleRate) >= 0
                && (channels == 1 || (channels == 2 && codec.supportsStereo(sampleRate)));
    }
}
