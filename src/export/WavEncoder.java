package export;

import java.io.IOException;
import java.io.OutputStream;

import audio.StereoPcm;

/** Deterministic RIFF/WAVE PCM16 stereo encoder for offline sampled-audio export. */
final class WavEncoder {
    private static final int CHANNELS = 2;
    private static final int BITS_PER_SAMPLE = 16;
    private static final int BLOCK_ALIGN = CHANNELS * (BITS_PER_SAMPLE / 8);

    void write(StereoPcm pcm, OutputStream out) throws IOException {
        long dataSizeLong = (long) pcm.getFrameCount() * BLOCK_ALIGN;
        if (dataSizeLong > 0xFFFFFFFFL - 36L) {
            throw new IOException("PCM data is too large for RIFF/WAVE.");
        }
        int sampleRate = pcm.getSampleRate();
        long byteRateLong = (long) sampleRate * BLOCK_ALIGN;
        if (byteRateLong > 0xFFFFFFFFL) {
            throw new IOException("WAV byte rate exceeds RIFF field range.");
        }

        writeAscii(out, "RIFF");
        writeLe32(out, 36L + dataSizeLong);
        writeAscii(out, "WAVE");
        writeAscii(out, "fmt ");
        writeLe32(out, 16L);
        writeLe16(out, 1);
        writeLe16(out, CHANNELS);
        writeLe32(out, sampleRate);
        writeLe32(out, byteRateLong);
        writeLe16(out, BLOCK_ALIGN);
        writeLe16(out, BITS_PER_SAMPLE);
        writeAscii(out, "data");
        writeLe32(out, dataSizeLong);
        byte[] buffer = new byte[8192];
        int samples = pcm.getFrameCount() * CHANNELS;
        for (int offset = 0; offset < samples;) {
            int count = Math.min(samples - offset, buffer.length / 2);
            for (int i = 0; i < count; i++) {
                short sample = pcm.sampleAt(offset + i);
                buffer[2 * i] = (byte) sample;
                buffer[2 * i + 1] = (byte) (sample >>> 8);
            }
            out.write(buffer, 0, count * 2);
            offset += count;
        }
    }

    private static void writeAscii(OutputStream out, String text) throws IOException {
        for (int i = 0; i < text.length(); i++) {
            out.write(text.charAt(i) & 0x7F);
        }
    }

    private static void writeLe16(OutputStream out, int value) throws IOException {
        out.write(value & 0xFF);
        out.write((value >>> 8) & 0xFF);
    }

    private static void writeLe32(OutputStream out, long value) throws IOException {
        out.write((int) (value & 0xFF));
        out.write((int) ((value >>> 8) & 0xFF));
        out.write((int) ((value >>> 16) & 0xFF));
        out.write((int) ((value >>> 24) & 0xFF));
    }
}
