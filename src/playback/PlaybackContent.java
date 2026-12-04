package playback;

import java.util.function.IntPredicate;

import audio.AudioPlaybackSource;
import midi.MidiPlan;
import midi.StandardMidiFile;
import mld.semantic.MelodyProgram;
import mld.semantic.NativeLoopRuntime;
import mld.semantic.NativeProgram;

/** Immutable media participants and native timing needed by one shared playback session. */
public final class PlaybackContent {
    public final MidiPlan midi;
    public final AudioPlaybackSource audio;
    public final NativeProgram program;
    public final StandardMidiFile standardMidi;
    private final boolean hasMidi;

    public PlaybackContent(
            MidiPlan midi,
            AudioPlaybackSource audio,
            NativeProgram program) {
        if (midi == null && audio == null) {
            throw new IllegalArgumentException("Playback content requires MIDI or sampled audio.");
        }
        if (program == null) {
            throw new IllegalArgumentException("Playback requires the native semantic program.");
        }
        this.midi = midi;
        this.audio = audio;
        this.program = program;
        this.standardMidi = null;
        this.hasMidi = needsMidiOutput();
    }

    public PlaybackContent(StandardMidiFile standardMidi) {
        if (standardMidi == null || standardMidi.events.isEmpty()) {
            throw new IllegalArgumentException("Playback requires MIDI events.");
        }
        this.standardMidi = standardMidi;
        midi = null;
        audio = null;
        program = null;
        hasMidi = true;
    }

    long midiDurationMicros() {
        if (standardMidi != null) return standardMidi.durationMicros;
        return hasMidi ? midi.durationMicros() : 0L;
    }

    public boolean hasMidi() {
        return hasMidi;
    }

    private boolean needsMidiOutput() {
        if (midi == null) return false;
        if (audio == null || midi.notes.isEmpty()) return true;
        for (MidiPlan.CompiledNote note : midi.notes) {
            if (!isRenderedByPcm(note.startOrder)) return true;
        }
        if (program.nativeLoop != null) {
            NativeLoopRuntime.Cycle cycle = program.nativeLoop.openRuntime().nextCycle();
            IntPredicate owns = audio.liveSynthNotes().apply(cycle);
            for (MelodyProgram.NoteAction note : cycle.program.melody.noteActions) {
                if (note.noteOn && !owns.test(note.startOrder)) return true;
            }
        }
        return false;
    }

    boolean isRenderedByPcm(int noteOrder) {
        return audio != null && audio.rendersNote(noteOrder);
    }

    public boolean hasPcm() {
        return audio != null;
    }
}
