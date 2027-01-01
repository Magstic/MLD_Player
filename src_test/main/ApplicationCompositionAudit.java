package main;

import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Collections;
import java.util.List;
import java.util.zip.CRC32;
import java.util.zip.GZIPOutputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

import javax.sound.midi.Sequence;

import audio.AudioRenderer;
import midi.MidiSequenceEncoder;
import mld.format.MldFormatException;
import playback.PlaybackContent;

/** Regression coverage for loading MLD inputs and preparing playback. */
public final class ApplicationCompositionAudit {
    private ApplicationCompositionAudit() {
    }

    public static void main(String[] args) throws Exception {
        auditSharedLoadAndPlaybackComposition();
        auditNormalSynthPlaybackComposition();
        auditSampledAudioDuration();
        auditMalformedInputRejected();
        auditEmbeddedTrackScanner();
        System.out.println("ApplicationCompositionAudit: PASS");
    }

    private static void auditMalformedInputRejected() throws Exception {
        Path input = Files.createTempFile("mld-broken-", ".mld");
        TrackWorkflow workflow = new TrackWorkflow();
        try {
            byte[] valid = fixture();
            byte[] unknownChunk = valid.clone();
            unknownChunk[13] = 'x';
            byte[] truncated = java.util.Arrays.copyOf(valid, valid.length - 1);
            byte[] eventOverrun = fixture(new byte[] {0, (byte) 0xFF, (byte) 0xF1, 0, 7});
            for (byte[] bytes : new byte[][] {unknownChunk, truncated, eventOverrun}) {
                Files.write(input, bytes);
                try {
                    workflow.load(input);
                    throw new AssertionError("Malformed MLD loaded");
                } catch (MldFormatException expected) {
                    // The shared loader rejects malformed containers and events.
                }
            }
        } finally {
            Files.deleteIfExists(input);
        }
    }

    private static void auditSharedLoadAndPlaybackComposition() throws Exception {
        Path input = Files.createTempFile("mld-round10-", ".mld");
        try {
            Files.write(input, fixture());
            TrackWorkflow workflow = new TrackWorkflow();
            ApplicationTrack track = workflow.load(input);

            eq("title", "Workflow Song", track.title);
            eq("copyright", "Round10", track.copyright);
            eq("declared tracks", 1, track.trackCount);
            yes("track playable", track.isPlayable());
            PlaybackContent content = workflow.preparePlayback(track);
            yes("playback MIDI participant", content.hasMidi());
            eq("playback notes", 1, content.midi.notes.size());
            no("playback PCM participant", content.hasPcm());

            TrackWorkflow ft = new TrackWorkflow(AudioRenderer.fuetrek());
            ApplicationTrack ftTrack = ft.load(input);
            yes("FT load needs no MIDI plan", ftTrack.midi == null);
            PlaybackContent ftPlayback = ft.preparePlayback(ftTrack);
            yes("FT plays ordinary notes", ftPlayback.hasPcm()
                    && ftPlayback.audio.rendersNote(ftTrack.program.melody.noteActions.get(0).order));
            no("FT playback needs no MIDI device", ftPlayback.hasMidi());

            TrackWorkflow rohm = new TrackWorkflow(AudioRenderer.rohm(0));
            ApplicationTrack nativeTrack = rohm.load(input);
            yes("native load needs no MIDI plan", nativeTrack.midi == null);
            yes("native timing without MIDI", nativeTrack.isPlayable() && nativeTrack.durationMillis > 0);
            PlaybackContent factory = rohm.preparePlayback(nativeTrack);
            yes("ROHM plays ordinary notes", factory.hasPcm());
            no("ROHM note is not doubled by MIDI", factory.hasMidi());

            Files.write(input, fixture(new byte[] {
                    0, -1, (byte)0xBA, 1, 0, -1, (byte)0xE1, 2, 0, -1, (byte)0xE0, 0,
                    0, 50, 4, 10, -1, (byte)0xDF, 0
            }));
            TrackWorkflow.LoadResult loaded = rohm.loadWithEvents(input);
            ApplicationTrack outside = loaded.track;
            eq("MIDI export keeps the out-of-range drum", 1, loaded.compilation.getMidiPlan().notes.size());
            yes("MIDI export leaves native playback independent", outside.midi == null);
            PlaybackContent unsupported = rohm.preparePlayback(outside);
            no("key 85 has no ROHM drum", unsupported.audio.rendersNote(outside.program.melody.noteActions.get(0).order));
            yes("unsupported notes never open MIDI", unsupported.midi == null && !unsupported.hasMidi());

            ApplicationTrack ftDrum = ft.load(input);
            PlaybackContent ftOutside = ft.preparePlayback(ftDrum);
            no("key 85 has no FT drum", ftOutside.audio.rendersNote(ftDrum.program.melody.noteActions.get(0).order));
            no("FT skips unsupported notes without MIDI", ftOutside.hasMidi());

            Sequence workflowSequence = new MidiSequenceEncoder().encode(content.midi);
            eq("playlist duration matches MIDI sequence",
                    Math.round(workflowSequence.getMicrosecondLength() / 1000.0), track.durationMillis);
        } finally {
            Files.deleteIfExists(input);
        }
    }

    private static void auditNormalSynthPlaybackComposition() throws Exception {
        Path input = Files.createTempFile("mld-normal-synth-", ".mld");
        try {
            Files.write(input, fixture(new byte[] {
                    0, (byte)0xFF, (byte)0xE0, 4,
                    0, (byte)0xFF, (byte)0xFF, 0, 9, 0x71, 0x12, 7, 0, 4, (byte)0x80, 0, 0, 4,
                    0, 15, 30, 30, (byte)0xFF, (byte)0xDF, 0
            }));
            TrackWorkflow workflow = new TrackWorkflow();
            ApplicationTrack track = workflow.load(input);
            yes("fixture selects the normal replacement",
                    track.program.melody.noteActions.get(0).normalReplacementKey >= 0);
            PlaybackContent content = workflow.preparePlayback(track);
            yes("normal replacement note uses MIDI", content.hasMidi());
            no("normal replacement creates no PCM participant", content.hasPcm());
            eq("normal replacement preserves the projected note", 1, content.midi.notes.size());
        } finally {
            Files.deleteIfExists(input);
        }
    }

    private static void auditEmbeddedTrackScanner() throws Exception {
        EmbeddedTrackScanner scanner = new EmbeddedTrackScanner();
        Path base = Files.createTempDirectory("mld-embedded-scan-");
        try {
            byte[] melody = fixture();
            byte[] audio = audioFixture();
            byte[] midi = {'M', 'T', 'h', 'd', 0, 0, 0, 6, 0, 0, 0, 1, 0, 96,
                    'M', 'T', 'r', 'k', 0, 0, 0, 12,
                    0, (byte) 0x90, 60, 90, 96, (byte) 0x80, 60, 0, 0, (byte) 0xFF, 0x2F, 0};

            Path directSp = base.resolve("direct.sp");
            Files.write(directSp, concat(new byte[17], melody, new byte[9]));
            List<EmbeddedTrackScanner.FoundTrack> direct = scanner.scan(directSp);
            eq("SP direct MLD count", 1, direct.size());
            bytes("SP direct MLD bytes", melody, direct.get(0).copyData());

            byte[] embeddedZip = zip("resources/music.payload", melody, false);
            Path zippedSp = base.resolve("zipped.sp");
            Files.write(zippedSp, concat(new byte[31], embeddedZip, new byte[7]));
            List<EmbeddedTrackScanner.FoundTrack> zipped = scanner.scan(zippedSp);
            eq("embedded ZIP MLD count", 1, zipped.size());
            bytes("embedded ZIP MLD bytes", melody, zipped.get(0).copyData());
            Path staged = scanner.stageForPlayback(zipped.get(0));
            try {
                bytes("staged MLD bytes", melody, Files.readAllBytes(staged));
                eq("staged MLD uses the shared loader", "Workflow Song", new TrackWorkflow().load(staged).title);

                Path midiJar = base.resolve("game.jar");
                Files.write(midiJar, zip("sound/Stage 1.mid", midi, false));
                List<EmbeddedTrackScanner.FoundTrack> midiTracks = scanner.scan(midiJar);
                eq("MIDI in a JAR count", 1, midiTracks.size());
                eq("MIDI gets its member name", "Stage 1", midiTracks.get(0).fallbackTitle);
                Path stagedMidi = scanner.stageForPlayback(midiTracks.get(0));
                bytes("MIDI staging keeps the original bytes", midi, Files.readAllBytes(stagedMidi));
                TrackWorkflow workflow = new TrackWorkflow();
                ApplicationTrack midiTrack = workflow.load(stagedMidi);
                yes("staged MIDI can play", midiTrack.isStandardMidi() && workflow.preparePlayback(midiTrack).hasMidi());
                eq("staged MIDI duration", 500L, midiTrack.durationMillis);
            } finally {
                deleteTree(staged.getParent());
            }

            byte[] innerZip = zip("deep/曲名.mld", melody, false, Charset.forName("windows-31j"));
            byte[] outerZip = zip("opaque/音樂.dat", innerZip, false);
            Path nestedJar = base.resolve("nested.jar");
            Files.write(nestedJar, outerZip);
            List<EmbeddedTrackScanner.FoundTrack> nested = scanner.scan(nestedJar);
            eq("nested ZIP MLD count", 1, nested.size());
            bytes("nested ZIP MLD bytes", melody, nested.get(0).copyData());
            eq("legacy ZIP member title", "曲名", nested.get(0).fallbackTitle);

            Path gzipSp = base.resolve("gzip.sp");
            Files.write(gzipSp, concat(new byte[13], gzip(melody), new byte[5]));
            List<EmbeddedTrackScanner.FoundTrack> gzip = scanner.scan(gzipSp);
            eq("embedded GZIP MLD count", 1, gzip.size());
            bytes("embedded GZIP MLD bytes", melody, gzip.get(0).copyData());

            Path concatenated = base.resolve("blocks.sp");
            Files.write(concatenated, concat(new byte[3], melody, new byte[4], audio, new byte[2], midi));
            List<EmbeddedTrackScanner.FoundTrack> blocks = scanner.scan(concatenated);
            eq("concatenated track count", 3, blocks.size());
            bytes("concatenated first MLD", melody, blocks.get(0).copyData());
            bytes("concatenated second MLD", audio, blocks.get(1).copyData());
            bytes("raw MIDI in SP ends at its track boundary", midi, blocks.get(2).copyData());

            Path storedJar = base.resolve("stored.jar");
            Files.write(storedJar, zip("stored/no-extension", melody, true));
            List<EmbeddedTrackScanner.FoundTrack> stored = scanner.scan(storedJar);
            eq("stored ZIP no duplicate", 1, stored.size());

            Path noise = base.resolve("noise.bin");
            Files.write(noise, new byte[] {
                    'm', 'e', 'l', 'o', 0x7f, 0x7f, 0x7f, 0x7f,
                    'P', 'K', 0x03, 0x04, 0x00, 0x00,
                    0x1f, (byte) 0x8b, 0x08, (byte) 0xe0
            });
            eq("invalid signatures rejected", 0, scanner.scan(noise).size());
        } finally {
            deleteTree(base);
        }
    }

    private static byte[] zip(String name, byte[] payload, boolean stored) throws Exception {
        return zip(name, payload, stored, StandardCharsets.UTF_8);
    }

    private static byte[] zip(String name, byte[] payload, boolean stored, Charset charset) throws Exception {
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        ZipOutputStream zip = new ZipOutputStream(bytes, charset);
        ZipEntry entry = new ZipEntry(name);
        if (stored) {
            CRC32 crc = new CRC32();
            crc.update(payload);
            entry.setMethod(ZipEntry.STORED);
            entry.setSize(payload.length);
            entry.setCompressedSize(payload.length);
            entry.setCrc(crc.getValue());
        }
        zip.putNextEntry(entry);
        zip.write(payload);
        zip.closeEntry();
        zip.close();
        return bytes.toByteArray();
    }

    private static byte[] gzip(byte[] payload) throws Exception {
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        GZIPOutputStream gzip = new GZIPOutputStream(bytes);
        gzip.write(payload);
        gzip.close();
        return bytes.toByteArray();
    }

    private static byte[] concat(byte[]... parts) throws IOException {
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        for (byte[] part : parts) {
            bytes.write(part);
        }
        return bytes.toByteArray();
    }

    private static void deleteTree(Path root) throws IOException {
        if (root == null || !Files.exists(root)) {
            return;
        }
        List<Path> paths = new java.util.ArrayList<Path>();
        try (java.util.stream.Stream<Path> stream = java.nio.file.Files.walk(root)) {
            stream.forEach(paths::add);
        }
        Collections.sort(paths, Collections.reverseOrder());
        for (Path path : paths) {
            Files.deleteIfExists(path);
        }
    }

    private static void auditSampledAudioDuration() throws Exception {
        Path input = Files.createTempFile("mld-audio-duration-", ".mld");
        try {
            Files.write(input, audioFixture());
            ApplicationTrack track = new TrackWorkflow().load(input);
            no("audio-only MIDI absent", track.hasMidi());
            yes("audio-only renderable", track.renderableAudio);
            long melodyDuration = Math.round(track.midi.durationMicros() / 1000.0);
            if (track.durationMillis <= melodyDuration) {
                fail(
                        "sampled-audio duration",
                        "expected PCM tail beyond melody duration " + melodyDuration
                                + ", got " + track.durationMillis);
            }
        } finally {
            Files.deleteIfExists(input);
        }
    }

    private static byte[] fixture() throws Exception {
        return fixture(new byte[] {
                0x00, 0x0A, 0x05,
                0x00, (byte) 0xFF, (byte) 0xDF, 0x00
        });
    }

    private static byte[] fixture(byte[] track) throws Exception {
        ByteArrayOutputStream chunks = new ByteArrayOutputStream();
        DataOutputStream out = new DataOutputStream(chunks);
        writeBe16Chunk(out, "titl", "Workflow Song".getBytes(StandardCharsets.US_ASCII));
        writeBe16Chunk(out, "vers", "0301".getBytes(StandardCharsets.US_ASCII));
        writeBe16Chunk(out, "copy", "Round10".getBytes(StandardCharsets.US_ASCII));
        writeBe32Chunk(out, "trac", track);
        out.flush();

        byte[] body = chunks.toByteArray();
        ByteArrayOutputStream fileBytes = new ByteArrayOutputStream();
        DataOutputStream file = new DataOutputStream(fileBytes);
        file.writeBytes("melo");
        file.writeInt(5 + body.length);
        file.writeShort(0);
        file.writeByte(1);
        file.writeByte(1);
        file.writeByte(1);
        file.write(body);
        file.flush();
        return fileBytes.toByteArray();
    }

    private static byte[] audioFixture() throws Exception {
        return fixture(new byte[] {
                0x00, (byte) 0xFF, (byte) 0xFF, 0x00, 0x0B,
                0x71, (byte) 0x84,
                0x00, 0x45, 0x00,
                0x00, 0x00, 0x00, 0x02,
                0x12, 0x34,
                0x00, (byte) 0xFF, (byte) 0xDF, 0x00
        });
    }

    private static void writeBe16Chunk(DataOutputStream out, String id, byte[] payload) throws Exception {
        out.writeBytes(id);
        out.writeShort(payload.length);
        out.write(payload);
    }

    private static void writeBe32Chunk(DataOutputStream out, String id, byte[] payload) throws Exception {
        out.writeBytes(id);
        out.writeInt(payload.length);
        out.write(payload);
    }

    private static void eq(String label, int expected, int actual) {
        if (expected != actual) fail(label, "expected " + expected + ", got " + actual);
    }

    private static void eq(String label, long expected, long actual) {
        if (expected != actual) fail(label, "expected " + expected + ", got " + actual);
    }

    private static void eq(String label, String expected, String actual) {
        if (expected == null ? actual != null : !expected.equals(actual)) {
            fail(label, "expected " + expected + ", got " + actual);
        }
    }

    private static void yes(String label, boolean value) {
        if (!value) fail(label, "expected true");
    }

    private static void no(String label, boolean value) {
        if (value) fail(label, "expected false");
    }

    private static void bytes(String label, byte[] expected, byte[] actual) {
        if (expected.length != actual.length) {
            fail(label, "length expected " + expected.length + ", got " + actual.length);
        }
        for (int i = 0; i < expected.length; i++) {
            if (expected[i] != actual[i]) {
                fail(label, "byte mismatch at " + i);
            }
        }
    }

    private static void fail(String label, String detail) {
        throw new AssertionError(label + ": " + detail);
    }
}
