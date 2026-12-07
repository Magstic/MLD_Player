package export;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import javax.sound.midi.MidiSystem;
import javax.sound.midi.MetaMessage;
import javax.sound.midi.MidiEvent;
import javax.sound.midi.Sequence;
import javax.sound.midi.ShortMessage;
import javax.sound.midi.Track;

import audio.AudioRenderer;
import audio.StereoPcm;
import midi.MidiPlan;
import midi.MidiProjector;
import mld.compile.MldCompilation;
import mld.compile.MldCompiler;
import mld.decode.DecodedTrack;
import mld.decode.MachineDependentEvent;
import mld.decode.NoteEvent;
import mld.decode.SystemEvent;
import mld.decode.TrackDecoder;
import mld.decode.TrackEvent;
import mld.format.MldDocument;
import mld.format.MldWriter;
import mld.semantic.NativeCompiler;
import mld.semantic.NativeProgram;

/** Regression audit for the simple AUTO/MIDI/WAV export contract. */
public final class ExportSystemAudit {
    private ExportSystemAudit() {
    }

    public static void main(String[] args) throws Exception {
        auditAutoNamingAndWavEncoding();
        auditExistingOutputIsPreserved();
        auditAutoRetainsSynthMidiAndWave(true);
        auditAutoRetainsSynthMidiAndWave(false);
        auditExplicitModes();
        auditFiniteLoopMidiLinearExport();
        auditInfiniteLoopMidiSegmentExport();
        auditWavUsesSemanticFiniteLoopTimeline();
        auditMelodyConversions();
        auditSampleConversions();
        auditWavImport();
        System.out.println("ExportSystemAudit: PASS");
    }

    private static void auditMelodyConversions() throws Exception {
        Path parent = Files.createTempDirectory("mld-conversion-");
        try {
            Sequence source = new Sequence(Sequence.PPQ, 480);
            Track timing = source.createTrack();
            MetaMessage tempo = new MetaMessage();
            tempo.setMessage(0x51, new byte[] {0x06, 0x1A, (byte) 0x80}, 3); // 150 BPM
            timing.add(new MidiEvent(tempo, 9600));
            Track melody = source.createTrack();
            addMidi(melody, 0, ShortMessage.PROGRAM_CHANGE, 24, 0);
            addMidi(melody, 480, ShortMessage.PITCH_BEND, 0, 72);
            addMidi(melody, 480, ShortMessage.CONTROL_CHANGE, 1, 78);
            addMidi(melody, 480, ShortMessage.NOTE_ON, 60, 126);
            addMidi(melody, 480, ShortMessage.NOTE_ON, 60, 126);
            addMidi(melody, 4800, ShortMessage.NOTE_OFF, 60, 0);
            addMidi(melody, 4800, ShortMessage.NOTE_OFF, 60, 0);
            addMidi(melody, 9600, ShortMessage.NOTE_ON, 67, 126);
            addMidi(melody, 10080, ShortMessage.NOTE_ON, 67, 0);
            addMidi(melody, 11040, ShortMessage.NOTE_ON, 60, 126);
            addMidi(melody, 11520, ShortMessage.NOTE_ON, 60, 126);
            addMidi(melody, 11520, ShortMessage.NOTE_ON, 60, 126);
            addMidi(melody, 12000, ShortMessage.NOTE_OFF, 60, 0);
            addMidi(melody, 12240, ShortMessage.NOTE_OFF, 60, 0);
            addMidi(melody, 12480, ShortMessage.NOTE_ON, 60, 0);
            addMidi(melody, 12960, ShortMessage.CONTROL_CHANGE, 64, 127);
            addMidi(melody, 12960, ShortMessage.NOTE_ON, 60, 126);
            addMidi(melody, 13440, ShortMessage.NOTE_ON, 60, 126);
            addMidi(melody, 13680, ShortMessage.CONTROL_CHANGE, 123, 0);
            addMidi(melody, 13920, ShortMessage.CONTROL_CHANGE, 64, 0);
            addMidi(melody, 14400, ShortMessage.CONTROL_CHANGE, 64, 0);
            Path midi = parent.resolve("melody.MID");
            MidiSystem.write(source, 1, midi.toFile());

            Path output = parent.resolve("Conv");
            ExportService service = new ExportService();
            String[] versionHeaders = {"0100", "0200", "0300", "0301"};
            MfiVersion[] profiles = MfiVersion.values();
            eq("melody target count", versionHeaders.length, profiles.length);
            for (int index = 0; index < profiles.length; index++) {
                MfiVersion version = profiles[index];
                boolean mfi3 = index >= 2;
                ExportService.BatchArtifacts result =
                        service.convertMelodies(Collections.singletonList(midi), parent, version);
                eqPath("melody conversion output folder", output, result.outputDir);
                eq("MIDI to MLD converted count " + result.failures, 1, result.exportedCount);
                eq("pitch control warnings " + result.warnings, mfi3 ? 0 : 2, result.warnings.size());
                Path mld = output.resolve("melody.mld");
                MldCompilation roundTrip = new MldCompiler().compile(mld);
                yes("written generation " + versionHeaders[index],
                        versionHeaders[index].equals(roundTrip.getDocument().lastInfoText("vers")));
                MidiPlan plan = roundTrip.getMidiPlan();
                eq("round-trip notes with duplicates and overlaps", 6, plan.notes.size());
                eq("round-trip pitch", 60, plan.notes.get(0).midiNote);
                eq("round-trip velocity of the duplicated note", 126, plan.notes.get(0).velocity);
                eqLong("leading rest", MidiPlan.MIDI_PPQ, plan.notes.get(0).midiStartTick);
                eqLong("a long note ends without a reattack", 10L * MidiPlan.MIDI_PPQ, plan.notes.get(0).midiEndTick);
                eqLong("long rest after a note", 20L * MidiPlan.MIDI_PPQ, plan.notes.get(1).midiStartTick);
                eqLong("velocity-zero note off", 21L * MidiPlan.MIDI_PPQ, plan.notes.get(1).midiEndTick);
                eq("first overlapping pitch", 60, plan.notes.get(2).midiNote);
                eq("second overlapping pitch", 60, plan.notes.get(3).midiNote);
                eqLong("first overlapping attack", 23L * MidiPlan.MIDI_PPQ, plan.notes.get(2).midiStartTick);
                eqLong("first note stops at retrigger", 24L * MidiPlan.MIDI_PPQ, plan.notes.get(2).midiEndTick);
                eqLong("second overlapping attack", 24L * MidiPlan.MIDI_PPQ, plan.notes.get(3).midiStartTick);
                eqLong("earlier releases do not stop the retrigger", 26L * MidiPlan.MIDI_PPQ,
                        plan.notes.get(3).midiEndTick);
                eqLong("sustain allows a retrigger", 28L * MidiPlan.MIDI_PPQ, plan.notes.get(5).midiStartTick);
                eqLong("all notes off releases both attacks when the pedal lifts", 29L * MidiPlan.MIDI_PPQ,
                        plan.notes.get(5).midiEndTick);
                eq("SMF default tempo", 120, plan.tempoPoints.get(0).tempo);
                eq("timebase", mfi3 ? 480 : 48, plan.tempoPoints.get(0).timebase);
                eq("round-trip tempo change", 150, plan.tempoPoints.get(plan.tempoPoints.size() - 1).tempo);
                yes("round-trip guitar program", plan.mappedControls.stream().anyMatch(
                        control -> control.status == ShortMessage.PROGRAM_CHANGE && control.data1 == 24));
                if (mfi3) {
                    yes("round-trip pitch bend", plan.mappedControls.stream().anyMatch(control ->
                            control.status == ShortMessage.PITCH_BEND && control.data1 == 0 && control.data2 == 72));
                    yes("round-trip modulation", plan.mappedControls.stream().anyMatch(control ->
                            control.status == ShortMessage.CONTROL_CHANGE && control.data1 == 1 && control.data2 == 78));
                }
                ExportService.BatchArtifacts reverse =
                        service.convertMelodies(Collections.singletonList(mld), parent, null);
                eq("MLD to MIDI converted count " + reverse.failures, 1, reverse.exportedCount);
                Track[] roundTripTracks = MidiSystem.getSequence(output.resolve("melody.mid").toFile()).getTracks();
                yes("converted MIDI contains timing and melody tracks", roundTripTracks.length >= 2);
                Files.delete(mld);
                Files.delete(output.resolve("melody.mid"));
            }
        } finally {
            deleteTree(parent);
        }
    }

    private static void addMidi(Track melody, long tick, int command, int data1, int data2) throws Exception {
        ShortMessage message = new ShortMessage();
        message.setMessage(command, 0, data1, data2);
        melody.add(new MidiEvent(message, tick));
    }

    private static void auditSampleConversions() throws Exception {
        Path parent = Files.createTempDirectory("mld-sample-conversion-");
        try {
            Path input = parent.resolve("mixed.mld");
            byte[] codes = new byte[512];
            Arrays.fill(codes, (byte)0x38);
            byte[] track = {0, 0x7F, 0, 0, 0x3F, 0, 0x0F, 1, 0, (byte)0xFF, (byte)0xDF, 0};
            Files.write(input, new MldWriter().writeSample("0400", "Original", 0x80, 8000, 4, 2, codes, track));
            MldCompiler compiler = new MldCompiler();
            AudioRenderer renderer = new AudioRenderer();
            MldCompilation source = compiler.compile(input);
            eq("input has a melody", 1, source.getMidiPlan().notes.size());
            StereoPcm sampled = renderer.renderSampled(source.getNativeProgram(), 32000);
            eq("input sampled frames", 2048, sampled.getFrameCount());
            ExportService service = new ExportService();
            List<Path> inputs = Collections.singletonList(input);
            ExportService.BatchArtifacts wav = service.convertSamples(inputs, parent, 44100, null);
            eq("sampled WAV succeeded " + wav.failures, 1, wav.exportedCount);
            auditWaveFile(wav.outputDir.resolve("mixed.wav"), renderer.renderSampled(source.getNativeProgram(), 44100));

            SampledMldTarget.Version[] versions = SampledMldTarget.Version.values();
            for (SampledMldTarget.Version version : versions) {
                for (SampledMldTarget.Codec codec : version.codecs()) {
                    int rate = codec.sampleRates()[0];
                    int channels = codec.supportsStereo(rate) ? 2 : 1;
                    SampledMldTarget target = new SampledMldTarget(version, codec, rate, channels);
                    ExportService.BatchArtifacts result =
                            service.convertSamples(inputs, parent.resolve(version.name() + codec.name()), 0, target);
                    eq("sampled MLD succeeded " + result.failures, 1, result.exportedCount);
                    MldCompilation decoded = compiler.compile(result.outputDir.resolve("mixed.mld"));
                    eq("output contains no melody", 0, decoded.getMidiPlan().notes.size());
                    yes("written sample version", version.header.equals(decoded.getDocument().lastInfoText("vers")));
                    yes("source title carried over", "Original".equals(decoded.getDocument().lastInfoText("titl")));
                    StereoPcm pcm = renderer.renderSampled(decoded.getNativeProgram(), 32000);
                    if (codec.layout == SampledMldTarget.Layout.ADAT) {
                        eq("sampled resource uses track playback",
                                1, decoded.getDocument().firstTopLevelChunk("ainf").payloadByte(0));
                    }
                    eq("sampled output duration", 2048, pcm.getFrameCount());
                    short[] samples = pcm.copyInterleavedPcm16();
                    yes("encoded frames contain a decoded signal", samples[100] > 100 || samples[200] > 100);
                }
            }
        } finally {
            deleteTree(parent);
        }
    }

    private static void auditWavImport() throws Exception {
        Path parent = Files.createTempDirectory("wav-to-mld-");
        try {
            int frames = 480;
            int dataBytes = frames * 8;
            ByteBuffer wave = ByteBuffer.allocate(44 + dataBytes).order(ByteOrder.LITTLE_ENDIAN);
            wave.put(new byte[] {'R', 'I', 'F', 'F'}).putInt(36 + dataBytes);
            wave.put(new byte[] {'W', 'A', 'V', 'E', 'f', 'm', 't', ' '}).putInt(16);
            wave.putShort((short)3).putShort((short)2).putInt(48000).putInt(384000);
            wave.putShort((short)8).putShort((short)32);
            wave.put(new byte[] {'d', 'a', 't', 'a'}).putInt(dataBytes);
            for (int frame = 0; frame < frames; frame++) {
                wave.putFloat(0.5f).putFloat(-0.25f);
            }
            Path input = Files.write(parent.resolve("stereo.wav"), wave.array());
            Path truncated = Files.write(parent.resolve("truncated.wav"), Arrays.copyOf(wave.array(), 60));
            SampledMldTarget target = new SampledMldTarget(SampledMldTarget.Version.MFI_4,
                    SampledMldTarget.Codec.ADPCM, 16000, 2);
            ExportService.BatchArtifacts result =
                    new ExportService().convertWavToMld(Arrays.asList(truncated, input), parent, target);
            eq("WAV exports after failed input " + result.failures, 1, result.exportedCount);
            eq("truncated WAV fails", 1, result.failures.size());
            no("no partial MLD", Files.exists(result.outputDir.resolve("truncated.mld")));
            MldCompilation decoded = new MldCompiler().compile(result.outputDir.resolve("stereo.mld"));
            yes("WAV stem becomes sampled MLD title", "stereo".equals(decoded.getDocument().lastInfoText("titl")));
            StereoPcm pcm = new AudioRenderer().renderSampled(decoded.getNativeProgram(), 32000);
            eq("WAV resampling preserves duration", 320, pcm.getFrameCount());
            short[] samples = pcm.copyInterleavedPcm16();
            yes("WAV retains independent stereo signals", samples[240] > 1000 && samples[241] < -1000);
        } finally {
            deleteTree(parent);
        }
    }

    private static void auditAutoNamingAndWavEncoding() throws Exception {
        Path parent = Files.createTempDirectory("mld-export-auto-");
        try {
            ExportService service = new ExportService();

            Compiled melody = compile(Collections.<TrackEvent>singletonList(note(0, 0, 10)), 10);
            ExportService.ExportArtifacts melodyOut = service.exportPrepared(
                    melody.program, melody.midi, parent.resolve("melody.mld"), parent, ExportMode.AUTO);
            pathName("melody MIDI", "melody.mid", melodyOut.midiPath);
            isNull("melody WAV", melodyOut.wavPath);

            Compiled sample = compile(Collections.<TrackEvent>singletonList(audio(0, 0, 2, 0x45)), 0);
            ExportService.ExportArtifacts sampleOut = service.exportPrepared(
                    sample.program, sample.midi, parent.resolve("sample.mld"), parent, ExportMode.AUTO);
            isNull("sample MIDI", sampleOut.midiPath);
            pathName("sample WAV", "sample.wav", sampleOut.wavPath);
            auditWaveFile(sampleOut.wavPath, new AudioRenderer().render(sample.program));

            List<TrackEvent> mixedEvents = new ArrayList<TrackEvent>();
            mixedEvents.add(note(0, 0, 10));
            mixedEvents.add(audio(1, 0, 2, 0x45));
            Compiled mixed = compile(mixedEvents, 10);
            ExportService.ExportArtifacts mixedOut = service.exportPrepared(
                    mixed.program, mixed.midi, parent.resolve("mixed.mld"), parent, ExportMode.AUTO);
            pathName("mixed MIDI", "mixed.mid", mixedOut.midiPath);
            pathName("mixed WAV", "mixed.sfx.wav", mixedOut.wavPath);

        } finally {
            deleteTree(parent);
        }
    }

    private static void auditExistingOutputIsPreserved() throws Exception {
        Path parent = Files.createTempDirectory("mld-export-collision-");
        try {
            Path root = Files.createDirectory(parent.resolve(ExportService.OUTPUT_DIRECTORY_NAME));
            byte[] existing = {1, 2, 3};
            Path previousMidi = Files.write(root.resolve("mixed.mid"), existing);
            Path previousWav = Files.createDirectory(root.resolve("mixed.sfx.wav"));
            Compiled mixed = compile(Arrays.<TrackEvent>asList(
                    note(0, 0, 10), audio(1, 0, 2, 0x45)), 10);
            ExportService.ExportArtifacts out = new ExportService().exportPrepared(
                    mixed.program, mixed.midi, parent.resolve("mixed.mld"), parent, ExportMode.AUTO);

            yes("previous MIDI is preserved", Arrays.equals(existing, Files.readAllBytes(previousMidi)));
            yes("colliding directory is preserved", Files.isDirectory(previousWav));
            pathName("new MIDI name", "mixed (2).mid", out.midiPath);
            pathName("new WAV name", "mixed (2).sfx.wav", out.wavPath);
            yes("new MIDI is readable", MidiSystem.getSequence(out.midiPath.toFile()).getTickLength() > 0);
            auditWaveFile(out.wavPath, new AudioRenderer().render(mixed.program));
        } finally {
            deleteTree(parent);
        }
    }

    private static void auditAutoRetainsSynthMidiAndWave(boolean ft) throws Exception {
        Path parent = Files.createTempDirectory("mld-export-synth-");
        try {
            byte[] command = ft ? new byte[] {0x71, (byte)0x92, 0x41, 1, 60, 0}
                    : new byte[] {0x71, 0x12, 7, 0, 4, (byte)0x80, 0, 0, 0};
            MachineDependentEvent machine = new MachineDependentEvent(0, 0, 0, 0, 0xFF, command);
            Compiled synth = compile(Arrays.<TrackEvent>asList(machine, note(1, 0, 20)), 20);
            AudioRenderer renderer = new AudioRenderer();
            boolean renderedInPlayback = renderer.preparePlayback(synth.program)
                    .rendersNote(synth.midi.notes.get(0).startOrder);
            if (ft) yes("FT voice renders during playback", renderedInPlayback);
            else no("normal replacement renders only in the WAV", renderedInPlayback);

            ExportService service = new ExportService();
            ExportService.ExportArtifacts auto = service.exportPrepared(
                    synth.program, synth.midi, parent.resolve("synth.mld"), parent, ExportMode.AUTO);
            ExportService.ExportArtifacts midiOnly = service.exportPrepared(
                    synth.program, synth.midi, parent.resolve("synth-midi.mld"), parent, ExportMode.MIDI);
            pathName("synth AUTO MIDI", "synth.mid", auto.midiPath);
            pathName("synth AUTO WAV", "synth.sfx.wav", auto.wavPath);
            yes("synth AUTO MIDI matches explicit MIDI",
                    Arrays.equals(Files.readAllBytes(midiOnly.midiPath), Files.readAllBytes(auto.midiPath)));
            auditWaveFile(auto.wavPath, renderer.render(synth.program));
        } finally {
            deleteTree(parent);
        }
    }

    private static void auditFiniteLoopMidiLinearExport() throws Exception {
        Path parent = Files.createTempDirectory("mld-export-midi-loop-");
        try {
            List<TrackEvent> events = new ArrayList<TrackEvent>();
            events.add(note(0, 0, 8));
            events.add(system(1, 10, 0xDD, 0x00));
            events.add(note(2, 12, 4));
            events.add(system(3, 20, 0xDD, 0x09)); // finite N=2
            events.add(note(4, 25, 3)); // suffix must remain reachable
            Compiled compiled = compile(events, 25);

            ExportService.ExportArtifacts out = new ExportService().exportPrepared(
                    compiled.program, compiled.midi, parent.resolve("looped.mld"), parent, ExportMode.AUTO);

            Path root = parent.resolve(ExportService.OUTPUT_DIRECTORY_NAME);
            pathName("finite loop primary MIDI", "looped.mid", out.midiPath);
            isNull("finite loop intro segment", out.introMidiPath);
            isNull("finite loop body segment", out.loopMidiPath);
            isNull("finite loop melody WAV", out.wavPath);
            eqPath("finite loop flat parent", root, out.midiPath.getParent());
            no("finite loop does not create segment directory", Files.exists(root.resolve("looped")));

            auditMidiClip(out.midiPath, 1921L, 0L, 480L, 880L, 1280L, 1800L);

            List<TrackEvent> mixedEvents = new ArrayList<TrackEvent>();
            mixedEvents.add(note(0, 0, 8));
            mixedEvents.add(system(1, 10, 0xDD, 0x00));
            mixedEvents.add(note(2, 12, 4));
            mixedEvents.add(audio(5, 14, 8, 0x45));
            mixedEvents.add(system(3, 20, 0xDD, 0x09));
            mixedEvents.add(note(4, 25, 3));
            Compiled mixed = compile(mixedEvents, 25);
            ExportService.ExportArtifacts mixedOut = new ExportService().exportPrepared(
                    mixed.program, mixed.midi, parent.resolve("mixed-loop.mld"), parent, ExportMode.AUTO);
            eqPath("mixed finite MIDI parent", root, mixedOut.midiPath.getParent());
            isNull("mixed finite intro segment", mixedOut.introMidiPath);
            isNull("mixed finite loop segment", mixedOut.loopMidiPath);
            pathName("mixed finite WAV", "mixed-loop.sfx.wav", mixedOut.wavPath);
            eqPath("mixed finite WAV parent", root, mixedOut.wavPath.getParent());
        } finally {
            deleteTree(parent);
        }
    }

    private static void auditInfiniteLoopMidiSegmentExport() throws Exception {
        Path parent = Files.createTempDirectory("mld-export-midi-infinite-");
        try {
            List<TrackEvent> events = new ArrayList<TrackEvent>();
            events.add(note(0, 0, 4));
            events.add(system(1, 10, 0xDD, 0x00));
            events.add(note(2, 12, 4));
            events.add(system(3, 20, 0xDD, 0x01)); // repeat nibble 0 -> native infinite
            events.add(note(4, 25, 3)); // unreachable suffix
            Compiled compiled = compile(events, 25);

            ExportService.ExportArtifacts out = new ExportService().exportPrepared(
                    compiled.program, compiled.midi, parent.resolve("infinite.mld"), parent, ExportMode.AUTO);
            Path dir = parent.resolve(ExportService.OUTPUT_DIRECTORY_NAME).resolve("infinite");
            eqPath("infinite export segment directory", dir, out.midiPath.getParent());
            pathName("infinite full MIDI", "infinite.mid", out.midiPath);
            pathName("infinite intro MIDI", "infinite.intro.mid", out.introMidiPath);
            pathName("infinite cycle MIDI", "infinite.loop.mid", out.loopMidiPath);
            isNull("infinite melody WAV", out.wavPath);
            auditMidiClip(out.midiPath, 801L, 0L, 480L);
            auditMidiClip(out.introMidiPath, 401L, 0L);
            auditMidiClip(out.loopMidiPath, 401L, 80L);
        } finally {
            deleteTree(parent);
        }
    }

    private static void auditMidiClip(Path path, long endTick, Long... noteStarts) throws Exception {
        Sequence sequence = MidiSystem.getSequence(path.toFile());
        eqLong(path.getFileName() + " MIDI length", endTick, sequence.getTickLength());
        List<Long> actual = new ArrayList<Long>();
        for (Track track : sequence.getTracks()) {
            for (int i = 0; i < track.size(); i++) {
                MidiEvent event = track.get(i);
                if (event.getMessage() instanceof ShortMessage) {
                    ShortMessage message = (ShortMessage) event.getMessage();
                    if (message.getCommand() == ShortMessage.NOTE_ON && message.getData2() != 0) {
                        actual.add(event.getTick());
                    }
                }
            }
        }
        Collections.sort(actual);
        List<Long> expected = Arrays.asList(noteStarts);
        if (!expected.equals(actual)) {
            fail(path.getFileName() + " note-on ticks", "expected " + expected + ", got " + actual);
        }
    }

    private static void auditExplicitModes() throws Exception {
        Path parent = Files.createTempDirectory("mld-export-mode-");
        try {
            ExportService service = new ExportService();
            Compiled melody = compile(Collections.<TrackEvent>singletonList(note(0, 0, 10)), 10);
            Compiled sample = compile(Collections.<TrackEvent>singletonList(audio(0, 0, 2, 0x45)), 0);

            expectRejected("MIDI rejects sample-only", new CheckedAction() {
                @Override
                public void run() throws Exception {
                    service.exportPrepared(
                            sample.program, sample.midi, parent.resolve("sample.mld"), parent, ExportMode.MIDI);
                }
            });
            expectRejected("WAV rejects melody-only", new CheckedAction() {
                @Override
                public void run() throws Exception {
                    service.exportPrepared(
                            melody.program, melody.midi, parent.resolve("melody.mld"), parent, ExportMode.WAV);
                }
            });
        } finally {
            deleteTree(parent);
        }
    }

    private static void auditWavUsesSemanticFiniteLoopTimeline() throws Exception {
        Path parent = Files.createTempDirectory("mld-export-loop-");
        try {
            List<TrackEvent> events = new ArrayList<TrackEvent>();
            events.add(system(0, 10, 0xDD, 0x00));
            events.add(audio(1, 19, 8, 0x45));
            events.add(system(2, 20, 0xDD, 0x09));
            Compiled compiled = compile(events, 20);
            StereoPcm linear = new AudioRenderer().render(compiled.program);
            ExportService.ExportArtifacts out = new ExportService().exportPrepared(
                    compiled.program, compiled.midi, parent.resolve("looped.mld"), parent, ExportMode.WAV);
            pathName("looped WAV", "looped.wav", out.wavPath);
            int dataBytes = le32(Files.readAllBytes(out.wavPath), 40);
            eq("linear WAV data bytes", linear.getFrameCount() * 4, dataBytes);
        } finally {
            deleteTree(parent);
        }
    }

    private static void auditWaveFile(Path path, StereoPcm pcm) throws Exception {
        byte[] bytes = Files.readAllBytes(path);
        text("RIFF", bytes, 0, "RIFF");
        text("WAVE", bytes, 8, "WAVE");
        text("fmt", bytes, 12, "fmt ");
        eq("PCM format", 1, le16(bytes, 20));
        eq("stereo channels", 2, le16(bytes, 22));
        eq("sample rate", pcm.getSampleRate(), le32(bytes, 24));
        eq("bits", 16, le16(bytes, 34));
        text("data", bytes, 36, "data");
        eq("data size", pcm.getFrameCount() * 4, le32(bytes, 40));
        eq("file size", 44 + pcm.getFrameCount() * 4, bytes.length);
    }

    private static Compiled compile(List<TrackEvent> events, int totalRawTicks) {
        int noteCount = 0;
        int systemCount = 0;
        int machineCount = 0;
        for (TrackEvent event : events) {
            if (event instanceof NoteEvent) noteCount++;
            if (event instanceof SystemEvent) systemCount++;
            if (event instanceof MachineDependentEvent) machineCount++;
        }
        DecodedTrack decoded = new DecodedTrack(
                0, 0, totalRawTicks, noteCount, 0, systemCount, machineCount,
                events, Collections.<String>emptyList());
        MldDocument document = new MldDocument(
                "melo", 0, 0, 0, 0, 1, 0, 0,
                Collections.<Long>emptyList(), Collections.emptyList(), Collections.emptyList());
        NativeProgram program = new NativeCompiler().compile(document, Collections.singletonList(decoded));
        return new Compiled(program, new MidiProjector().project(program));
    }

    private static NoteEvent note(int eventIndex, int rawTick, int gate) {
        return new NoteEvent(0, eventIndex, 0, rawTick, 0x05, 0, 5, gate, 48, 0, 1);
    }

    private static SystemEvent system(int eventIndex, int rawTick, int command, int value) {
        return new SystemEvent(
                0, eventIndex, 0, rawTick, command, value,
                TrackDecoder.commandName(command), -1, -1);
    }

    private static MachineDependentEvent audio(
            int eventIndex, int rawTick, int encodedBytes, int formatByte) {
        byte[] payload = new byte[9 + encodedBytes];
        payload[0] = 0x71;
        payload[1] = (byte) 0x84;
        payload[2] = 0x00;
        payload[3] = (byte) formatByte;
        payload[4] = 0x00;
        payload[5] = 0x00;
        payload[6] = 0x00;
        payload[7] = 0x00;
        payload[8] = (byte) encodedBytes;
        for (int i = 0; i < encodedBytes; i++) {
            payload[9 + i] = (byte) (i * 13 + 7);
        }
        return new MachineDependentEvent(0, eventIndex, 0, rawTick, 0xFF, payload);
    }

    private static int le16(byte[] bytes, int offset) {
        return (bytes[offset] & 0xFF) | ((bytes[offset + 1] & 0xFF) << 8);
    }

    private static int le32(byte[] bytes, int offset) {
        return (bytes[offset] & 0xFF)
                | ((bytes[offset + 1] & 0xFF) << 8)
                | ((bytes[offset + 2] & 0xFF) << 16)
                | ((bytes[offset + 3] & 0xFF) << 24);
    }

    private static void text(String label, byte[] bytes, int offset, String expected) {
        for (int i = 0; i < expected.length(); i++) {
            if ((char) (bytes[offset + i] & 0xFF) != expected.charAt(i)) {
                fail(label, "unexpected text at byte " + (offset + i));
            }
        }
    }

    private static void pathName(String label, String expected, Path actual) {
        if (actual == null || !expected.equals(actual.getFileName().toString())) {
            fail(label, "expected " + expected + ", got " + actual);
        }
    }

    private static void expectRejected(String label, CheckedAction action) throws Exception {
        try {
            action.run();
            fail(label, "expected export rejection");
        } catch (IllegalArgumentException expected) {
            // expected
        }
    }

    private static void deleteTree(Path root) throws Exception {
        if (root == null || !Files.exists(root)) return;
        List<Path> paths = new ArrayList<Path>();
        java.util.stream.Stream<Path> stream = Files.walk(root);
        try {
            java.util.Iterator<Path> iterator = stream.iterator();
            while (iterator.hasNext()) paths.add(iterator.next());
        } finally {
            stream.close();
        }
        Collections.sort(paths, Collections.reverseOrder());
        for (Path path : paths) Files.deleteIfExists(path);
    }

    private static void eq(String label, int expected, int actual) {
        if (expected != actual) fail(label, "expected " + expected + ", got " + actual);
    }


    private static void eqLong(String label, long expected, long actual) {
        if (expected != actual) fail(label, "expected " + expected + ", got " + actual);
    }

    private static void eqPath(String label, Path expected, Path actual) {
        if (actual == null || !expected.equals(actual)) fail(label, "expected " + expected + ", got " + actual);
    }

    private static void yes(String label, boolean value) {
        if (!value) fail(label, "expected true");
    }

    private static void no(String label, boolean value) {
        if (value) fail(label, "expected false");
    }

    private static void isNull(String label, Object value) {
        if (value != null) fail(label, "expected null, got " + value);
    }

    private static void fail(String label, String detail) {
        throw new AssertionError(label + ": " + detail);
    }

    private interface CheckedAction {
        void run() throws Exception;
    }

    private static final class Compiled {
        final NativeProgram program;
        final MidiPlan midi;

        Compiled(NativeProgram program, MidiPlan midi) {
            this.program = program;
            this.midi = midi;
        }
    }
}
