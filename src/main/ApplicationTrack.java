package main;

import java.nio.file.Path;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Set;

import midi.MidiPlan;
import midi.StandardMidiFile;
import mld.compile.MldCompilation;
import mld.format.MldDocument;
import mld.format.TopLevelChunk;
import mld.semantic.AudioProgram;
import mld.semantic.NativeProgram;

/** Immutable application-facing representation of one loaded track. */
final class ApplicationTrack {
    final Path inputPath;
    final int trackCount;
    final NativeProgram program;
    final MidiPlan midi;
    final StandardMidiFile standardMidi;
    final String title;
    final String copyright;
    final String versionTag;
    final String versionHeader;
    final String contentTag;
    final long durationMillis;
    final boolean renderableAudio;

    ApplicationTrack(Path input, MldCompilation source, long durationMillis, boolean renderableAudio) {
        MldDocument document = source.getDocument();
        TopLevelChunk version = document.firstTopLevelChunk("vers");
        int generation = document.mfiGeneration();
        this.inputPath = input;
        this.trackCount = document.tracks.size();
        this.program = source.getNativeProgram();
        this.midi = source.getMidiPlan();
        this.standardMidi = null;
        this.title = cleanInfoText(document.lastInfoText("titl"));
        this.copyright = cleanInfoText(document.lastInfoText("copy"));
        this.versionTag = generation == 0 ? "" : "MFi" + generation;
        this.versionHeader = cleanInfoText(version == null ? null : version.decodedText);
        this.contentTag = contentTag(program);
        this.durationMillis = Math.max(0L, durationMillis);
        this.renderableAudio = renderableAudio;
    }

    ApplicationTrack(Path input, StandardMidiFile source) {
        this.inputPath = input;
        this.trackCount = source.trackCount;
        this.program = null;
        this.midi = null;
        this.standardMidi = source;
        this.title = source.title == null ? "" : source.title;
        this.copyright = source.copyright == null ? "" : source.copyright;
        this.versionTag = "MIDI";
        this.versionHeader = "";
        this.contentTag = "Melo";
        this.durationMillis = Math.max(0L, Math.round(source.durationMicros / 1000.0));
        this.renderableAudio = false;
    }

    private static String contentTag(NativeProgram program) {
        boolean melody = !program.melody.noteActions.isEmpty();
        if (program.audio.hasSampleStarts()) {
            return melody ? "Mix" : "Samp";
        }
        return melody ? "Melo" : "";
    }

    private static String cleanInfoText(String value) {
        if (value == null) {
            return "";
        }
        int nul = value.indexOf('\0');
        String cleaned = nul >= 0 ? value.substring(0, nul) : value;
        return cleaned.trim();
    }

    static boolean supportsFileName(String fileName) {
        String lower = fileName.toLowerCase(Locale.ROOT);
        return lower.endsWith(".mld") || lower.endsWith(".mfi") || isMidiFileName(lower);
    }

    static boolean isMidiFileName(String fileName) {
        String lower = fileName.toLowerCase(Locale.ROOT);
        return lower.endsWith(".mid") || lower.endsWith(".midi");
    }

    boolean isStandardMidi() {
        return standardMidi != null;
    }

    boolean canConvertToMld() {
        return standardMidi != null && standardMidi.ppq && hasMidi();
    }

    boolean hasMidi() {
        return standardMidi != null ? !standardMidi.events.isEmpty() : midi != null && !midi.notes.isEmpty();
    }

    boolean isPlayable() {
        return hasMidi() || renderableAudio;
    }

    String displayTitle() {
        return title.isEmpty() ? fileStem(inputPath) : title;
    }

    String displayCopyright() {
        return copyright.isEmpty() ? "Unknown Artist" : copyright;
    }

    String versionDescription() {
        if (standardMidi != null) return "MIDI type " + standardMidi.type;
        if (versionHeader.matches("0[1-5][0-9]{2}")) {
            int minor = Integer.parseInt(versionHeader.substring(2));
            return "MFi " + versionHeader.charAt(1) + "." + minor + " (" + versionHeader + ")";
        }
        return versionHeader.isEmpty() ? "Unknown" : versionHeader;
    }

    String loopDescription() {
        if (program == null || !program.loop.hasNativeLoops()) return "None";
        return program.loop.hasInfiniteLoop() ? "Infinite" : "Finite";
    }

    String sampleFormatDescription() {
        if (program == null) return "None";
        Set<String> profiles = new LinkedHashSet<String>();
        for (AudioProgram.ResourceCatalogEntry entry : program.audio.resourceCatalog) {
            AudioProgram.SampledResource resource = entry.sampledResource;
            if (resource != null) {
                profiles.add(sampledProfile(resource.audioType, resource.sampleRate,
                        resource.codedBits, resource.channelCount));
            }
        }
        for (AudioProgram.AudioAction action : program.audio.actions) {
            if (action.audioType != AudioProgram.AudioType.NONE && action.sampleRate > 0) {
                profiles.add(sampledProfile(action.audioType, action.sampleRate, action.codedBits, action.channelCount));
            }
        }
        if (!profiles.isEmpty()) return String.join("\n", profiles);
        return program.audio.hasSampleStarts() ? "Unknown" : "None";
    }

    private static String sampledProfile(AudioProgram.AudioType type, int rate, int bits, int channels) {
        String codec;
        switch (type) {
            case NEC_LEGACY_ADPCM: codec = "NEC ADPCM"; break;
            case MFI_8000: codec = "ADPCM (0x8000)"; break;
            case MFI_8001: codec = "G.726 (0x8001)"; break;
            case MFI_8002: codec = "AWC2 (0x8002)"; break;
            case MFI_8003: codec = "IMA ADPCM (0x8003)"; break;
            default: codec = "adat";
        }
        return codec + (rate > 0 ? " · " + rate + " Hz" : "") + (bits > 0 ? " · " + bits + "-bit" : "")
                + (channels == 1 ? " · Mono" : channels == 2 ? " · Stereo" : "");
    }

    static String fileStem(Path path) {
        if (path == null || path.getFileName() == null) {
            return "(untitled)";
        }
        String fileName = path.getFileName().toString();
        int dot = fileName.lastIndexOf('.');
        return dot > 0 ? fileName.substring(0, dot) : fileName;
    }
}
