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

    static byte[] encode(short[][] pcm, int rate) {
        int channels = pcm.length;
        int dataBytes = SampledAudioFormat.imaBlockDataBytes(rate);
        int blockBytes = (dataBytes + 4) * channels;
        int blockFrames = dataBytes * 2 + 1;
        int frames = pcm[0].length;
        byte[] encoded = new byte[Math.multiplyExact(blockBytes, (frames - 1) / blockFrames + 1)];
        int groupBytes = channels == 1 ? 1 : 4;
        for (int start = 0, block = 0; start < frames; start += blockFrames, block += blockBytes) {
            for (int channel = 0; channel < channels; channel++) {
                ImaState state = new ImaState();
                state.predictor = pcm[channel][start];
                int next = Math.min(start + 1, frames - 1);
                int step = Math.abs(pcm[channel][next] - state.predictor);
                while (state.index < STEP.length - 1 && STEP[state.index] < step) state.index++;
                int header = block + channel * 4;
                encoded[header] = (byte) state.predictor;
                encoded[header + 1] = (byte)(state.predictor >> 8);
                encoded[header + 2] = (byte) state.index;
                for (int i = 0; i < dataBytes; i++) {
                    int sample = start + 1 + 2 * i;
                    int low = state.encode(sample < frames ? pcm[channel][sample] : 0);
                    int high = state.encode(sample + 1 < frames ? pcm[channel][sample + 1] : 0);
                    int offset = block + channels * 4 + (i / groupBytes * channels + channel) * groupBytes
                            + i % groupBytes;
                    encoded[offset] = (byte)(low | high << 4);
                }
            }
        }
        return encoded;
    }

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

        int encode(short sample) {
            int code = MfiAdpcmState.nearestCode(sample, predictor, STEP[index]);
            decode(code);
            return code;
        }
    }
}
