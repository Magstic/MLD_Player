package playback;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.function.BooleanSupplier;

import javax.sound.midi.InvalidMidiDataException;
import javax.sound.midi.MidiSystem;

/** Estimate a fixed gain from short excerpts rendered with the selected SoundFont. */
final class FluidSynthLevel {
    private static final int RATE = 44100;
    private static final int WINDOW_SAMPLES = 2 * RATE * 400 / 1000;
    private static final double DEFAULT_GAIN = 0.2;
    // The preview can miss peaks. Leave 4 dB of headroom and cap quiet excerpts.
    private static final double MAX_GAIN = 1.4;
    private static final double PEAK_LIMIT = 0.63;
    private static final double RMS_LIMIT = 0.1;

    private FluidSynthLevel() {
    }

    static double measure(MidiOutput output, PlaybackContent content, BooleanSupplier stopRequested)
            throws InterruptedException {
        if (stopRequested.getAsBoolean()) return DEFAULT_GAIN;
        Path score = null;
        try {
            score = Files.createTempFile("mld-level-", ".mid");
            MidiSystem.write(MidiPlaybackParticipant.levelPreview(content), 0, score.toFile());
            if (stopRequested.getAsBoolean()) return DEFAULT_GAIN;
            return render(output, score, stopRequested);
        } catch (IOException | InvalidMidiDataException | ExecutionException e) {
            // A missing fast-render driver must not disable interactive playback.
            return DEFAULT_GAIN;
        } finally {
            if (score != null) {
                try {
                    Files.deleteIfExists(score);
                } catch (IOException e) {
                    score.toFile().deleteOnExit();
                }
            }
        }
    }

    private static double render(MidiOutput output, Path score, BooleanSupplier stopRequested)
            throws IOException, InterruptedException, ExecutionException {
        Process process = new ProcessBuilder(output.command, "-n", "-i", "-q",
                "-r", Integer.toString(RATE), "-g", "1", "-z", "1024",
                "-o", "synth.lock-memory=0", "-o", "synth.dynamic-sample-loading=1",
                "-F", "-", "-T", "raw", "-O", "float", "-E", "big",
                output.soundFont.toAbsolutePath().toString(), score.toString())
                .redirectError(ProcessBuilder.Redirect.INHERIT).start();
        try {
            FutureTask<Double> result = new FutureTask<Double>(() -> {
                try (InputStream stream = process.getInputStream()) {
                    return analyze(stream);
                }
            });
            Thread reader = new Thread(result, "FluidSynth level analysis");
            reader.setDaemon(true);
            reader.start();
            long deadline = System.nanoTime() + TimeUnit.MILLISECONDS.toNanos(1200L);
            while (!process.waitFor(50L, TimeUnit.MILLISECONDS)) {
                if (stopRequested.getAsBoolean() || System.nanoTime() >= deadline) return DEFAULT_GAIN;
            }
            return process.exitValue() == 0 ? result.get() : DEFAULT_GAIN;
        } finally {
            if (process.isAlive()) process.destroyForcibly();
        }
    }

    // Read unclipped stereo floats. A shared peak protects both channels and
    // the loudest 400 ms window bounds sustained sounds without riding fades.
    static double analyze(InputStream stream) throws IOException {
        ByteBuffer buffer = ByteBuffer.allocate(32768);
        double peak = 0.0;
        double energy = 0.0;
        double loudest = 0.0;
        int samples = 0;
        int read;
        while ((read = stream.read(buffer.array(), buffer.position(), buffer.remaining())) >= 0) {
            buffer.position(buffer.position() + read);
            buffer.flip();
            while (buffer.remaining() >= Float.BYTES) {
                double value = buffer.getFloat();
                if (!Double.isFinite(value)) return DEFAULT_GAIN;
                peak = Math.max(peak, Math.abs(value));
                energy += value * value;
                if (++samples == WINDOW_SAMPLES) {
                    loudest = Math.max(loudest, energy);
                    energy = 0.0;
                    samples = 0;
                }
            }
            buffer.compact();
        }
        if (buffer.position() != 0 || samples % 2 != 0 || peak < 0.0001) return DEFAULT_GAIN;
        double rms = Math.sqrt(Math.max(loudest, energy) / WINDOW_SAMPLES);
        return Math.min(MAX_GAIN, Math.min(PEAK_LIMIT / peak, RMS_LIMIT / rms));
    }
}
