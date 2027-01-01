package main;

import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import audio.AudioRenderer;
import export.ExportMode;
import export.ExportService;
import mld.semantic.Diagnostic;
import mld.semantic.MelodyProgram;
import mld.semantic.NativeProgram;
import midi.MidiPlan;
import normalize.MdNormalizationResult;
import normalize.MdNormalizer;
import playback.PlaybackContent;
import playback.PlaybackSession;

public final class Cli {
    private static final String BOX_BORDER = "************************************************************";
    private static final String SECTION_DIVIDER = "------------------------------------------------------------";

    public static void main(String[] args) throws Exception {
        Arguments arguments = Arguments.parse(args);
        if (arguments.showHelp) {
            printUsage();
            return;
        }
        if (arguments.inputPath == null) {
            printUsage();
            System.exit(2);
            return;
        }

        new Cli().run(arguments);
    }

    private void run(Arguments arguments) throws Exception {
        Path inputPath = arguments.inputPath.toAbsolutePath().normalize();
        Path outputDir = arguments.outputDir != null ? arguments.outputDir.toAbsolutePath().normalize() : null;
        AudioRenderer renderer = arguments.renderer();
        TrackWorkflow workflow = new TrackWorkflow(renderer);
        TrackWorkflow.LoadResult loaded = workflow.loadWithEvents(inputPath);
        ApplicationTrack track = loaded.track;

        if (renderer.synthesizesMelody() && track.isStandardMidi()) {
            throw new IllegalArgumentException("Native synthesis requires MLD input.");
        }
        if (outputDir != null) {
            ExportService exporter = new ExportService(renderer);
            if (track.isStandardMidi()) {
                ExportService.BatchArtifacts result = exporter.copyOriginals(
                        Collections.singletonMap(inputPath, null), outputDir, ExportService.OUTPUT_DIRECTORY_NAME);
                if (!result.failures.isEmpty()) throw new IOException(String.join("\n", result.failures));
            } else {
                exporter.exportPrepared(track.program, loaded.compilation.getMidiPlan(),
                        inputPath, outputDir, ExportMode.AUTO);
            }
        }

        MdNormalizationResult md = track.isStandardMidi() ? null
                : new MdNormalizer().normalize(loaded.compilation.getDecodedTracks());
        List<String> combinedWarnings = md == null ? Collections.<String>emptyList()
                : collectWarnings(track.program, track.midi, md);
        System.out.print(renderSummary(track, md));

        if (arguments.rohmSet != null) {
            System.out.println("ROHM sound set: " + arguments.rohmSet);
        } else if (arguments.fuetrek) {
            System.out.println("Sound set: Fuetrek");
        }
        play(workflow, track, resolvePlaybackLoopCount(arguments));

        if (!combinedWarnings.isEmpty()) {
            System.out.print(renderWarnings(combinedWarnings));
        }
    }

    private static void play(TrackWorkflow workflow, ApplicationTrack track, int loopCount) throws Exception {
        if (workflow == null || track == null) {
            throw new IllegalArgumentException("Playback workflow and track are required.");
        }
        if (!track.isPlayable()) {
            System.out.println("Playback mode: unavailable (no renderable melody or sampled audio)");
            System.out.println("Loop: n/a");
            System.out.println("Backend: n/a");
            System.out.println("Output: n/a");
            System.out.println(BOX_BORDER);
            return;
        }

        PlaybackContent content = workflow.preparePlayback(track);
        if (workflow.synthesizesMelody()) {
            int skipped = 0;
            for (MelodyProgram.NoteAction note : track.program.melody.noteActions) {
                if (!note.noteOn) continue;
                if (track.program.nativeLoop != null && note.rawTick > track.program.nativeLoop.initialEndRawTick()) break;
                if (!content.audio.rendersNote(note.order)) skipped++;
            }
            if (skipped > 0) System.out.println("Unsupported notes skipped in the initial pass: " + skipped);
        }
        new PlaybackSession().play(
                content,
                loopCount,
                new ConsolePlaybackMonitor(),
                null,
                null);
    }

    private static String renderSummary(ApplicationTrack track, MdNormalizationResult md) {
        NativeProgram program = track.program;
        MidiPlan midi = track.midi;
        StringBuilder builder = new StringBuilder();

        builder.append(BOX_BORDER).append(System.lineSeparator());
        builder.append("Title: ").append(track.title).append(System.lineSeparator());
        builder.append("Copyright: ").append(track.copyright).append(System.lineSeparator());
        builder.append(SECTION_DIVIDER).append(System.lineSeparator());
        builder.append("Tracks: ").append(track.trackCount).append(System.lineSeparator());
        if (track.isStandardMidi()) {
            builder.append("Format: ").append(track.versionDescription()).append(System.lineSeparator());
            builder.append("MIDI events: ").append(track.standardMidi.events.size()).append(System.lineSeparator());
            return builder.append(SECTION_DIVIDER).append(System.lineSeparator()).toString();
        }
        if (midi == null) {
            builder.append("Tempo points: ").append(program.timing.points.size()).append(System.lineSeparator());
            builder.append("Native notes: ").append(program.melody.notes.size()).append(System.lineSeparator());
            builder.append("Native controls: ").append(program.melody.controls.size()).append(System.lineSeparator());
        } else {
            builder.append("Tempo points: ").append(midi.tempoPoints.size()).append(System.lineSeparator());
            builder.append("Compiled notes: ").append(midi.notes.size()).append(System.lineSeparator());
            builder.append("Mapped controls: ").append(midi.mappedControls.size()).append(System.lineSeparator());
        }
        builder.append("Unknown events: ").append(md.unknownEvents.size()).append(System.lineSeparator());
        if (program.loop.hasNativeLoops()) {
            builder.append("Native DD loops: ")
                    .append(program.loop.activations.size())
                    .append(" activation(s), finite rewinds=")
                    .append(program.loop.finiteRewindCount);
            if (program.loop.hasInfiniteLoop()) {
                builder.append(", infinite cycle raw=")
                        .append(program.loop.infiniteRegion.loopStartRawTick)
                        .append(" -> ")
                        .append(program.loop.infiniteRegion.loopEndRawTick);
            }
            builder.append(System.lineSeparator());
        } else {
            builder.append("Native DD loops: no").append(System.lineSeparator());
        }
        builder.append(SECTION_DIVIDER).append(System.lineSeparator());
        return builder.toString();
    }

    static List<String> collectWarnings(NativeProgram program, MidiPlan midi, MdNormalizationResult md) {
        List<String> combinedWarnings = new ArrayList<String>();
        combinedWarnings.addAll(program.warnings);
        if (midi != null) combinedWarnings.addAll(midi.warnings);
        combinedWarnings.addAll(md.warnings);
        for (Diagnostic diagnostic : program.diagnostics) {
            if (diagnostic.severity == Diagnostic.Severity.INFO) {
                continue;
            }
            combinedWarnings.add("[" + diagnostic.code + "] " + diagnostic.message);
        }
        return combinedWarnings;
    }

    static String renderWarnings(List<String> combinedWarnings) {
        StringBuilder builder = new StringBuilder();
        builder.append("Warnings:").append(System.lineSeparator());
        for (String warning : combinedWarnings) {
            builder.append("  - ").append(warning).append(System.lineSeparator());
        }
        return builder.toString();
    }

    private static int resolvePlaybackLoopCount(Arguments arguments) {
        return arguments.loopSpecified ? arguments.loopCount : 0;
    }

    private static void printUsage() {
        System.out.println("Usage:");
        System.out.println("  java -jar mld-player.jar <file.mld|file.mid> [--fuetrek | --rohm <0-4>] [--output <dir>] [--loop [<n|infinite>]]");
        System.out.println("Launcher:");
        System.out.println("  java -jar mld-player.jar            open the Swing player");
        System.out.println("  java -jar mld-player.jar --gui      force the Swing player");
        System.out.println("Behavior:");
        System.out.println("  passing a file path starts CLI playback directly");
        System.out.println("  native finite DD loops execute their encoded repeat counts and continue");
        System.out.println("  native infinite DD loops remain infinite; --loop repeats completed tracks");
        System.out.println("Options:");
        System.out.println("  --fuetrek              use Fuetrek for MLD playback and WAV export");
        System.out.println("  --rohm <0-4>           select a ROHM sound set for MLD playback and WAV export");
        System.out.println("  --output <path>        optional parent directory for AUTO export into MFiExport");
        System.out.println("  --loop [<value>]       repeat the completed track; use without a value for infinite");
        System.out.println("  --help                 show this message");
    }

    private static final class Arguments {
        final Path inputPath;
        final Path outputDir;
        final int loopCount;
        final Integer rohmSet;
        final boolean fuetrek;
        final boolean loopSpecified;
        final boolean showHelp;

        Arguments(Path inputPath, Path outputDir, int loopCount,
                boolean loopSpecified, boolean showHelp, Integer rohmSet, boolean fuetrek) {
            this.inputPath = inputPath;
            this.outputDir = outputDir;
            this.loopCount = loopCount;
            if (fuetrek && rohmSet != null) {
                throw new IllegalArgumentException("Choose either --fuetrek or --rohm.");
            }
            this.rohmSet = rohmSet;
            this.fuetrek = fuetrek;
            this.loopSpecified = loopSpecified;
            this.showHelp = showHelp;
        }

        AudioRenderer renderer() {
            if (rohmSet != null) return AudioRenderer.rohm(rohmSet);
            return fuetrek ? AudioRenderer.fuetrek() : new AudioRenderer();
        }

        static Arguments parse(String[] args) {
            Path input = null;
            Path output = null;
            int loopCount = 0;
            Integer rohmSet = null;
            boolean fuetrek = false;
            boolean loopSpecified = false;
            boolean showHelp = false;

            for (int i = 0; i < args.length; i++) {
                String arg = args[i];
                if ("--help".equals(arg) || "-h".equals(arg)) {
                    showHelp = true;
                    continue;
                }
                if ("--output".equals(arg) && i + 1 < args.length) {
                    output = Paths.get(args[++i]);
                    continue;
                }
                if ("--fuetrek".equals(arg)) {
                    fuetrek = true;
                    continue;
                }
                if ("--rohm".equals(arg)) {
                    if (++i >= args.length || !args[i].matches("[0-4]")) {
                        throw new IllegalArgumentException("--rohm requires a sound set from 0 to 4.");
                    }
                    rohmSet = Integer.valueOf(args[i]);
                    continue;
                }
                if ("--loop".equals(arg)) {
                    loopSpecified = true;
                    if (i + 1 < args.length && !args[i + 1].startsWith("--")) {
                        loopCount = parseLoopCount(args[++i]);
                    } else {
                        loopCount = -1;
                    }
                    continue;
                }
                if (arg.startsWith("--")) {
                    throw new IllegalArgumentException("Unknown or incomplete argument: " + arg);
                }
                if (input == null) {
                    input = Paths.get(arg);
                    continue;
                }
                throw new IllegalArgumentException("Unknown or incomplete argument: " + arg);
            }

            return new Arguments(input, output, loopCount, loopSpecified, showHelp, rohmSet, fuetrek);
        }

        private static int parseLoopCount(String value) {
            if ("infinite".equalsIgnoreCase(value) || "inf".equalsIgnoreCase(value)) {
                return -1;
            }
            int parsed = Integer.parseInt(value);
            if (parsed < 0) {
                throw new IllegalArgumentException("Loop count must be >= 0 or 'infinite'.");
            }
            return parsed;
        }
    }
}
