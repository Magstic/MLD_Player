package mld.semantic;

/** Source profiles and block framing shared by semantic validation and decoding. */
public final class SampledAudioFormat {
    private SampledAudioFormat() {}

    public static boolean supports8000(int rate, int bits, int channels, int bytes) {
        return bits == 4 && rate > 0 && bytes > 0 && (channels == 1 || channels == 2);
    }

    public static boolean supports8002(int rate, int bits, int channels, int bytes) {
        return bits == 4 && rate > 0
                && (channels == 1 || channels == 2) && bytes >= 81 * channels;
    }

    public static int imaBlockDataBytes(int rate) {
        switch (rate) {
            case 8000:
            case 16000:
                return 252;
            case 32000:
                return 508;
            default:
                return 0;
        }
    }

    public static int imaBlockPayloadBytes(int remaining, int blockDataBytes, int channels) {
        return remaining > 2 * blockDataBytes ? channels * blockDataBytes : remaining;
    }

    public static boolean supports8003(int rate, int bits, int channels, byte[] encoded) {
        int blockDataBytes = imaBlockDataBytes(rate);
        if (bits != 4 || blockDataBytes == 0 || (channels != 1 && channels != 2)
                || encoded.length == 0) {
            return false;
        }
        int headerBytes = 4 * channels;
        for (int offset = 0; offset < encoded.length;) {
            if (encoded.length - offset < headerBytes) return false;
            for (int channel = 0; channel < channels; channel++) {
                if ((encoded[offset + 4 * channel + 2] & 0xFF) > 88) return false;
            }
            offset += headerBytes;
            int dataBytes = imaBlockPayloadBytes(encoded.length - offset, blockDataBytes, channels);
            if (channels == 2 && (dataBytes & 7) != 0) return false;
            offset += dataBytes;
        }
        return true;
    }
}
