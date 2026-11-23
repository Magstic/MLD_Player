package audio;

import mld.semantic.SampledAudioFormat;

/** MFiAudio type 0x8000 high-nibble-first ADPCM. */
final class Mfi8000Decoder {
    private Mfi8000Decoder() {}

    static long decodedFrameCount(int bytes, int rate, int channels) {
        return MfiPcmCache.frameCount((long)bytes * (channels == 1 ? 2 : 1), rate);
    }

    static DecodedSampledResource decode(byte[] encoded, int rate, int bits, int channels) {
        if (!SampledAudioFormat.supports8000(rate, bits, channels, encoded.length)) {
            throw new IllegalArgumentException("unsupported MFiAudio 0x8000 profile");
        }
        short[] source = new short[Math.multiplyExact(encoded.length, 2)];
        MfiAdpcmState first = new MfiAdpcmState();
        MfiAdpcmState second = channels == 1 ? first : new MfiAdpcmState();
        int output = 0;
        for (byte value : encoded) {
            source[output++] = first.decode((value & 0xFF) >>> 4);
            source[output++] = second.decode(value & 0x0F);
        }
        return MfiPcmCache.convert(source, rate, channels);
    }
}
