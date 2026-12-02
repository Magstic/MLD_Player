package export;

import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import javax.sound.sampled.AudioFileFormat;
import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.UnsupportedAudioFileException;

import audio.StereoPcm;

/** Reads a mono or stereo WAVE file through Java Sound for offline conversion. */
final class WavDecoder {
    StereoPcm read(Path path) throws IOException {
        File file = path.toFile();
        try {
            AudioFileFormat wave = AudioSystem.getAudioFileFormat(file);
            if (!AudioFileFormat.Type.WAVE.equals(wave.getType())) {
                throw new IOException("Expected a WAV file.");
            }
            // The WAV float reader in Java 8 reports the data chunk length in bytes on its stream.
            // The file format's frame count is reliable when present. Otherwise check the RIFF extent.
            int frameLength = wave.getFrameLength();
            if (frameLength == AudioSystem.NOT_SPECIFIED) checkRiffLength(path);
            try (AudioInputStream source = AudioSystem.getAudioInputStream(file)) {
                AudioFormat format = source.getFormat();
                int rate = Math.round(format.getSampleRate());
                int channels = format.getChannels();
                if (rate <= 0 || channels < 1 || channels > 2) {
                    throw new IOException("WAV input must have a valid sample rate and one or two channels.");
                }
                AudioFormat pcm16 = new AudioFormat(rate, 16, channels, true, false);
                if (pcm16.matches(format)) return readPcm16(source, rate, channels, frameLength);
                if (!AudioSystem.isConversionSupported(pcm16, format)) {
                    throw new IOException("Unsupported WAV audio encoding: " + format.getEncoding());
                }
                try (AudioInputStream pcm = AudioSystem.getAudioInputStream(pcm16, source)) {
                    return readPcm16(pcm, rate, channels, frameLength);
                }
            }
        } catch (UnsupportedAudioFileException e) {
            throw new IOException("Unsupported or invalid WAV file.", e);
        }
    }

    private static void checkRiffLength(Path path) throws IOException {
        try (DataInputStream input = new DataInputStream(Files.newInputStream(path))) {
            if (input.readInt() == 0x52494646) {
                long length = 8L + Integer.toUnsignedLong(Integer.reverseBytes(input.readInt()));
                if (Files.size(path) < length) throw new IOException("Truncated WAV audio data.");
            }
        }
    }

    private static StereoPcm readPcm16(AudioInputStream input, int rate, int channels, long frameLength)
            throws IOException {
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        byte[] buffer = new byte[8192];
        int count;
        while ((count = input.read(buffer)) != -1) {
            bytes.write(buffer, 0, count);
        }
        int frameSize = 2 * channels;
        byte[] pcm = bytes.toByteArray();
        int frames = pcm.length / frameSize;
        if (pcm.length % frameSize != 0 || (frameLength >= 0 && frames != frameLength)) {
            throw new IOException("Truncated WAV audio data.");
        }
        if (frames == 0) throw new IOException("WAV contains no audio frames.");
        short[] samples = new short[frames * 2];
        for (int frame = 0, offset = 0; frame < frames; frame++, offset += frameSize) {
            short left = (short)((pcm[offset] & 255) | pcm[offset + 1] << 8);
            samples[frame * 2] = left;
            samples[frame * 2 + 1] = channels == 1 ? left
                    : (short)((pcm[offset + 2] & 255) | pcm[offset + 3] << 8);
        }
        return new StereoPcm(rate, samples);
    }
}
