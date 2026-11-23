package audio;

import mld.semantic.SampledAudioFormat;

/** MFiAudio/AWC2 4-bit path. */
public final class Mfi8002Decoder {
    private Mfi8002Decoder() {}

    public static boolean supports(int sampleRate, int codedBits, int channels) {
        return SampledAudioFormat.supports8002(sampleRate, codedBits, channels, Integer.MAX_VALUE);
    }

    static boolean supportsPayloadLength(int encodedBytes, int channels) {
        return (channels == 1 || channels == 2) && encodedBytes >= 81 * channels;
    }

    static long decodedFrameCount(
            int encodedBytes, int sampleRate, int codedBits, int channels) {
        if (!supports(sampleRate, codedBits, channels)
                || !supportsPayloadLength(encodedBytes, channels)) {
            throw new IllegalArgumentException("unsupported MFiAudio 0x8002 profile");
        }
        return MfiPcmCache.frameCount((long)encodedBytes * 2L, sampleRate);
    }

    public static DecodedSampledResource decode(
            byte[] encoded, int sampleRate, int codedBits, int channels) {
        if (encoded == null) throw new IllegalArgumentException("encoded == null");
        if (!supports(sampleRate, codedBits, channels)) {
            throw new IllegalArgumentException("unsupported MFiAudio 0x8002 profile");
        }
        if (!supportsPayloadLength(encoded.length, channels)) {
            throw new IllegalArgumentException("MFiAudio 0x8002 payload is below the native AWC2 minimum");
        }

        short[] source = channels == 1 ? decodeAwc2Mono(encoded) : decodeAwc2Stereo(encoded);
        return MfiPcmCache.convert(source, sampleRate, channels);
    }

    static short[] decodeAwc2Mono(byte[] encoded) {
        short[] output = new short[Math.multiplyExact(encoded.length, 2)];
        MfiAdpcmState state = new MfiAdpcmState();
        int out = 0;
        for (byte value : encoded) {
            int packed = value & 0xFF;
            output[out++] = state.decode(packed & 0x0F);
            output[out++] = state.decode((packed >>> 4) & 0x0F);
        }
        return output;
    }

    static short[] decodeAwc2Stereo(byte[] encoded) {
        short[] output = new short[Math.multiplyExact(encoded.length, 4)];
        MfiAdpcmState left = new MfiAdpcmState();
        MfiAdpcmState right = new MfiAdpcmState();
        int frame = 0;
        for (byte value : encoded) {
            int packed = value & 0xFF;
            output[frame * 2] = left.decode(packed & 0x0F);
            output[frame * 2 + 1] = right.decode((packed >>> 4) & 0x0F);
            frame++;
        }
        // Native AWC2 repacks byte pairs, but caps interleaving at one frame per input byte.
        // The second half of MFiAudio's caller-sized stereo timeline stays zero-initialized.
        return output;
    }

}
