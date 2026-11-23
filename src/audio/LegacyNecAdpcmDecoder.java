package audio;

/** Low-nibble-first mono Yamaha ADPCM used by the original NEC sampled slots. */
final class LegacyNecAdpcmDecoder {
    private LegacyNecAdpcmDecoder() {}

    static long decodedFrameCount(int bytes, int rate) {
        return MfiPcmCache.frameCount(2L * bytes, rate);
    }

    static DecodedSampledResource decode(byte[] encoded, int rate) {
        if (rate != 4000 && rate != 8000) {
            throw new IllegalArgumentException("unsupported legacy NEC sampling rate");
        }
        short[] source = new short[Math.multiplyExact(encoded.length, 2)];
        MfiAdpcmState state = new MfiAdpcmState();
        int output = 0;
        for (byte value : encoded) {
            source[output++] = state.decode(value & 0x0F);
            source[output++] = state.decode((value & 0xFF) >>> 4);
        }
        return MfiPcmCache.convert(source, rate, 1);
    }
}
