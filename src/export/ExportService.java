package export;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

import javax.sound.midi.InvalidMidiDataException;
import javax.sound.midi.MidiSystem;
import javax.sound.midi.Sequence;

import audio.AudioRenderer;
import audio.PcmResampler;
import audio.StereoPcm;
import midi.MidiPlan;
import midi.MidiPlanSegmenter;
import midi.MidiSequenceEncoder;
import midi.StandardMidiFile;
import mld.compile.MldCompilation;
import mld.compile.MldCompiler;
import mld.semantic.NativeProgram;

/** Converts inputs and owns the output files created by an export. */
public final class ExportService {
    public static final String OUTPUT_DIRECTORY_NAME = "MFiExport";

    private final MldCompiler compiler = new MldCompiler();
    private final MidiSequenceEncoder midiEncoder = new MidiSequenceEncoder();
    private final MidiPlanSegmenter midiSegmenter = new MidiPlanSegmenter();
    private final AudioRenderer audioRenderer;
    private final WavEncoder wavEncoder = new WavEncoder();
    private final SampledMldEncoder sampledMldEncoder = new SampledMldEncoder();

    public ExportService() {
        this(new AudioRenderer());
    }

    public ExportService(AudioRenderer audioRenderer) {
        this.audioRenderer = audioRenderer;
    }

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
        Path outputDir = outputRoot(selectedDirectory, OUTPUT_DIRECTORY_NAME);
        Files.createDirectories(outputDir);
        return exportPreparedToRoot(program, midi, outputDir, fileStem(inputPath),
                mode == null ? ExportMode.AUTO : mode, new HashSet<String>());
    }

    /** Converts MIDI to MLD, or exports MLD melody with companion audio for Mix inputs. */
    public BatchArtifacts convertMelodies(
            List<Path> inputPaths,
            Path selectedDirectory,
            MelodyMldTarget target) throws IOException {
        return convertBatch(inputPaths, selectedDirectory,
                (input, root, usedStems, warnings) -> {
                    String stem = fileStem(input);
                    if (target == null) {
                        MldCompilation compilation = compiler.compile(input);
                        NativeProgram program = compilation.getNativeProgram();
                        MidiPlan midi = compilation.getMidiPlan();
                        boolean mixed = !midi.notes.isEmpty() && program.audio.hasSampleStarts();
                        ExportArtifacts artifacts = exportPreparedToRoot(program, midi, root, stem,
                                mixed ? ExportMode.AUTO : ExportMode.MIDI, usedStems);
                        if (mixed && artifacts.wavPath == null) {
                            warnings.add("The sampled audio could not be exported.");
                        }
                    } else {
                        MidiMelodyEncoder encoder = new MidiMelodyEncoder(target);
                        try (InputStream data = new BufferedInputStream(Files.newInputStream(input))) {
                            writeMld(root, stem, usedStems, encoder.encode(StandardMidiFile.readSequence(data), stem));
                        }
                        warnings.addAll(encoder.warnings());
                    }
                });
    }

    /** Exports the sampled playback timeline to WAV or to the specified MFi sampled profile. */
    public BatchArtifacts convertSamples(List<Path> inputPaths, Path selectedDirectory, int wavRate,
            SampledMldTarget target) throws IOException {
        if (target == null && wavRate <= 0) throw new IllegalArgumentException("Invalid WAV sample rate.");
        return convertBatch(inputPaths, selectedDirectory,
                (input, root, usedStems, warnings) -> {
                    String stem = fileStem(input);
                    MldCompilation compilation = compiler.compile(input);
                    NativeProgram program = compilation.getNativeProgram();
                    if (!audioRenderer.hasRenderableSampledAudio(program)) {
                        throw new IllegalArgumentException("No renderable sampled audio.");
                    }
                    StereoPcm pcm = audioRenderer.renderSampled(program, target == null ? wavRate : target.sampleRate);
                    if (target == null) {
                        String unique = uniqueStem(stem, root, usedStems, Collections.singletonList(".wav"));
                        writeWav(pcm, root.resolve(unique + ".wav"));
                    } else {
                        String title = compilation.getDocument().lastInfoText("titl");
                        if (title == null || title.trim().isEmpty()) title = stem;
                        writeMld(root, stem, usedStems, sampledMldEncoder.encode(pcm, target, title));
                    }
                    if (!compilation.getMidiPlan().notes.isEmpty()) {
                        warnings.add("Only the sampled playback was exported.");
                    }
                });
    }

    public BatchArtifacts convertWavToMld(List<Path> inputPaths, Path selectedDirectory, SampledMldTarget target)
            throws IOException {
        if (target == null) throw new IllegalArgumentException("An MFi sample profile is required.");
        WavDecoder decoder = new WavDecoder();
        return convertBatch(inputPaths, selectedDirectory, (input, root, usedStems, warnings) -> {
            String stem = fileStem(input);
            StereoPcm pcm = PcmResampler.resampleStereo(decoder.read(input), target.sampleRate);
            writeMld(root, stem, usedStems, sampledMldEncoder.encode(pcm, target, stem));
        });
    }

    /** Saves the original bytes of each selected track. A null name keeps the source file name. */
    public BatchArtifacts copyOriginals(Map<Path, String> inputs, Path selectedDirectory, String folder) throws IOException {
        Path outputDir = outputRoot(selectedDirectory, folder);
        return writeBatch(inputs.keySet(), outputDir, (input, root, stems, warnings) -> {
            String fileName = input.getFileName().toString();
            int dot = fileName.lastIndexOf('.');
            String extension = dot >= 0 ? fileName.substring(dot) : "";
            if (!".mld".equalsIgnoreCase(extension) && !".mfi".equalsIgnoreCase(extension)
                    && !".mid".equalsIgnoreCase(extension) && !".midi".equalsIgnoreCase(extension)) {
                throw new IllegalArgumentException("Source is not an MLD or MIDI file.");
            }
            String name = inputs.get(input);
            String stem = name != null ? safeMldStem(name) : dot == 0 ? "Track" : fileName.substring(0, dot);
            String unique = uniqueStem(stem, root, stems, Collections.singletonList(extension));
            writeNewFile(root.resolve(unique + extension), output -> Files.copy(input, output));
        });
    }

    private static String safeMldStem(String title) {
        String name = title.trim().replaceAll("[\\\\/:*?\"<>|\\p{Cntrl}]", "_");
        int length = Math.min(60, name.codePointCount(0, name.length()));
        name = name.substring(0, name.offsetByCodePoints(0, length)).replaceFirst("[. ]+$", "");
        if (name.isEmpty()) return "Track";
        if (name.matches("(?i)(?:CON|PRN|AUX|NUL|COM[1-9]|LPT[1-9])(?:\\..*)?")) return "_" + name;
        return name;
    }

    private BatchArtifacts convertBatch(List<Path> inputPaths, Path selectedDirectory,
            BatchConversion conversion) throws IOException {
        List<Path> paths = inputPaths == null ? Collections.<Path>emptyList() : inputPaths;
        return writeBatch(paths, outputRoot(selectedDirectory, "Conv"), conversion);
    }

    private BatchArtifacts writeBatch(Iterable<Path> inputPaths, Path outputDir, BatchConversion conversion)
            throws IOException {
        Files.createDirectories(outputDir);
        List<String> failures = new ArrayList<String>();
        List<String> warnings = new ArrayList<String>();
        Set<String> usedStems = new HashSet<String>();
        int exportedCount = 0;

        for (Path inputPath : inputPaths) {
            if (inputPath == null || inputPath.getFileName() == null) {
                failures.add("(invalid path)");
                continue;
            }
            try {
                List<String> adjustments = new ArrayList<String>();
                conversion.convert(inputPath, outputDir, usedStems, adjustments);
                for (String warning : adjustments) {
                    warnings.add(inputPath.getFileName() + ": " + warning);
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
            String baseStem,
            ExportMode mode,
            Set<String> usedStems) throws IOException, InvalidMidiDataException {
        boolean writeWav = mode != ExportMode.MIDI && audioRenderer.hasRenderableAudio(program);
        boolean hasMidi = !midi.notes.isEmpty();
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

        boolean splitLoopMidi = writeMidi && midi.hasLoopRange();
        String wavExtension = hasMidi && !audioRenderer.synthesizesMelody() ? ".sfx.wav" : ".wav";
        List<String> extensions = new ArrayList<String>();
        if (writeMidi) {
            extensions.add("");
            extensions.add(".mid");
        }
        if (writeWav && !splitLoopMidi) extensions.add(wavExtension);
        String stem = uniqueStem(baseStem, outputDir, usedStems, extensions);
        Path artifactDir = splitLoopMidi ? Files.createDirectory(outputDir.resolve(stem)) : outputDir;

        Path midiPath = null;
        Path introMidiPath = null;
        Path loopMidiPath = null;
        Path wavPath = null;
        List<Path> created = new ArrayList<Path>();
        try {
            if (writeMidi) {
                midiPath = artifactDir.resolve(stem + ".mid");
                writeMidi(midi, midiPath, "Full");
                created.add(midiPath);

                if (splitLoopMidi) {
                    long loopStart = midi.loopInfo.loopStartMidiTick;
                    long loopEnd = midi.loopInfo.loopEndMidiTick;
                    MidiPlan intro = midiSegmenter.slice(midi, 0L, loopStart, false);
                    MidiPlan loop = midiSegmenter.slice(midi, loopStart, loopEnd, true);

                    introMidiPath = artifactDir.resolve(stem + ".intro.mid");
                    writeMidi(intro, introMidiPath, "Intro");
                    created.add(introMidiPath);

                    loopMidiPath = artifactDir.resolve(stem + ".loop.mid");
                    writeMidi(loop, loopMidiPath, "Loop");
                    created.add(loopMidiPath);
                }
            }
            if (writeWav) {
                wavPath = artifactDir.resolve(stem + wavExtension);
                writeWav(audioRenderer.render(program), wavPath);
                created.add(wavPath);
            }
            return new ExportArtifacts(midiPath, introMidiPath, loopMidiPath, wavPath);
        } catch (IOException | InvalidMidiDataException | RuntimeException e) {
            for (Path path : created) {
                deleteFailedOutput(path, e);
            }
            if (splitLoopMidi) deleteFailedOutput(artifactDir, e);
            throw e;
        }
    }

    private static Path outputRoot(Path selectedDirectory, String folder) {
        if (selectedDirectory == null) {
            throw new IllegalArgumentException("Export directory is required.");
        }
        return selectedDirectory.toAbsolutePath().normalize().resolve(folder);
    }

    private void writeMidi(MidiPlan midi, Path path, String segmentName)
            throws IOException, InvalidMidiDataException {
        Sequence sequence = midiEncoder.encode(midi, MidiSequenceEncoder.TrackNames.exportSegment(segmentName));
        writeNewFile(path, output -> MidiSystem.write(sequence, 1, output));
    }

    private void writeWav(StereoPcm pcm, Path path) throws IOException {
        writeNewFile(path, output -> wavEncoder.write(pcm, output));
    }

    private static void writeMld(Path root, String baseStem, Set<String> usedStems, byte[] data) throws IOException {
        String stem = uniqueStem(baseStem, root, usedStems, Collections.singletonList(".mld"));
        writeNewFile(root.resolve(stem + ".mld"), output -> output.write(data));
    }

    private static void writeNewFile(Path path, OutputWriter writer) throws IOException {
        boolean created = false;
        try (OutputStream output = new BufferedOutputStream(Files.newOutputStream(path, StandardOpenOption.CREATE_NEW))) {
            created = true;
            writer.write(output);
        } catch (IOException | RuntimeException e) {
            if (created) deleteFailedOutput(path, e);
            throw e;
        }
    }

    private static void deleteFailedOutput(Path path, Exception failure) {
        try {
            Files.deleteIfExists(path);
        } catch (IOException cleanupFailure) {
            failure.addSuppressed(cleanupFailure);
        }
    }

    private static String uniqueStem(String baseStem, Path outputDir, Set<String> usedStems,
            List<String> extensions) {
        String stem = baseStem;
        int suffix = 2;
        while (usedStems.contains(stem.toLowerCase(Locale.ROOT))
                || outputExists(outputDir, stem, extensions)) {
            stem = baseStem + " (" + suffix++ + ")";
        }
        usedStems.add(stem.toLowerCase(Locale.ROOT));
        return stem;
    }

    private static boolean outputExists(Path outputDir, String stem, List<String> extensions) {
        for (String extension : extensions) {
            if (Files.exists(outputDir.resolve(stem + extension), LinkOption.NOFOLLOW_LINKS)) return true;
        }
        return false;
    }

    private interface OutputWriter {
        void write(OutputStream output) throws IOException;
    }

    private interface BatchConversion {
        void convert(Path input, Path outputDir, Set<String> usedStems, List<String> warnings)
                throws IOException, InvalidMidiDataException;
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
