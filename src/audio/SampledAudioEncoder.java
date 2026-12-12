package audio;

import java.util.Arrays;

import mld.semantic.AudioProgram.AudioType;

/** Encodes PCM at the target rate with the verified MFi codeword packing. */
public final class SampledAudioEncoder {
    public byte[] encode(StereoPcm pcm, AudioType type, int bits, int channels) {
        return encode(samplesByChannel(pcm, channels), type, bits, pcm.getSampleRate());
    }

    public byte[][] encodeSlots(StereoPcm pcm, AudioType type, int bits, int channels) {
        short[][] source = samplesByChannel(pcm, channels);
        byte[][] slots = new byte[channels][];
        for (int channel = 0; channel < channels; channel++) {
            slots[channel] = encode(new short[][] {source[channel]}, type, bits, pcm.getSampleRate());
        }
        return slots;
    }

    private static short[][] samplesByChannel(StereoPcm pcm, int channels) {
        int frames = pcm.getFrameCount();
        if (frames == 0) throw new IllegalArgumentException("No PCM frames to encode.");
        short[][] source = new short[channels][frames];
        for (int i = 0; i < frames; i++) {
            short left = pcm.sampleAt(2 * i);
            short right = pcm.sampleAt(2 * i + 1);
            if (channels == 1) {
                source[0][i] = (short)((left + right) / 2);
            } else {
                source[0][i] = left;
                source[1][i] = right;
            }
        }
        return source;
    }

    private static byte[] encode(short[][] source, AudioType type, int bits, int sampleRate) {
        switch (type) {
            case MFI_8000:
            case MFI_8002:
            case NEC_LEGACY_ADPCM:
                return encodeAdpcm(source, type);
            case MFI_8001:
                byte[] left = MfiG726Decoder.encode(source[0], bits);
                if (source.length == 1) return left;
                byte[] right = MfiG726Decoder.encode(source[1], bits);
                byte[] stereoCodes = Arrays.copyOf(left, left.length + right.length);
                System.arraycopy(right, 0, stereoCodes, left.length, right.length);
                return stereoCodes;
            case MFI_8003:
                return Mfi8003Decoder.encode(source, sampleRate);
            default:
                throw new IllegalArgumentException("Unsupported MFi sampled encoding.");
        }
    }

    private static byte[] encodeAdpcm(short[][] samples, AudioType type) {
        boolean highFirst = type == AudioType.MFI_8000;
        int frames = samples[0].length;
        int channels = samples.length;
        int bytes = channels == 1 ? (frames - 1) / 2 + 1 : frames;
        if (type == AudioType.MFI_8002) bytes = Math.max(bytes, 81 * channels);
        byte[] encoded = new byte[bytes];
        MfiAdpcmState left = new MfiAdpcmState();
        MfiAdpcmState right = channels == 2 ? new MfiAdpcmState() : left;
        int in = 0;
        for (int i = 0; i < bytes; i++) {
            int first = left.encode(in < frames ? samples[0][in] : 0);
            if (channels == 1) in++;
            int second = right.encode(in < frames ? samples[channels - 1][in] : 0);
            in++;
            encoded[i] = (byte)(highFirst ? (first << 4 | second) : (second << 4 | first));
        }
        return encoded;
    }
}
