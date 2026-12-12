package main;

import java.io.BufferedInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Collections;
import java.util.List;

import audio.AudioPlaybackSource;
import audio.AudioRenderer;
import midi.MidiPlan;
import midi.StandardMidiFile;
import mld.compile.MldCompilation;
import mld.compile.MldCompiler;
import mld.decode.DecodedTrack;
import mld.format.MldFormatException;
import playback.PlaybackContent;

/** Shared application workflow used by CLI and Swing composition layers. */
final class TrackWorkflow {
    private final MldCompiler compiler = new MldCompiler();
    private final AudioRenderer audioRenderer = new AudioRenderer();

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
                return new LoadResult(track, Collections.<DecodedTrack>emptyList());
            }
        }
        MldCompilation compilation = compiler.compile(normalizedPath);
        MidiPlan midi = compilation.getMidiPlan();
        boolean renderableAudio = audioRenderer.hasPlayableAudio(compilation.getNativeProgram());
        long durationMillis = Math.round(midi.durationMicros() / 1000.0);
        if (renderableAudio) {
            durationMillis = Math.max(
                    durationMillis,
                    audioRenderer.estimateLinearDurationMillis(compilation.getNativeProgram()));
        }
        ApplicationTrack track = new ApplicationTrack(normalizedPath, compilation, durationMillis, renderableAudio);
        return new LoadResult(track, compilation.getDecodedTracks());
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
        AudioPlaybackSource pcm = track.renderableAudio
                ? audioRenderer.preparePlayback(track.program)
                : null;
        return new PlaybackContent(
                track.hasMidi() ? track.midi : null,
                pcm,
                track.program);
    }

    static final class LoadResult {
        final ApplicationTrack track;
        final List<DecodedTrack> decodedTracks;

        private LoadResult(ApplicationTrack track, List<DecodedTrack> decodedTracks) {
            this.track = track;
            this.decodedTracks = decodedTracks;
        }
    }
}
