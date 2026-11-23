package audio;

import mld.semantic.SampledAudioFormat;

/** MFiAudio type 0x8003 blocked IMA ADPCM. */
final class Mfi8003Decoder {
    private static final int[] INDEX_DELTA = {-1, -1, -1, -1, 2, 4, 6, 8};
    private static final int[] STEP = {
        7, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 21, 23, 25, 28, 31,
        34, 37, 41, 45, 50, 55, 60, 66, 73, 80, 88, 97, 107, 118, 130, 143,
        157, 173, 190, 209, 230, 253, 279, 307, 337, 371, 408, 449, 494, 544,
        598, 658, 724, 796, 876, 963, 1060, 1166, 1282, 1411, 1552, 1707,
        1878, 2066, 2272, 2499, 2749, 3024, 3327, 3660, 4026, 4428, 4871,
        5358, 5894, 6484, 7132, 7845, 8630, 9493, 10442, 11487, 12635,
        13899, 15289, 16818, 18500, 20350, 22385, 24623, 27086, 29794, 32767
    };

    private Mfi8003Decoder() {}

    static DecodedSampledResource decode(byte[] encoded, int rate, int bits, int channels) {
        if (!SampledAudioFormat.supports8003(rate, bits, channels, encoded)) {
            throw new IllegalArgumentException("unsupported MFiAudio 0x8003 profile");
        }
        short[] source = new short[Math.multiplyExact(encoded.length, 2 * channels)];
        ImaState[] states = new ImaState[channels];
        for (int channel = 0; channel < channels; channel++) states[channel] = new ImaState();
        int blockDataBytes = SampledAudioFormat.imaBlockDataBytes(rate);
        int output = 0;
        for (int offset = 0; offset < encoded.length;) {
            for (ImaState state : states) {
                state.predictor = (short)((encoded[offset] & 0xFF) | (encoded[offset + 1] << 8));
                state.index = encoded[offset + 2] & 0xFF;
                source[output++] = (short)state.predictor;
                offset += 4;
            }
            int dataBytes = SampledAudioFormat.imaBlockPayloadBytes(
                    encoded.length - offset, blockDataBytes, channels);
            int groupBytes = channels == 1 ? 1 : 4;
            int end = offset + dataBytes;
            for (; offset < end; offset += groupBytes * channels) {
                for (int sample = 0; sample < 2 * groupBytes; sample++) {
                    for (int channel = 0; channel < channels; channel++) {
                        int packed = encoded[offset + channel * groupBytes + sample / 2] & 0xFF;
                        source[output++] = states[channel].decode((packed >>> (4 * (sample & 1))) & 15);
                    }
                }
            }
        }
        return MfiPcmCache.convert(source, rate, channels);
    }

    private static final class ImaState {
        int predictor;
        int index;

        short decode(int code) {
            predictor = MfiAdpcmState.updatePredictor(predictor, STEP[index], code);
            index = Math.max(0, Math.min(88, index + INDEX_DELTA[code & 7]));
            return (short)predictor;
        }
    }
}
