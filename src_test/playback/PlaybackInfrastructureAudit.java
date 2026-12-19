package playback;

import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

import javax.sound.midi.MidiEvent;
import javax.sound.midi.MidiMessage;
import javax.sound.midi.MidiSystem;
import javax.sound.midi.Receiver;
import javax.sound.midi.Sequence;
import javax.sound.midi.ShortMessage;
import javax.sound.midi.Track;

import midi.StandardMidiFile;

/** Regression audit for pure MIDI playback infrastructure behavior. */
public final class PlaybackInfrastructureAudit {
    private PlaybackInfrastructureAudit() {
    }

    public static void main(String[] args) throws Exception {
        if (args.length >= 2 && "--fake-fluid-synth".equals(args[0])) {
            runFakeFluidSynth(args);
            return;
        }
        if (MidiOutputCatalog.matchesDeviceName("Studio", "Studio Port")
                || !MidiOutputCatalog.matchesDeviceName("studio port", "Studio Port")) {
            throw new AssertionError("MIDI output requires a complete device name, ignoring case");
        }
        auditMasterVolumeScaling();
        auditPcmMasterVolumeScaling();
        auditFluidSynthProtocol();
        auditFluidSynthLevel();
        auditPreviewDuration();
        auditFluidSynthProcessBuffers();
        System.out.println("PlaybackInfrastructureAudit: PASS");
    }

    private static void auditMasterVolumeScaling() throws Exception {
        RecordingReceiver raw = new RecordingReceiver();
        MasterVolume master = new MasterVolume(64);
        MasterVolumeReceiver receiver = new MasterVolumeReceiver(raw);
        receiver.setMasterVolume(master.getValue());
        raw.clear();

        receiver.send(shortMessage(ShortMessage.CONTROL_CHANGE, 2, 7, 100), 77L);
        ShortMessage scaled = raw.lastShortMessage();
        eq("scaled command", ShortMessage.CONTROL_CHANGE, scaled.getCommand());
        eq("scaled channel", 2, scaled.getChannel());
        eq("scaled controller", 7, scaled.getData1());
        eq("scaled value", MasterVolume.scaleChannelVolume(100, 64), scaled.getData2());
        eqLong("scaled timestamp", 77L, raw.lastTimestamp);

        raw.clear();
        master.setValue(127);
        receiver.setMasterVolume(master.getValue());
        eq("master refresh channel count", 16, raw.messages.size());
        ShortMessage channelTwo = raw.shortMessageAt(2);
        eq("master refresh channel", 2, channelTwo.getChannel());
        eq("master refresh value", 100, channelTwo.getData2());

        receiver.close();
    }


    private static void auditPcmMasterVolumeScaling() {
        eq("PCM full positive", 12000, PcmPlaybackParticipant.scalePcmSample(12000, 127));
        eq("PCM full negative", -12000, PcmPlaybackParticipant.scalePcmSample(-12000, 127));
        eq("PCM mute positive", 0, PcmPlaybackParticipant.scalePcmSample(12000, 0));
        eq("PCM mute negative", 0, PcmPlaybackParticipant.scalePcmSample(-12000, 0));
        eq("PCM half positive", 6047, PcmPlaybackParticipant.scalePcmSample(12000, 64));
        eq("PCM half negative", -6047, PcmPlaybackParticipant.scalePcmSample(-12000, 64));
        eq("PCM minimum full", Short.MIN_VALUE,
                PcmPlaybackParticipant.scalePcmSample(Short.MIN_VALUE, 127));
        eq("PCM maximum full", Short.MAX_VALUE,
                PcmPlaybackParticipant.scalePcmSample(Short.MAX_VALUE, 127));

        byte[] stereo = pcm16le(12000, -12000, Short.MAX_VALUE, Short.MIN_VALUE);
        PcmPlaybackParticipant.applyMasterVolume(stereo, 0);
        for (int offset = 0; offset < stereo.length; offset += 2) {
            eq("PCM mute byte pair " + offset, 0, pcm16leAt(stereo, offset));
        }
    }

    private static byte[] pcm16le(int... samples) {
        byte[] bytes = new byte[samples.length * 2];
        for (int i = 0; i < samples.length; i++) {
            int sample = Math.max(Short.MIN_VALUE, Math.min(Short.MAX_VALUE, samples[i]));
            bytes[i * 2] = (byte) (sample & 0xFF);
            bytes[i * 2 + 1] = (byte) ((sample >>> 8) & 0xFF);
        }
        return bytes;
    }

    private static int pcm16leAt(byte[] bytes, int offset) {
        return (short) ((bytes[offset] & 0xFF) | (bytes[offset + 1] << 8));
    }

    private static void auditFluidSynthProtocol() throws Exception {
        eqText("note on", "noteon 3 60 90",
                FluidSynthBackend.commandFor(shortMessage(ShortMessage.NOTE_ON, 3, 60, 90)));
        eqText("zero velocity note on", "noteoff 3 60",
                FluidSynthBackend.commandFor(shortMessage(ShortMessage.NOTE_ON, 3, 60, 0)));
        eqText("note off", "noteoff 4 61",
                FluidSynthBackend.commandFor(shortMessage(ShortMessage.NOTE_OFF, 4, 61, 12)));
        eqText("control", "cc 5 10 64",
                FluidSynthBackend.commandFor(shortMessage(ShortMessage.CONTROL_CHANGE, 5, 10, 64)));
        eqText("program", "prog 6 12",
                FluidSynthBackend.commandFor(shortMessage(ShortMessage.PROGRAM_CHANGE, 6, 12, 0)));
        eqText("bend", "pitch_bend 7 8193",
                FluidSynthBackend.commandFor(shortMessage(ShortMessage.PITCH_BEND, 7, 1, 64)));
        eqText("mute keeps voices alive", "gain 0.000010", FluidSynthBackend.gainCommand(0, 1.5));
        eqText("gain full", "gain 1.500000", FluidSynthBackend.gainCommand(127, 1.5));
        eqText("gain half", "gain 0.640000", FluidSynthBackend.gainCommand(64, 1.27));
    }

    private static ShortMessage shortMessage(int command, int channel, int data1, int data2) throws Exception {
        ShortMessage message = new ShortMessage();
        message.setMessage(command, channel, data1, data2);
        return message;
    }

    private static void auditFluidSynthLevel() throws Exception {
        ByteBuffer samples = ByteBuffer.allocate(44100 * 2 * Float.BYTES);
        eqText("silence", "0.2", Double.toString(FluidSynthLevel.analyze(new ByteArrayInputStream(samples.array()))));
        samples.putFloat(0.0f).putFloat(0.5f);
        eqText("quiet bank, right peak", "1.26",
                Double.toString(FluidSynthLevel.analyze(new ByteArrayInputStream(samples.array()))));
        samples.putFloat(samples.capacity() - 4, 2.0f);
        eqText("late overload", "0.315",
                Double.toString(FluidSynthLevel.analyze(new ByteArrayInputStream(samples.array()))));
        samples.rewind();
        while (samples.hasRemaining()) samples.putFloat(0.25f);
        eqText("sustained chord", "0.4",
                Double.toString(FluidSynthLevel.analyze(new ByteArrayInputStream(samples.array()))));
    }

    private static PlaybackContent score(int notes) throws Exception {
        Sequence sequence = new Sequence(Sequence.PPQ, 96);
        Track track = sequence.createTrack();
        for (int i = 0; i < notes; i++) {
            long tick = i * 1920L;
            track.add(new MidiEvent(shortMessage(ShortMessage.NOTE_ON, 0, 60, 90), tick));
            track.add(new MidiEvent(shortMessage(ShortMessage.NOTE_OFF, 0, 60, 0), tick + 96));
        }
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        MidiSystem.write(sequence, 0, bytes);
        return new PlaybackContent(StandardMidiFile.read(new ByteArrayInputStream(bytes.toByteArray())));
    }

    private static void auditPreviewDuration() throws Exception {
        PlaybackContent content = score(24);
        Sequence preview = MidiPlaybackParticipant.levelPreview(content);
        eqLong("preview skips gaps", 7200000L, preview.getMicrosecondLength());
        eqLong("original timing untouched", 230500000L, content.standardMidi.durationMicros);
    }

    private static void auditFluidSynthProcessBuffers() throws Exception {
        Path directory = Files.createTempDirectory("mld-fluid-buffers-");
        boolean windows = System.getProperty("os.name", "").toLowerCase(Locale.ROOT).contains("win");
        Path launcher = directory.resolve(windows ? "synth.cmd" : "synth.sh");
        Path record = directory.resolve("arguments.txt");
        Path replyGate = directory.resolve("startup-reply");
        Path soundFont = directory.resolve("Sound Font.sf2");
        String java = Paths.get(System.getProperty("java.home"), "bin", windows ? "java.exe" : "java").toString();
        String classpath = System.getProperty("java.class.path");
        String script = windows
                ? "@echo off\r\n\"" + java + "\" -cp \"" + classpath + "\" playback.PlaybackInfrastructureAudit --fake-fluid-synth \"" + record + "\" %*\r\n"
                : "#!/bin/sh\nexec " + shellQuote(java) + " -cp " + shellQuote(classpath)
                        + " playback.PlaybackInfrastructureAudit --fake-fluid-synth " + shellQuote(record.toString()) + " \"$@\"\n";
        FutureTask<Void> playback = null;
        try {
            Files.write(launcher, script.getBytes(StandardCharsets.UTF_8));
            if (!windows && !launcher.toFile().setExecutable(true)) {
                throw new AssertionError("Cannot execute fake FluidSynth launcher");
            }
            Files.write(soundFont, new byte[0]);
            MidiOutput output = new MidiOutput(
                    "test", MidiOutput.Backend.FLUIDSYNTH, launcher.toString(), soundFont);
            playback = new FutureTask<Void>(() -> {
                PlaybackContent content = score(1);
                MasterVolume master = new MasterVolume(64);
                try (MidiOutputConnection connection = MidiOutputConnection.open(output, content, () -> false)) {
                    connection.syncVolume(master);
                    connection.syncVolume(master);
                    connection.sendBatch(Arrays.asList(
                            shortMessage(ShortMessage.CONTROL_CHANGE, 0, 7, 100),
                            shortMessage(ShortMessage.NOTE_ON, 0, 60, 90),
                            shortMessage(ShortMessage.NOTE_ON, 1, 64, 87),
                            shortMessage(ShortMessage.NOTE_OFF, 0, 60, 0)));
                    master.setValue(0);
                    connection.syncVolume(master);
                    master.setValue(127);
                    connection.syncVolume(master);
                }
                return null;
            });
            Thread player = new Thread(playback, "FluidSynth startup audit");
            player.setDaemon(true);
            player.start();
            long deadline = System.nanoTime() + TimeUnit.SECONDS.toNanos(5);
            while (!Files.exists(replyGate) && !playback.isDone() && System.nanoTime() - deadline < 0) {
                Thread.sleep(10L);
            }
            if (!Files.exists(replyGate)) throw new AssertionError("FluidSynth startup was not queried");
            try {
                playback.get(100L, TimeUnit.MILLISECONDS);
                throw new AssertionError("The receiver opened before FluidSynth could answer");
            } catch (TimeoutException expected) {
                // The simulated loader deliberately withholds its response.
            }
            Files.delete(replyGate);
            playback.get(5L, TimeUnit.SECONDS);
            List<String> lines = Files.readAllLines(record, StandardCharsets.UTF_8);
            String inputrc = lines.get(0);
            if ("null".equals(inputrc) || inputrc.equals(System.getenv("INPUTRC"))
                    || !"set history-size 0".equals(lines.get(1))) {
                throw new AssertionError("FluidSynth child must disable Readline history in its own inputrc");
            }
            if (Files.exists(Paths.get(inputrc))) {
                throw new AssertionError("FluidSynth inputrc was not removed after close");
            }
            int periodSize = optionValue(lines, "-z", 64);
            int periods = optionValue(lines, "-c", 16);
            long periodMicros = periodSize * 1000000L / 44100L;
            long bufferMicros = periodMicros * periods;
            if (periodMicros < 10000L || bufferMicros < 40000L || bufferMicros > 200000L) {
                throw new AssertionError("FluidSynth output lacks scheduling margin: period="
                        + periodMicros + "us, buffer=" + bufferMicros + "us");
            }
            int firstCommand = lines.indexOf(FluidSynthBackend.gainCommand(64, 1.26));
            List<String> commands = Arrays.asList(FluidSynthBackend.gainCommand(64, 1.26), "cc 0 7 100",
                    "noteon 0 60 90", "noteon 1 64 87", "noteoff 0 60", "gain 0.000010",
                    "gain 1.260000", "reset", "quit");
            if (!lines.contains(soundFont.toString()) || firstCommand < 0
                    || !commands.equals(lines.subList(firstCommand, lines.size()))) {
                throw new AssertionError("FluidSynth launch/send/close lifecycle lost or reordered commands");
            }
        } finally {
            if (playback != null) playback.cancel(true);
            Files.deleteIfExists(replyGate);
            Files.deleteIfExists(record);
            Files.deleteIfExists(launcher);
            Files.deleteIfExists(soundFont);
            Files.deleteIfExists(directory);
        }
    }

    private static int optionValue(List<String> arguments, String option, int defaultValue) {
        int index = arguments.indexOf(option);
        return index < 0 ? defaultValue : Integer.parseInt(arguments.get(index + 1));
    }

    private static String shellQuote(String value) {
        return "'" + value.replace("'", "'\"'\"'") + "'";
    }

    private static void runFakeFluidSynth(String[] args) throws Exception {
        if (Arrays.asList(args).contains("-F")) {
            StandardMidiFile score = StandardMidiFile.read(new ByteArrayInputStream(
                    Files.readAllBytes(Paths.get(args[args.length - 1]))));
            eqLong("preview timing", 500000L, score.durationMicros);
            DataOutputStream output = new DataOutputStream(System.out);
            output.writeFloat(0.5f);
            output.writeFloat(-0.25f);
            output.flush();
            return;
        }
        Path logPath = Paths.get(args[1]);
        try (PrintWriter record = new PrintWriter(Files.newBufferedWriter(logPath, StandardCharsets.UTF_8));
                BufferedReader input = new BufferedReader(new InputStreamReader(System.in, StandardCharsets.UTF_8))) {
            String inputrc = System.getenv("INPUTRC");
            record.println(inputrc);
            if (inputrc != null) {
                for (String setting : Files.readAllLines(Paths.get(inputrc), StandardCharsets.US_ASCII)) {
                    record.println(setting);
                }
            }
            for (int index = 2; index < args.length; index++) record.println(args[index]);
            String line;
            while ((line = input.readLine()) != null) {
                record.println(line);
                if (line.startsWith("echo ")) {
                    System.out.println("> " + line);
                    System.out.flush();
                    Path replyGate = logPath.resolveSibling("startup-reply");
                    Files.createFile(replyGate);
                    while (Files.exists(replyGate)) Thread.sleep(10L);
                    System.out.println("> " + line.substring(5));
                    System.out.flush();
                }
                if ("quit".equals(line)) break;
            }
        }
    }

    private static void eq(String label, int expected, int actual) {
        if (expected != actual) {
            throw new AssertionError(label + ": expected " + expected + ", got " + actual);
        }
    }

    private static void eqLong(String label, long expected, long actual) {
        if (expected != actual) {
            throw new AssertionError(label + ": expected " + expected + ", got " + actual);
        }
    }

    private static void eqText(String label, String expected, String actual) {
        if (expected == null ? actual != null : !expected.equals(actual)) {
            throw new AssertionError(label + ": expected " + expected + ", got " + actual);
        }
    }

    private static final class RecordingReceiver implements Receiver {
        final List<MidiMessage> messages = new ArrayList<MidiMessage>();
        long lastTimestamp;

        @Override
        public void send(MidiMessage message, long timeStamp) {
            messages.add((MidiMessage) message.clone());
            lastTimestamp = timeStamp;
        }

        @Override
        public void close() {
        }

        void clear() {
            messages.clear();
            lastTimestamp = 0L;
        }

        ShortMessage lastShortMessage() {
            return shortMessageAt(messages.size() - 1);
        }

        ShortMessage shortMessageAt(int index) {
            return (ShortMessage) messages.get(index);
        }
    }
}
