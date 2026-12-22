package mld.semantic;

import java.util.Collections;
import java.util.List;

import midi.MidiPlan;
import midi.MidiProjector;
import mld.decode.DecodedTrack;
import mld.decode.MachineDependentEvent;
import mld.decode.NoteEvent;
import mld.decode.ResourceEvent;
import mld.decode.SystemEvent;
import mld.decode.TrackDecoder;
import mld.decode.TrackEvent;
import mld.format.MldDocument;
import mld.format.TopLevelChunk;
import mld.format.TrackChunk;

/** Builds decoded tracks and compiles them for tests that start from native events. */
public final class SemanticTestSupport {
    final NativeProgram program;
    final MidiPlan midi;

    private SemanticTestSupport(NativeProgram program, MidiPlan midi) {
        this.program = program;
        this.midi = midi;
    }

    static MldDocument file(int noteExtraBytes, int exstSize) {
        return new MldDocument(
                "melo", 0, 0, 0, 0, 1, noteExtraBytes, exstSize,
                Collections.emptyList(), Collections.emptyList(), Collections.emptyList());
    }

    static DecodedTrack decode(int noteExtraBytes, int exstSize, byte[] payload) throws Exception {
        return new TrackDecoder().decode(file(noteExtraBytes, exstSize), track(payload));
    }

    public static DecodedTrack decodedTrack(int index, List<TrackEvent> events, int totalRawTicks) {
        int notes = 0;
        int resources = 0;
        int systems = 0;
        int machines = 0;
        for (TrackEvent event : events) {
            if (event instanceof NoteEvent) notes++;
            if (event instanceof ResourceEvent) resources++;
            if (event instanceof SystemEvent) systems++;
            if (event instanceof MachineDependentEvent) machines++;
        }
        return new DecodedTrack(index, 0, totalRawTicks, notes, resources, systems, machines,
                events, Collections.emptyList());
    }

    public static NativeProgram compile(List<TrackEvent> events, int totalRawTicks) {
        return compile(file(0, 0), events, totalRawTicks);
    }

    public static NativeProgram compile(MldDocument document, List<TrackEvent> events, int totalRawTicks) {
        DecodedTrack track = decodedTrack(0, events, totalRawTicks);
        return new NativeCompiler().compile(document, Collections.singletonList(track));
    }

    static TrackChunk track(byte[] payload) {
        return new TrackChunk(0, new TopLevelChunk("trac", 0, payload.length, 4,
                "track", payload, 0, null));
    }

    static SemanticTestSupport compile(MldDocument document, DecodedTrack track) {
        return compile(document, Collections.singletonList(track));
    }

    static SemanticTestSupport compile(MldDocument document, List<DecodedTrack> tracks) {
        NativeProgram program = new NativeCompiler().compile(document, tracks);
        return new SemanticTestSupport(program, new MidiProjector().project(program));
    }
}
