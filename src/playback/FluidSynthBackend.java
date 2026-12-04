package playback;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.function.BooleanSupplier;

import javax.sound.midi.MidiMessage;
import javax.sound.midi.MidiUnavailableException;
import javax.sound.midi.Receiver;
import javax.sound.midi.ShortMessage;

/** FluidSynth command discovery and process-backed MIDI receiver integration. */
final class FluidSynthBackend {
    private FluidSynthBackend() {
    }

    static MidiOutput discoverOutput() {
        String command = discoverCommand();
        if (command == null) {
            return null;
        }
        Path soundFont = configuredSoundFont();
        String displayName = soundFont == null
                ? "FluidSynth..."
                : "FluidSynth - " + soundFont.getFileName();
        return new MidiOutput(displayName, MidiOutput.Backend.FLUIDSYNTH, null, command, soundFont);
    }

    static Receiver openReceiver(MidiOutput output, BooleanSupplier stopRequested)
            throws MidiUnavailableException, InterruptedException {
        if (output.soundFont == null || !Files.isRegularFile(output.soundFont)) {
            throw new MidiUnavailableException("Choose an SF2 or SF3 SoundFont for FluidSynth.");
        }
        FluidSynthReceiver receiver = null;
        boolean opened = false;
        try {
            receiver = new FluidSynthReceiver(output.command, output.soundFont);
            opened = receiver.awaitReady(stopRequested);
            return opened ? receiver : null;
        } catch (IOException e) {
            MidiUnavailableException unavailable = new MidiUnavailableException(
                    "FluidSynth could not start: " + e.getMessage());
            unavailable.initCause(e);
            throw unavailable;
        } finally {
            if (!opened && receiver != null) receiver.close();
        }
    }

    static boolean isSoundFont(Path path) {
        String name = path.getFileName().toString().toLowerCase(Locale.ROOT);
        return name.endsWith(".sf2") || name.endsWith(".sf3");
    }

    static String commandFor(MidiMessage message) {
        if (!(message instanceof ShortMessage)) {
            return null;
        }
        ShortMessage source = (ShortMessage) message;
        int channel = source.getChannel();
        switch (source.getCommand()) {
            case ShortMessage.NOTE_ON:
                if (source.getData2() == 0) {
                    return "noteoff " + channel + " " + source.getData1();
                }
                return "noteon " + channel + " " + source.getData1() + " " + source.getData2();
            case ShortMessage.NOTE_OFF:
                return "noteoff " + channel + " " + source.getData1();
            case ShortMessage.CONTROL_CHANGE:
                return "cc " + channel + " " + source.getData1() + " " + source.getData2();
            case ShortMessage.PROGRAM_CHANGE:
                return "prog " + channel + " " + source.getData1();
            case ShortMessage.PITCH_BEND:
                int bend = (source.getData2() << 7) | source.getData1();
                return "pitch_bend " + channel + " " + bend;
            default:
                return null;
        }
    }

    static String gainCommand(int masterVolume) {
        double gain = MasterVolume.clamp(masterVolume) * 0.2 / 127.0;
        return String.format(Locale.ROOT, "gain %.4f", Double.valueOf(gain));
    }

    private static String discoverCommand() {
        String configured = System.getProperty("mld.fluidsynth.command");
        if (configured == null || configured.trim().isEmpty()) {
            configured = System.getenv("FLUIDSYNTH");
        }
        List<String> candidates = new ArrayList<String>();
        if (configured != null && !configured.trim().isEmpty()) {
            candidates.add(configured.trim());
        }
        if (System.getProperty("os.name", "").toLowerCase(Locale.ROOT).contains("win")) {
            candidates.add("fluidsynth.exe");
        }
        candidates.add("fluidsynth");

        for (String candidate : candidates) {
            if (probeCommand(candidate)) {
                return candidate;
            }
            if (Thread.currentThread().isInterrupted()) {
                return null;
            }
        }
        return null;
    }

    private static boolean probeCommand(String candidate) {
        Process probe = null;
        try {
            probe = new ProcessBuilder(candidate, "--version").redirectErrorStream(true).start();
            return probe.waitFor(2L, TimeUnit.SECONDS) && probe.exitValue() == 0;
        } catch (IOException ignored) {
            return false;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return false;
        } finally {
            closeProbe(probe);
        }
    }

    private static void closeProbe(Process probe) {
        if (probe == null) {
            return;
        }
        if (probe.isAlive()) {
            probe.destroyForcibly();
            try {
                probe.waitFor(1L, TimeUnit.SECONDS);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        try {
            probe.getInputStream().close();
            probe.getErrorStream().close();
            probe.getOutputStream().close();
        } catch (IOException ignored) {
            // The short-lived probe is already stopped.
        }
    }

    private static Path configuredSoundFont() {
        String[] configured = {
            System.getProperty("mld.fluidsynth.soundfont"),
            System.getenv("FLUIDSYNTH_SOUNDFONT"),
            System.getenv("SOUNDFONT")
        };
        for (String value : configured) {
            if (value == null || value.trim().isEmpty()) {
                continue;
            }
            try {
                Path candidate = Paths.get(value.trim()).toAbsolutePath().normalize();
                if (Files.isRegularFile(candidate) && isSoundFont(candidate)) {
                    return candidate;
                }
            } catch (RuntimeException ignored) {
                // Optional configuration may be malformed; the GUI can request a file later.
            }
        }
        return null;
    }

    static final class FluidSynthReceiver
            implements Receiver, MasterVolumeTarget, PlaybackReceiverHealth {
        private static final String READY_REPLY = "mld-player-ready";
        private final Process process;
        private final BufferedWriter writer;
        private final Path readlineConfig;
        private final CountDownLatch startupReply = new CountDownLatch(1);
        private volatile IOException failure;
        private volatile String diagnostic;
        private volatile boolean ready;
        private volatile boolean closed;

        private FluidSynthReceiver(String command, Path soundFont) throws IOException {
            ProcessBuilder builder = new ProcessBuilder(
                    command,
                    "-n",
                    "-q",
                    // Desktop playback needs scheduling margin; Linux's 64-frame
                    // default can force PipeWire to a ~1 ms quantum and underrun.
                    "-z", "512",
                    "-c", "8",
                    soundFont.toAbsolutePath().normalize().toString());
            builder.redirectErrorStream(true);
            // Readline saves each stdin command and scans the growing history when reading the next one.
            readlineConfig = Files.createTempFile("mld-fluidsynth-", ".inputrc");
            try {
                Files.write(readlineConfig, "set history-size 0\n".getBytes(StandardCharsets.US_ASCII));
                builder.environment().put("INPUTRC", readlineConfig.toAbsolutePath().toString());
                process = builder.start();
            } catch (IOException | RuntimeException e) {
                removeReadlineConfig();
                throw e;
            }
            writer = new BufferedWriter(new OutputStreamWriter(process.getOutputStream(), StandardCharsets.UTF_8));
            startDiagnosticDrainer();
        }

        private boolean awaitReady(BooleanSupplier stopRequested)
                throws IOException, InterruptedException, MidiUnavailableException {
            if (stopRequested.getAsBoolean()) return false;
            // Stdin can accept commands long before FluidSynth has loaded the font and opened audio.
            writeLine("echo " + READY_REPLY);
            writer.flush();
            while (!stopRequested.getAsBoolean()) {
                boolean replied = startupReply.await(50L, TimeUnit.MILLISECONDS);
                if (stopRequested.getAsBoolean()) return false;
                checkHealth();
                if (replied) return ready;
            }
            return false;
        }

        private void startDiagnosticDrainer() {
            Thread outputDrainer = new Thread(new Runnable() {
                @Override
                public void run() {
                    try (BufferedReader reader = new BufferedReader(
                            new InputStreamReader(process.getInputStream(), StandardCharsets.UTF_8))) {
                        String line;
                        while ((line = reader.readLine()) != null) {
                            String text = line.trim();
                            if (!ready && (READY_REPLY.equals(text) || ("> " + READY_REPLY).equals(text))) {
                                ready = true;
                                startupReply.countDown();
                            } else if (!text.isEmpty()) {
                                diagnostic = text;
                            }
                        }
                    } catch (IOException e) {
                        if (!ready && !closed) failure = e;
                    } finally {
                        if (!ready && !closed && failure == null) {
                            failure = new IOException("the command output closed before FluidSynth was ready"
                                    + (diagnostic == null ? "" : ": " + diagnostic));
                        }
                        startupReply.countDown();
                    }
                }
            }, "FluidSynth diagnostics");
            outputDrainer.setDaemon(true);
            outputDrainer.start();
        }

        @Override
        public synchronized void send(MidiMessage message, long timeStamp) {
            if (closed || failure != null) {
                return;
            }
            String command = commandFor(message);
            if (command != null) {
                writeCommand(command);
            }
        }

        synchronized void sendBatch(List<? extends MidiMessage> messages) {
            if (closed || failure != null) return;
            try {
                for (MidiMessage message : messages) {
                    String command = commandFor(message);
                    if (command != null) writeLine(command);
                }
                writer.flush();
            } catch (IOException e) {
                fail(e);
            }
        }

        @Override
        public synchronized void setMasterVolume(int masterVolume) {
            if (!closed && failure == null) {
                writeCommand(gainCommand(masterVolume));
            }
        }

        @Override
        public void checkHealth() throws MidiUnavailableException {
            IOException problem = failure;
            if (problem == null && !closed && !process.isAlive()) {
                String detail = diagnostic == null ? "" : ": " + diagnostic;
                problem = new IOException("process exited with code " + process.exitValue() + detail);
                failure = problem;
            }
            if (problem != null) {
                MidiUnavailableException unavailable = new MidiUnavailableException(
                        "FluidSynth backend failed: " + problem.getMessage());
                unavailable.initCause(problem);
                throw unavailable;
            }
        }

        private void writeCommand(String command) {
            try {
                writeLine(command);
                writer.flush();
            } catch (IOException e) {
                fail(e);
            }
        }

        private void writeLine(String command) throws IOException {
            writer.write(command);
            writer.newLine();
        }

        private void fail(IOException problem) {
            failure = problem;
            process.destroy();
        }

        @Override
        public synchronized void close() {
            if (closed) {
                return;
            }
            closed = true;
            if (!ready) process.destroyForcibly();
            try {
                if (ready) {
                    writeLine("reset");
                    writeLine("quit");
                    writer.flush();
                }
            } catch (IOException ignored) {
                // The process may already have exited after an audio-driver failure.
            } finally {
                try {
                    writer.close();
                } catch (IOException ignored) {
                    // The process owns the other end of the pipe.
                }
            }
            stopProcess();
            removeReadlineConfig();
        }

        private void removeReadlineConfig() {
            try {
                Files.deleteIfExists(readlineConfig);
            } catch (IOException ignored) {
                readlineConfig.toFile().deleteOnExit();
            }
        }

        private void stopProcess() {
            try {
                if (!process.waitFor(2L, TimeUnit.SECONDS)) {
                    process.destroy();
                    if (!process.waitFor(1L, TimeUnit.SECONDS)) {
                        process.destroyForcibly();
                    }
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                process.destroyForcibly();
            }
        }
    }
}
