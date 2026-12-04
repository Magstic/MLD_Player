package main;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

import midi.MidiPlan;
import mld.decode.DecodedTrack;
import mld.semantic.AudioProgram;
import mld.semantic.NativeProgram;

/** Immutable application-facing representation of one loaded MLD/MFi file. */
final class ApplicationTrack {
    final Path inputPath;
    final int trackCount;
    final List<DecodedTrack> decodedTracks;
    final NativeProgram program;
    final MidiPlan midi;
    final String title;
    final String copyright;
    final String versionTag;
    final String versionHeader;
    final String contentTag;
    final long durationMillis;
    final boolean renderableAudio;

    ApplicationTrack(
            Path inputPath,
            int trackCount,
            List<DecodedTrack> decodedTracks,
            NativeProgram program,
            MidiPlan midi,
            String title,
            String copyright,
            int generation,
            String versionHeader,
            String contentTag,
            long durationMillis,
            boolean renderableAudio) {
        this.inputPath = inputPath;
        this.trackCount = trackCount;
        this.decodedTracks = Collections.unmodifiableList(new ArrayList<DecodedTrack>(decodedTracks));
        this.program = program;
        this.midi = midi;
        this.title = title == null ? "" : title;
        this.copyright = copyright == null ? "" : copyright;
        this.versionTag = generation == 0 ? "" : "MFi" + generation;
        this.versionHeader = versionHeader;
        this.contentTag = contentTag;
        this.durationMillis = Math.max(0L, durationMillis);
        this.renderableAudio = renderableAudio;
    }

    boolean hasMidi() {
        return midi != null && !midi.notes.isEmpty();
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
        if (versionHeader.matches("0[1-5][0-9]{2}")) {
            int minor = Integer.parseInt(versionHeader.substring(2));
            return "MFi " + versionHeader.charAt(1) + "." + minor + " (" + versionHeader + ")";
        }
        return versionHeader.isEmpty() ? "Unknown" : versionHeader;
    }

    String loopDescription() {
        if (!program.loop.hasNativeLoops()) return "None";
        return program.loop.hasInfiniteLoop() ? "Infinite" : "Finite";
    }

    String sampleFormatDescription() {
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
