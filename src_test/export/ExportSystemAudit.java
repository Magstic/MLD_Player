package export;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Stream;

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
import mld.decode.ReservedEvent;
import mld.decode.SystemEvent;
import mld.decode.TrackDecoder;
import mld.decode.TrackEvent;
import mld.format.MldDocument;
import mld.format.MldReader;
import mld.format.MldWriter;
import mld.semantic.NativeProgram;
import mld.semantic.SemanticTestSupport;

/** Regression audit for the simple AUTO/MIDI/WAV export contract. */
public final class ExportSystemAudit {
    private ExportSystemAudit() {
    }

    public static void main(String[] args) throws Exception {
        auditExistingOutputIsPreserved();
        auditAutoRetainsSynthMidiAndWave(true);
        auditAutoRetainsSynthMidiAndWave(false);
        auditSingleFormatExports();
        auditFiniteLoopMidiLinearExport();
        auditInfiniteLoopMidiSegmentExport();
        auditWavUsesSemanticFiniteLoopTimeline();
        auditMelodyConversions();
        auditRetriggers();
        auditHandsetProfiles();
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

            ExportService service = new ExportService();
            String[] versionHeaders = {"0100", "0200", "0300", "0301", "0400"};
            MelodyMldTarget[] profiles = {MelodyMldTarget.P502, MelodyMldTarget.P503,
                    MelodyMldTarget.N504, MelodyMldTarget.N505, MelodyMldTarget.N901};
            for (int index = 0; index < profiles.length; index++) {
                MelodyMldTarget profile = profiles[index];
                boolean standardBend = index >= 2;
                ExportService.BatchArtifacts result =
                        service.convertMelodies(Collections.singletonList(midi), parent, profile);
                eq("MIDI to MLD converted count " + result.failures, 1, result.exportedCount);
                Path mld = onlyOutput(result);
                MldCompilation roundTrip = new MldCompiler().compile(mld);
                yes("written generation " + versionHeaders[index],
                        versionHeaders[index].equals(roundTrip.getDocument().lastInfoText("vers")));
                yes("untitled MIDI uses the file stem for its handset title",
                        "melody".equals(roundTrip.getDocument().lastInfoText("titl")));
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
                eq("timebase", standardBend ? 120 : 48, plan.tempoPoints.get(0).timebase);
                eq("round-trip tempo change", 150, plan.tempoPoints.get(plan.tempoPoints.size() - 1).tempo);
                yes("round-trip guitar program", plan.mappedControls.stream().anyMatch(
                        control -> control.status == ShortMessage.PROGRAM_CHANGE && control.data1 == 24));
                if (standardBend) {
                    yes("round-trip pitch bend", plan.mappedControls.stream().anyMatch(control ->
                            control.status == ShortMessage.PITCH_BEND && control.data1 == 0 && control.data2 == 72));
                    yes("round-trip modulation", plan.mappedControls.stream().anyMatch(control ->
                            control.status == ShortMessage.CONTROL_CHANGE && control.data1 == 1 && control.data2 == 78));
                }
                ExportService.BatchArtifacts reverse =
                        service.convertMelodies(Collections.singletonList(mld), parent, null);
                eq("MLD to MIDI converted count " + reverse.failures, 1, reverse.exportedCount);
                Files.delete(mld);
                Path exported = onlyOutput(reverse);
                long beat = MidiPlan.MIDI_PPQ;
                auditMidiClip(exported, plan.totalMidiTicks + 1L,
                        beat, 20 * beat, 23 * beat, 24 * beat, 27 * beat, 28 * beat);
                Files.delete(exported);
            }
        } finally {
            deleteTree(parent);
        }
    }

    private static void auditRetriggers() throws Exception {
        int[] spans = {2, 3, 253, 254, 255, 256, 508, 509, 510};
        for (MelodyMldTarget target : MelodyMldTarget.values()) {
            int grid = 480 / target.timebase();
            int half = grid / 2;
            // Release and re-press just before and exactly at the rounding boundary.
            checkRetrigger(target, half - 1, half - 1, false, target.timebase());
            checkRetrigger(target, half, half, false, target.timebase());

            // Pair short attacks with long tails across the 255-tick gate and its next refresh.
            for (int i = 0; i < spans.length; i++) {
                int attack = spans[i] * grid;
                int tail = spans[spans.length - 1 - i];
                checkRetrigger(target, attack, attack + 1, false, tail);
                checkRetrigger(target, attack, 1, true, tail);
            }
        }
    }

    private static void checkRetrigger(MelodyMldTarget target, int attack, int release, boolean pedal, int tail)
            throws Exception {
        Sequence source = new Sequence(Sequence.PPQ, 480);
        Track track = source.createTrack();
        int midiTicksPerMfiTick = source.getResolution() / target.timebase();
        int split = Math.round((float) attack / midiTicksPerMfiTick);
        int end = split + tail;
        int endMidiTick = end * midiTicksPerMfiTick;

        if (pedal) {
            addMidi(track, 0, ShortMessage.CONTROL_CHANGE, 64, 127);
        }
        addMidi(track, 0, ShortMessage.NOTE_ON, 60, 126);
        addMidi(track, release, ShortMessage.NOTE_OFF, 60, 0);
        addMidi(track, attack, ShortMessage.NOTE_ON, 60, 126);
        if (pedal) {
            addMidi(track, attack + 1, ShortMessage.NOTE_ON, 60, 0);
            addMidi(track, endMidiTick, ShortMessage.CONTROL_CHANGE, 64, 0);
        } else {
            addMidi(track, endMidiTick, ShortMessage.NOTE_ON, 60, 0);
        }

        byte[] mld = new MidiMelodyEncoder(target).encode(source, "Retrigger");
        List<MidiPlan.CompiledNote> notes = new MldCompiler().compile(mld).getMidiPlan().notes;
        String label = target.name() + " attack=" + attack + " release=" + release
                + " pedal=" + pedal + " tail=" + tail;
        eq(label + " attacks", split == 0 ? 1 : 2, notes.size());
        eq(label + " start", 0, notes.get(0).rawStartTick);
        if (split > 0) {
            eq(label + " first release", split, notes.get(0).rawEndTick);
        }

        MidiPlan.CompiledNote last = notes.get(notes.size() - 1);
        eq(label + " retrigger", split, last.rawStartTick);
        eq(label + " final release", end, last.rawEndTick);
        for (MidiPlan.CompiledNote note : notes) {
            eq(label + " pitch", 60, note.midiNote);
        }
    }

    private static void addMidi(Track melody, long tick, int command, int data1, int data2) throws Exception {
        addMidi(melody, tick, command, 0, data1, data2);
    }

    private static void addMidi(Track melody, long tick, int command, int channel, int data1, int data2)
            throws Exception {
        ShortMessage message = new ShortMessage();
        message.setMessage(command, channel, data1, data2);
        melody.add(new MidiEvent(message, tick));
    }

    private static void auditHandsetProfiles() throws Exception {
        Sequence chord = new Sequence(Sequence.PPQ, 240);
        Track track = chord.createTrack();
        addMidi(track, 0, ShortMessage.PITCH_BEND, 32, 72);
        for (int key = 48; key <= 86; key++) {
            addMidi(track, 0, ShortMessage.NOTE_ON, key, key);
            addMidi(track, 240, ShortMessage.NOTE_OFF, key, 0);
        }

        for (MelodyMldTarget target : MelodyMldTarget.values()) {
            byte[] bytes = new MidiMelodyEncoder(target).encode(chord, "Chord");
            MldDocument mld = new MldReader().read(bytes);
            List<DecodedTrack> decoded = new TrackDecoder().decodeAll(mld);
            eq("melody major type " + target.name(), 1, mld.majorType);
            eq("track count " + target.name(), target.legacy() ? 1 : 4, mld.trackCount);
            eq("note attributes " + target.name(), target.legacy() ? 0 : 1, mld.noteExtraBytes);
            eq("maximum parallel notes " + target.name(), Math.min(39, target.voices), decoded.get(0).noteCount);
            yes("handset version " + target.name(), target.version.version.equals(mld.lastInfoText("vers")));
            eq("flags " + target.name(), Math.max(0, target.extendedStatus()), mld.exstSize);
            yes("exst presence " + target.name(),
                    (target.extendedStatus() >= 0) == (mld.firstTopLevelChunk("exst") != null));
            yes("handset controls timing " + target.name(), decoded.get(0).events.stream().anyMatch(event ->
                    event instanceof SystemEvent && ((SystemEvent) event).timebase == target.timebase()));
            switch (target) {
                case P502:
                    yes("three-voice arrangement preserves strong upper notes", decoded.get(0).events.stream()
                            .filter(event -> event instanceof NoteEvent).allMatch(event -> ((NoteEvent) event).pitch >= 39));
                    break;
                case N502:
                    yes("FM startup includes four tone records", decoded.get(0).events.stream().anyMatch(event ->
                            event instanceof ReservedEvent && ((ReservedEvent) event).command == 0xF0
                                    && ((ReservedEvent) event).bodyLength() == 41));
                    break;
                case N503:
                    yes("NEC bend", hasMachineRecord(decoded, 0x11, 0xF1, 2, 32, 72));
                    break;
                case F503:
                    yes("Fujitsu bend", hasMachineRecord(decoded, 0x21, 2, 3, 72)
                            && hasMachineRecord(decoded, 0x21, 2, 4, 32));
                    break;
                case SO503:
                    yes("Sony bend", hasMachineRecord(decoded, 0x31, 0xE0, 32)
                            && hasMachineRecord(decoded, 0x31, 0xE8, 72));
                    break;
                case R692:
                    yes("R692 bend", hasMachineRecord(decoded, 0x51, 3, 0, 72)
                            && hasMachineRecord(decoded, 0x51, 4, 0, 32));
                    break;
                case N901:
                case N902:
                    yes("MFi 4 Yamaha startup", hasMachineRecord(decoded, 0x11, 1, 0xF3, 3, 8)
                            && hasMachineRecord(decoded, 0x11, target == MelodyMldTarget.N902 ? 2 : 1, 0xF3, 0x0A, 1));
                    break;
                default:
                    break;
            }
        }

        Sequence large = new Sequence(Sequence.PPQ, 48);
        Track longTrack = large.createTrack();
        for (int index = 0; index < 3000; index++) {
            addMidi(longTrack, 24 * index, ShortMessage.NOTE_ON, 60, 90);
            addMidi(longTrack, 24 * index + 12, ShortMessage.NOTE_OFF, 60, 0);
        }
        byte[] fitted = new MidiMelodyEncoder(MelodyMldTarget.P502).encode(large, "Long score");
        yes("old handset file meets its 5 KiB limit", fitted.length <= 5120 && fitted.length > 5100);
        DecodedTrack fittedTrack = new TrackDecoder().decodeAll(new MldReader().read(fitted)).get(0);
        yes("size reduction retains the beginning as a valid score",
                fittedTrack.noteCount > 1000 && fittedTrack.noteCount < 3000);
        for (int index = 3000; index < 26_000; index++) {
            addMidi(longTrack, 24 * index, ShortMessage.NOTE_ON, 60, 90);
            addMidi(longTrack, 24 * index + 12, ShortMessage.NOTE_OFF, 60, 0);
        }
        for (MelodyMldTarget target : new MelodyMldTarget[] {MelodyMldTarget.N905, MelodyMldTarget.P901}) {
            byte[] expanded = new MidiMelodyEncoder(target).encode(large, "Long score");
            yes("100 KiB handsets fit a longer score up to their own limit",
                    expanded.length > 102_000 && expanded.length <= 102_400);
            MldDocument document = new MldReader().read(expanded);
            DecodedTrack melodyTrack = new TrackDecoder().decodeAll(document).get(0);
            yes("100 KiB export retains the largest playable prefix",
                    melodyTrack.noteCount > 25_000 && melodyTrack.noteCount < 26_000);
            eq("unused melody tracks store only their end event", 4, document.tracks.get(1).copyPayload().length);
            yes("pure melody output omits sample resources", document.firstTopLevelChunk("ainf") == null);
        }
        auditHandsetRange(MelodyMldTarget.P502, 0, 45, 107);
        auditHandsetRange(MelodyMldTarget.N502, 14, 49, 84);
        auditHandsetRange(MelodyMldTarget.N504, 0, 21, 114);
        auditHandsetRange(MelodyMldTarget.P505, 0, 21, 119);

        Sequence pools = new Sequence(Sequence.PPQ, 240);
        Track mixed = pools.createTrack();
        for (int key = 60; key < 77; key++) {
            addMidi(mixed, 0, ShortMessage.NOTE_ON, key, 127);
            addMidi(mixed, 240, ShortMessage.NOTE_OFF, key, 0);
        }
        for (int key = 40; key <= 52; key++) {
            addMidi(mixed, 0, ShortMessage.NOTE_ON, 9, key, 127);
            addMidi(mixed, 240, ShortMessage.NOTE_OFF, 9, key, 0);
        }
        for (MelodyMldTarget target : new MelodyMldTarget[] {MelodyMldTarget.N504, MelodyMldTarget.N505}) {
            byte[] bytes = new MidiMelodyEncoder(target).encode(pools, "Drum pools");
            List<DecodedTrack> decoded = new TrackDecoder().decodeAll(new MldReader().read(bytes));
            eq("MA series FM budget", 16, decoded.get(0).noteCount);
            eq("MA series independent drum budget", target == MelodyMldTarget.N504 ? 8 : 13,
                    decoded.get(2).noteCount);
        }

        Sequence earlyDrums = new Sequence(Sequence.PPQ, 240);
        Track parts = earlyDrums.createTrack();
        addMidi(parts, 0, ShortMessage.NOTE_ON, 60, 100);
        addMidi(parts, 0, ShortMessage.NOTE_ON, 9, 42, 90);
        addMidi(parts, 0, ShortMessage.NOTE_ON, 9, 27, 80);
        addMidi(parts, 0, ShortMessage.CONTROL_CHANGE, 1, 78);
        addMidi(parts, 240, ShortMessage.NOTE_OFF, 60, 0);
        addMidi(parts, 240, ShortMessage.NOTE_OFF, 9, 42, 0);
        addMidi(parts, 240, ShortMessage.NOTE_OFF, 9, 27, 0);
        byte[] fm = new MidiMelodyEncoder(MelodyMldTarget.N502).encode(earlyDrums, "Noise");
        DecodedTrack noiseTrack = new TrackDecoder().decodeAll(new MldReader().read(fm)).get(0);
        yes("MA-1 hi-hat uses its fixed noise lane and pitch", noiseTrack.events.stream().anyMatch(event ->
                event instanceof NoteEvent && ((NoteEvent) event).status == 0xCF));
        byte[] ma2 = new MidiMelodyEncoder(MelodyMldTarget.N503).encode(earlyDrums, "Drums");
        List<DecodedTrack> ma2Tracks = new TrackDecoder().decodeAll(new MldReader().read(ma2));
        List<Integer> status = new ArrayList<Integer>();
        for (TrackEvent event : ma2Tracks.get(0).events) {
            if (event instanceof NoteEvent) status.add(((NoteEvent) event).status);
        }
        yes("MA-2 gives each drum key its own lane and moves melody after the drums",
                status.equals(Arrays.asList(0x8F, 0x07, 0x5B)));
        yes("MA-2 modulation addresses the relocated melody lane", hasMachineRecord(ma2Tracks, 0x11, 0xF1, 0x81, 78));
    }

    private static void auditHandsetRange(MelodyMldTarget target, int program, int low, int high) throws Exception {
        Sequence melody = new Sequence(Sequence.PPQ, 240);
        Track track = melody.createTrack();
        addMidi(track, 0, ShortMessage.PROGRAM_CHANGE, program, 0);
        int tick = 0;
        for (int key : new int[] {low - 1, low, high, high + 1}) {
            addMidi(track, tick, ShortMessage.NOTE_ON, key, 126);
            addMidi(track, tick + 120, ShortMessage.NOTE_OFF, key, 0);
            tick += 240;
        }
        MidiMelodyEncoder encoder = new MidiMelodyEncoder(target);
        MidiPlan plan = new MldCompiler().compile(encoder.encode(melody, "Range")).getMidiPlan();
        eq("only in-range notes are written for " + target.name(), 2, plan.notes.size());
        eq("lowest key is preserved", low, plan.notes.get(0).midiNote);
        eq("highest key is preserved", high, plan.notes.get(1).midiNote);
        eqLong("omitting a note preserves timing", MidiPlan.MIDI_PPQ, plan.notes.get(0).midiStartTick);
    }

    private static boolean hasMachineRecord(List<DecodedTrack> tracks, int... values) {
        byte[] payload = new byte[values.length];
        for (int index = 0; index < values.length; index++) payload[index] = (byte) values[index];
        return tracks.get(0).events.stream().anyMatch(event -> event instanceof MachineDependentEvent
                && Arrays.equals(((MachineDependentEvent) event).copyPayload(), payload));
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
            auditWaveFile(onlyOutput(wav), renderer.renderSampled(source.getNativeProgram(), 44100));

            SampledMldTarget.Version[] versions = SampledMldTarget.Version.values();
            for (SampledMldTarget.Version version : versions) {
                for (SampledMldTarget.Codec codec : version.codecs()) {
                    int rate = codec.sampleRates()[0];
                    int channels = codec.supportsStereo(rate) ? 2 : 1;
                    SampledMldTarget target = new SampledMldTarget(version, codec, rate, channels);
                    ExportService.BatchArtifacts result =
                            service.convertSamples(inputs, parent.resolve(version.name() + codec.name()), 0, target);
                    eq("sampled MLD succeeded " + result.failures, 1, result.exportedCount);
                    MldCompilation decoded = compiler.compile(onlyOutput(result));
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
            MldCompilation decoded = new MldCompiler().compile(onlyOutput(result));
            yes("WAV stem becomes sampled MLD title", "stereo".equals(decoded.getDocument().lastInfoText("titl")));
            StereoPcm pcm = new AudioRenderer().renderSampled(decoded.getNativeProgram(), 32000);
            eq("WAV resampling preserves duration", 320, pcm.getFrameCount());
            short[] samples = pcm.copyInterleavedPcm16();
            yes("WAV retains independent stereo signals", samples[240] > 1000 && samples[241] < -1000);
        } finally {
            deleteTree(parent);
        }
    }

    private static void auditExistingOutputIsPreserved() throws Exception {
        Path parent = Files.createTempDirectory("mld-export-collision-");
        try {
            ExportService service = new ExportService();
            Path input = parent.resolve("mixed.mld");
            Compiled mixed = compile(Arrays.<TrackEvent>asList(
                    note(0, 0, 10), audio(1, 0, 2, 0x45)), 10);
            ExportService.ExportArtifacts previous = service.exportPrepared(
                    mixed.program, mixed.midi, input, parent, ExportMode.AUTO);
            byte[] existing = {1, 2, 3};
            Files.write(previous.midiPath, existing);
            Files.delete(previous.wavPath);
            Files.createDirectory(previous.wavPath);

            ExportService.ExportArtifacts out = service.exportPrepared(
                    mixed.program, mixed.midi, input, parent, ExportMode.AUTO);
            yes("previous MIDI is preserved", Arrays.equals(existing, Files.readAllBytes(previous.midiPath)));
            yes("colliding directory is preserved", Files.isDirectory(previous.wavPath));
            auditMidiClip(out.midiPath, 401L, 0L);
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

            isNull("finite loop intro segment", out.introMidiPath);
            isNull("finite loop body segment", out.loopMidiPath);
            isNull("finite loop melody WAV", out.wavPath);
            auditMidiClip(out.midiPath, 1921L, 0L, 480L, 880L, 1280L, 1800L);

            List<TrackEvent> mixedEvents = new ArrayList<TrackEvent>(events);
            mixedEvents.add(3, audio(5, 14, 8, 0x45));
            Compiled mixed = compile(mixedEvents, 25);
            ExportService.ExportArtifacts mixedOut = new ExportService().exportPrepared(
                    mixed.program, mixed.midi, parent.resolve("mixed-loop.mld"), parent, ExportMode.AUTO);
            isNull("mixed finite intro segment", mixedOut.introMidiPath);
            isNull("mixed finite loop segment", mixedOut.loopMidiPath);
            auditMidiClip(mixedOut.midiPath, 1921L, 0L, 480L, 880L, 1280L, 1800L);
            auditWaveFile(mixedOut.wavPath, new AudioRenderer().render(mixed.program));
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

    private static void auditSingleFormatExports() throws Exception {
        Path parent = Files.createTempDirectory("mld-export-mode-");
        try {
            ExportService service = new ExportService();
            Compiled melody = compile(Collections.<TrackEvent>singletonList(note(0, 0, 10)), 10);
            Compiled sample = compile(Collections.<TrackEvent>singletonList(audio(0, 0, 2, 0x45)), 0);

            ExportService.ExportArtifacts melodyOut = service.exportPrepared(
                    melody.program, melody.midi, parent.resolve("melody.mld"), parent, ExportMode.AUTO);
            isNull("melody WAV", melodyOut.wavPath);
            ExportService.ExportArtifacts factory = new ExportService(AudioRenderer.rohm(2)).exportPrepared(
                    melody.program, melody.midi, parent.resolve("factory.mld"), parent, ExportMode.AUTO);
            auditWaveFile(factory.wavPath, AudioRenderer.rohm(2).render(melody.program));
            auditMidiClip(factory.midiPath, 401L, 0L);
            AudioRenderer ft = AudioRenderer.fuetrek();
            ExportService.ExportArtifacts nativeFt = new ExportService(ft).exportPrepared(
                    melody.program, melody.midi, parent.resolve("ft.mld"), parent, ExportMode.AUTO);
            auditWaveFile(nativeFt.wavPath, ft.render(melody.program));
            auditMidiClip(nativeFt.midiPath, 401L, 0L);
            auditMidiClip(melodyOut.midiPath, 401L, 0L);

            ExportService.ExportArtifacts sampleOut = service.exportPrepared(
                    sample.program, sample.midi, parent.resolve("sample.mld"), parent, ExportMode.AUTO);
            isNull("sample MIDI", sampleOut.midiPath);
            auditWaveFile(sampleOut.wavPath, new AudioRenderer().render(sample.program));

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
            auditWaveFile(out.wavPath, linear);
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
        short[] samples = pcm.copyInterleavedPcm16();
        for (int i = 0; i < samples.length; i++) {
            short actual = (short) le16(bytes, 44 + i * 2);
            if (samples[i] != actual) fail("WAV sample " + i, "expected " + samples[i] + ", got " + actual);
        }
    }

    private static Compiled compile(List<TrackEvent> events, int totalRawTicks) {
        NativeProgram program = SemanticTestSupport.compile(events, totalRawTicks);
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

    private static Path onlyOutput(ExportService.BatchArtifacts result) throws Exception {
        try (Stream<Path> paths = Files.list(result.outputDir)) {
            Path[] files = paths.toArray(Path[]::new);
            eq("files left after conversion", 1, files.length);
            return files[0];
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
        try (Stream<Path> stream = Files.walk(root)) {
            stream.forEach(paths::add);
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
