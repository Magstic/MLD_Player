package mld.semantic;

import java.util.Collections;
import java.util.List;

import midi.MidiPlan;
import midi.MidiProjector;
import mld.decode.DecodedTrack;
import mld.format.MldDocument;
import mld.format.TopLevelChunk;
import mld.format.TrackChunk;

/** Shared compile/project fixture for semantic regression tests. */
final class SemanticTestSupport {
    final NativeProgram program;
    final MidiPlan midi;

    private SemanticTestSupport(NativeProgram program, MidiPlan midi) {
        this.program = program;
        this.midi = midi;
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
