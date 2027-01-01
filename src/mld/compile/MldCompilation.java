package mld.compile;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import midi.MidiPlan;
import midi.MidiProjector;
import mld.decode.DecodedTrack;
import mld.format.MldDocument;
import mld.semantic.NativeProgram;

/** Immutable application-neutral result of the canonical MLD compilation pipeline. */
public final class MldCompilation {
    private final MldDocument document;
    private final List<DecodedTrack> decodedTracks;
    private final NativeProgram nativeProgram;
    private MidiPlan midiPlan;

    MldCompilation(
            MldDocument document,
            List<DecodedTrack> decodedTracks,
            NativeProgram nativeProgram) {
        if (document == null) throw new IllegalArgumentException("document == null");
        if (decodedTracks == null) throw new IllegalArgumentException("decodedTracks == null");
        if (nativeProgram == null) throw new IllegalArgumentException("nativeProgram == null");
        this.document = document;
        this.decodedTracks = Collections.unmodifiableList(new ArrayList<DecodedTrack>(decodedTracks));
        this.nativeProgram = nativeProgram;
    }

    public MldDocument getDocument() {
        return document;
    }

    public List<DecodedTrack> getDecodedTracks() {
        return decodedTracks;
    }

    public NativeProgram getNativeProgram() {
        return nativeProgram;
    }

    /** Native playback uses the original events and clock without a host projection. */
    public synchronized MidiPlan getMidiPlan() {
        if (midiPlan == null) midiPlan = new MidiProjector().project(nativeProgram);
        return midiPlan;
    }
}
