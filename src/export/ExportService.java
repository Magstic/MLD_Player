package export;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

import javax.sound.midi.InvalidMidiDataException;
import javax.sound.midi.MidiSystem;

import audio.AudioRenderer;
import audio.StereoPcm;
import midi.MidiPlan;
import midi.MidiPlanSegmenter;
import midi.MidiSequenceEncoder;
import mld.compile.MldCompilation;
import mld.compile.MldCompiler;
import mld.semantic.NativeProgram;

/** User-facing melody conversion and PCM export. */
public final class ExportService {
    public static final String OUTPUT_DIRECTORY_NAME = "MFiExport";

    private final MldCompiler compiler = new MldCompiler();
    private final MidiSequenceEncoder midiEncoder = new MidiSequenceEncoder();
    private final MidiPlanSegmenter midiSegmenter = new MidiPlanSegmenter();
    private final AudioRenderer audioRenderer = new AudioRenderer();
    private final WavEncoder wavEncoder = new WavEncoder();

    public ExportArtifacts exportPrepared(
            NativeProgram program,
            MidiPlan midi,
            Path inputPath,
            Path selectedDirectory,
            ExportMode mode) throws IOException, InvalidMidiDataException {
        if (program == null || midi == null) {
            throw new IllegalArgumentException("Compiled native/MIDI representations are required.");
        }
        if (inputPath == null || inputPath.getFileName() == null) {
            throw new IllegalArgumentException("Input path is required.");
        }
        Path outputDir = exportRoot(selectedDirectory);
        Files.createDirectories(outputDir);
        return exportPreparedToRoot(program, midi, outputDir, fileStem(inputPath), normalizedMode(mode));
    }

    /** Converts MIDI to the selected MFi version, or MLD to MIDI when the version is null. */
    public BatchArtifacts convertMelodies(
            List<Path> inputPaths,
            Path selectedDirectory,
            MfiVersion version) throws IOException {
        Path outputDir = outputRoot(selectedDirectory, "Conv");
        Files.createDirectories(outputDir);
        List<String> failures = new ArrayList<String>();
        List<String> warnings = new ArrayList<String>();
        Set<String> usedStems = new HashSet<String>();
        boolean toMidi = version == null;
        int exportedCount = 0;

        List<Path> paths = inputPaths == null ? Collections.<Path>emptyList() : inputPaths;
        for (Path inputPath : paths) {
            if (inputPath == null || inputPath.getFileName() == null) {
                failures.add("(invalid path)");
                continue;
            }
            String stem = uniqueStem(fileStem(inputPath), outputDir, usedStems, toMidi);
            try {
                if (toMidi) {
                    MldCompilation compilation = compiler.compile(inputPath);
                    exportPreparedToRoot(compilation.getNativeProgram(), compilation.getMidiPlan(),
                            outputDir, stem, ExportMode.MIDI);
                } else {
                    MidiMelodyEncoder encoder = new MidiMelodyEncoder(version);
                    byte[] melody = encoder.encode(MidiSystem.getSequence(inputPath.toFile()));
                    writeMelody(outputDir.resolve(stem + ".mld"), melody);
                    for (String warning : encoder.warnings()) {
                        warnings.add(inputPath.getFileName() + ": " + warning);
                    }
                }
                exportedCount++;
            } catch (IOException | InvalidMidiDataException | IllegalArgumentException e) {
                String message = e.getMessage();
                failures.add(inputPath.getFileName() + ": "
                        + (message == null || message.trim().isEmpty()
                                ? e.getClass().getSimpleName()
                                : message));
            }
        }
        return new BatchArtifacts(outputDir, exportedCount, failures, warnings);
    }

    private ExportArtifacts exportPreparedToRoot(
            NativeProgram program,
            MidiPlan midi,
            Path outputDir,
            String stem,
            ExportMode mode) throws IOException, InvalidMidiDataException {
        boolean writeWav = mode != ExportMode.MIDI && audioRenderer.hasRenderableAudio(program);
        boolean hasMidi = hasExportableMidi(midi);
        boolean writeMidi = mode != ExportMode.WAV && hasMidi;

        if (mode == ExportMode.MIDI && !hasMidi) {
            throw new IllegalArgumentException("no renderable melody");
        }
        if (mode == ExportMode.WAV && !writeWav) {
            throw new IllegalArgumentException("no renderable PCM audio");
        }
        if (mode == ExportMode.AUTO && !writeMidi && !writeWav) {
            throw new IllegalArgumentException("no renderable melody or PCM audio");
        }

        boolean splitLoopMidi = writeMidi && hasExportableLoop(midi);
        Path artifactDir = splitLoopMidi ? outputDir.resolve(stem) : outputDir;
        boolean artifactDirCreated = splitLoopMidi && !Files.exists(artifactDir);

        Path midiPath = null;
        Path introMidiPath = null;
        Path loopMidiPath = null;
        Path wavPath = null;
        List<Path> created = new ArrayList<Path>();
        try {
            if (splitLoopMidi) {
                Files.createDirectories(artifactDir);
            }
            if (writeMidi) {
                midiPath = artifactDir.resolve(stem + ".mid");
                created.add(midiPath);
                writeMidi(midi, midiPath, "Full");

                if (splitLoopMidi) {
                    long loopStart = midi.loopInfo.loopStartMidiTick;
                    long loopEnd = midi.loopInfo.loopEndMidiTick;
                    MidiPlan intro = midiSegmenter.slice(midi, 0L, loopStart, false);
                    MidiPlan loop = midiSegmenter.slice(midi, loopStart, loopEnd, true);

                    introMidiPath = artifactDir.resolve(stem + ".intro.mid");
                    created.add(introMidiPath);
                    writeMidi(intro, introMidiPath, "Intro");

                    loopMidiPath = artifactDir.resolve(stem + ".loop.mid");
                    created.add(loopMidiPath);
                    writeMidi(loop, loopMidiPath, "Loop");
                }
            }
            if (writeWav) {
                wavPath = artifactDir.resolve(stem + (hasMidi ? ".sfx.wav" : ".wav"));
                created.add(wavPath);
                StereoPcm pcm = audioRenderer.render(program);
                wavEncoder.write(pcm, wavPath);
            }
            return new ExportArtifacts(midiPath, introMidiPath, loopMidiPath, wavPath);
        } catch (IOException | InvalidMidiDataException | RuntimeException e) {
            for (Path path : created) {
                try {
                    Files.deleteIfExists(path);
                } catch (IOException cleanupFailure) {
                    e.addSuppressed(cleanupFailure);
                }
            }
            if (artifactDirCreated) {
                try {
                    Files.deleteIfExists(artifactDir);
                } catch (IOException cleanupFailure) {
                    e.addSuppressed(cleanupFailure);
                }
            }
            throw e;
        }
    }

    private static Path exportRoot(Path selectedDirectory) {
        return outputRoot(selectedDirectory, OUTPUT_DIRECTORY_NAME);
    }

    private static Path outputRoot(Path selectedDirectory, String folder) {
        if (selectedDirectory == null) {
            throw new IllegalArgumentException("Export directory is required.");
        }
        return selectedDirectory.toAbsolutePath().normalize().resolve(folder);
    }

    private static ExportMode normalizedMode(ExportMode mode) {
        return mode == null ? ExportMode.AUTO : mode;
    }

    private static boolean hasExportableMidi(MidiPlan midi) {
        return midi != null && !midi.notes.isEmpty();
    }

    private static boolean hasExportableLoop(MidiPlan midi) {
        return midi != null
                && midi.loopInfo != null
                && midi.loopInfo.hasLoop
                && midi.loopInfo.loopStartMidiTick >= 0L
                && midi.loopInfo.loopEndMidiTick > midi.loopInfo.loopStartMidiTick;
    }

    private void writeMidi(MidiPlan midi, Path path, String segmentName)
            throws IOException, InvalidMidiDataException {
        MidiSystem.write(midiEncoder.encode(
                midi,
                MidiSequenceEncoder.TrackNames.exportSegment(segmentName)), 1, path.toFile());
    }

    private static void writeMelody(Path path, byte[] melody) throws IOException {
        boolean created = false;
        try (OutputStream output = Files.newOutputStream(path, StandardOpenOption.CREATE_NEW)) {
            created = true;
            output.write(melody);
        } catch (IOException e) {
            if (created) {
                try {
                    Files.deleteIfExists(path);
                } catch (IOException cleanupFailure) {
                    e.addSuppressed(cleanupFailure);
                }
            }
            throw e;
        }
    }

    private static String uniqueStem(String baseStem, Path outputDir, Set<String> usedStems, boolean toMidi) {
        String stem = baseStem;
        int suffix = 2;
        while (usedStems.contains(stem.toLowerCase(Locale.ROOT))
                || Files.exists(outputDir.resolve(stem + (toMidi ? ".mid" : ".mld")))
                || (toMidi && Files.exists(outputDir.resolve(stem)))) {
            stem = baseStem + " (" + suffix++ + ")";
        }
        usedStems.add(stem.toLowerCase(Locale.ROOT));
        return stem;
    }

    private static String fileStem(Path inputPath) {
        String fileName = inputPath.getFileName().toString();
        int dot = fileName.lastIndexOf('.');
        return dot > 0 ? fileName.substring(0, dot) : fileName;
    }

    public static final class ExportArtifacts {
        public final Path midiPath;
        public final Path introMidiPath;
        public final Path loopMidiPath;
        public final Path wavPath;

        ExportArtifacts(Path midiPath, Path introMidiPath, Path loopMidiPath, Path wavPath) {
            this.midiPath = midiPath;
            this.introMidiPath = introMidiPath;
            this.loopMidiPath = loopMidiPath;
            this.wavPath = wavPath;
        }
    }

    public static final class BatchArtifacts {
        public final Path outputDir;
        public final int exportedCount;
        public final List<String> failures;
        public final List<String> warnings;

        BatchArtifacts(Path outputDir, int exportedCount, List<String> failures, List<String> warnings) {
            this.outputDir = outputDir;
            this.exportedCount = exportedCount;
            this.failures = Collections.unmodifiableList(new ArrayList<String>(failures));
            this.warnings = Collections.unmodifiableList(new ArrayList<String>(warnings));
        }
    }
}
