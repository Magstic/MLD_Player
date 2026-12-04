package main;

import java.io.IOException;
import java.nio.file.Path;

import audio.AudioPlaybackSource;
import audio.AudioRenderer;
import midi.MidiPlan;
import mld.compile.MldCompilation;
import mld.compile.MldCompiler;
import mld.format.MldFormatException;
import mld.format.TopLevelChunk;
import mld.semantic.NativeProgram;
import playback.PlaybackContent;

/** Shared application workflow used by CLI and Swing composition layers. */
final class MldApplicationWorkflow {
    private final MldCompiler compiler = new MldCompiler();
    private final AudioRenderer audioRenderer = new AudioRenderer();

    ApplicationTrack load(Path inputPath) throws IOException {
        if (inputPath == null) {
            throw new IllegalArgumentException("Input path is required.");
        }
        Path normalizedPath = inputPath.toAbsolutePath().normalize();
        MldCompilation compilation = compiler.compile(normalizedPath);
        MidiPlan midi = compilation.getMidiPlan();
        boolean renderableAudio = audioRenderer.hasPlayableAudio(compilation.getNativeProgram());
        long durationMillis = Math.round(midi.durationMicros() / 1000.0);
        if (renderableAudio) {
            durationMillis = Math.max(
                    durationMillis,
                    audioRenderer.estimateLinearDurationMillis(compilation.getNativeProgram()));
        }
        TopLevelChunk version = compilation.getDocument().firstTopLevelChunk("vers");
        return new ApplicationTrack(
                normalizedPath,
                compilation.getDocument().tracks.size(),
                compilation.getDecodedTracks(),
                compilation.getNativeProgram(),
                midi,
                cleanInfoText(compilation.getDocument().lastInfoText("titl")),
                cleanInfoText(compilation.getDocument().lastInfoText("copy")),
                compilation.getDocument().mfiGeneration(),
                cleanInfoText(version == null ? null : version.decodedText),
                contentTag(compilation.getNativeProgram()),
                durationMillis,
                renderableAudio);
    }

    static boolean isMalformedInput(Throwable failure) {
        return failure instanceof MldFormatException;
    }

    private static String contentTag(NativeProgram program) {
        boolean melody = !program.melody.noteActions.isEmpty();
        if (program.audio.hasSampleStarts()) {
            return melody ? "Mix" : "Samp";
        }
        return melody ? "Melo" : "";
    }

    PlaybackContent preparePlayback(ApplicationTrack track) {
        if (track == null) {
            throw new IllegalArgumentException("Loaded track is required.");
        }
        AudioPlaybackSource pcm = track.renderableAudio
                ? audioRenderer.preparePlayback(track.program)
                : null;
        return new PlaybackContent(
                track.hasMidi() ? track.midi : null,
                pcm,
                track.program);
    }

    private static String cleanInfoText(String value) {
        if (value == null) {
            return "";
        }
        int nul = value.indexOf('\0');
        String cleaned = nul >= 0 ? value.substring(0, nul) : value;
        return cleaned.trim();
    }
}
