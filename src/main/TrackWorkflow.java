package main;

import java.io.BufferedInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;

import audio.AudioPlaybackSource;
import audio.AudioRenderer;
import midi.MidiPlan;
import midi.StandardMidiFile;
import mld.compile.MldCompilation;
import mld.compile.MldCompiler;
import mld.format.MldFormatException;
import mld.semantic.NativeProgram;
import playback.PlaybackContent;

/** Shared application workflow used by CLI and Swing composition layers. */
final class TrackWorkflow {
    private final MldCompiler compiler = new MldCompiler();
    private final AudioRenderer audioRenderer;

    TrackWorkflow() {
        this(new AudioRenderer());
    }

    TrackWorkflow(AudioRenderer audioRenderer) {
        this.audioRenderer = audioRenderer;
    }

    boolean synthesizesMelody() {
        return audioRenderer.synthesizesMelody();
    }

    ApplicationTrack load(Path inputPath) throws IOException {
        return loadWithEvents(inputPath).track;
    }

    /** Only CLI analysis needs the decoded events after compilation. */
    LoadResult loadWithEvents(Path inputPath) throws IOException {
        if (inputPath == null) {
            throw new IllegalArgumentException("Input path is required.");
        }
        Path normalizedPath = inputPath.toAbsolutePath().normalize();
        if (normalizedPath.getFileName() != null && ApplicationTrack.isMidiFileName(normalizedPath.getFileName().toString())) {
            try (InputStream input = new BufferedInputStream(Files.newInputStream(normalizedPath))) {
                ApplicationTrack track = new ApplicationTrack(normalizedPath, StandardMidiFile.read(input));
                return new LoadResult(track, null);
            }
        }
        MldCompilation compilation = compiler.compile(normalizedPath);
        NativeProgram program = compilation.getNativeProgram();
        MidiPlan midi = audioRenderer.synthesizesMelody() ? null : compilation.getMidiPlan();
        boolean renderableAudio = audioRenderer.hasPlayableAudio(program);
        long durationMillis = midi == null ? 0L : Math.round(midi.durationMicros() / 1000.0);
        if (renderableAudio) {
            durationMillis = Math.max(durationMillis, audioRenderer.estimateLinearDurationMillis(program));
        }
        ApplicationTrack track = new ApplicationTrack(normalizedPath, compilation, midi, durationMillis, renderableAudio);
        return new LoadResult(track, compilation);
    }

    static boolean isMalformedInput(Throwable failure) {
        return failure instanceof MldFormatException || failure instanceof StandardMidiFile.FormatException
                || failure instanceof EOFException;
    }

    PlaybackContent preparePlayback(ApplicationTrack track) {
        if (track == null) {
            throw new IllegalArgumentException("Loaded track is required.");
        }
        if (track.standardMidi != null) return new PlaybackContent(track.standardMidi);
        AudioPlaybackSource pcm = track.renderableAudio ? audioRenderer.preparePlayback(track.program) : null;
        return new PlaybackContent(
                track.hasMidi() ? track.midi : null,
                pcm,
                track.program);
    }

    static final class LoadResult {
        final ApplicationTrack track;
        final MldCompilation compilation;

        private LoadResult(ApplicationTrack track, MldCompilation compilation) {
            this.track = track;
            this.compilation = compilation;
        }
    }
}
