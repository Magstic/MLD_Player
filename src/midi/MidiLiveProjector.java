package midi;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.IntPredicate;
import java.util.function.Function;

import javax.sound.midi.ShortMessage;

import mld.semantic.MelodyProgram;
import mld.semantic.NativeLoopRuntime;
import mld.semantic.NativeProgram;

/** Projects the initial MLD performance and continuing loop cycles onto the playback clock. */
public final class MidiLiveProjector {
    private final int[] outputChannels;
    private final MidiProjectionState state;
    private final MidiLiveMixChaser mix;
    private final Set<Integer> nativeStarts = new HashSet<Integer>();
    private final IntPredicate initialPcmNotes;
    private final Function<NativeLoopRuntime.Cycle, IntPredicate> livePcmNotes;

    public MidiLiveProjector(MidiPlan basePlan, NativeProgram baseProgram,
            IntPredicate initialPcmNotes, Function<NativeLoopRuntime.Cycle, IntPredicate> livePcmNotes) {
        if (basePlan == null || baseProgram == null) {
            throw new IllegalArgumentException("Base MIDI and native programs are required.");
        }
        if (baseProgram.nativeLoop == null) throw new IllegalArgumentException("Native loop is required.");
        this.initialPcmNotes = initialPcmNotes;
        this.livePcmNotes = livePcmNotes;
        outputChannels = basePlan.copyOutputChannels();
        state = new MidiProjectionState(new MidiTimingMapper(baseProgram.timing), null);
        MidiProjectionState.Result initial = state.project(baseProgram);
        mix = new MidiLiveMixChaser(initial, baseProgram.nativeLoop.initialEndRawTick());
        state.discardProjectedOutput();
    }

    public static List<TimedMidiEvent> initialEvents(
            MidiPlan plan,
            NativeProgram program,
            IntPredicate renderedByPcm) {
        long endRawTick = program.nativeLoop == null ? Long.MAX_VALUE : program.nativeLoop.initialEndRawTick();
        List<TimedMidiEvent> events = new ArrayList<>();
        for (MidiPlan.MappedControlEvent control : plan.mappedControls) {
            if (control.rawTick >= endRawTick) continue;
            long micros = MidiTimingMapper.controlMicros(program.timing, plan.tempoPoints, control);
            events.add(new TimedMidiEvent(micros, control.midiChannel, control));
        }

        // Releases at the boundary finish this pass. New attacks belong to the next cycle.
        for (MidiPlan.CompiledNote note : plan.notes) {
            if (renderedByPcm.test(note.startOrder)) continue;
            if (note.rawStartTick < endRawTick) {
                events.add(new TimedMidiEvent(
                        program.timing.rawTickToMicros(note.rawStartTick),
                        note.midiChannel,
                        ShortMessage.NOTE_ON,
                        note.midiNote,
                        note.velocity,
                        note.startOrder));
            }
            if (note.rawEndTick <= endRawTick) {
                events.add(new TimedMidiEvent(
                        program.timing.rawTickToMicros(note.rawEndTick),
                        note.midiChannel,
                        ShortMessage.NOTE_OFF,
                        note.midiNote,
                        0,
                        note.endOrder));
            }
        }
        events.sort(TimedMidiEvent.PROJECTION_ORDER);
        return Collections.unmodifiableList(events);
    }

    public List<TimedMidiEvent> project(NativeLoopRuntime.Cycle cycle) {
        if (cycle == null) throw new IllegalArgumentException("Native semantic cycle is required.");
        List<TimedMidiEvent> result = new ArrayList<>();
        MidiTimingMapper timing = new MidiTimingMapper(cycle.localTiming);
        state.setTiming(timing);
        MidiProjectionState.Result projection = state.project(cycle.program);
        List<MidiPlan.MappedControlEvent> controls = mix.applyCycle(cycle, timing, projection.controls);
        state.discardProjectedOutput();
        for (MidiPlan.MappedControlEvent control : controls) {
            int channel = outputChannel(control.logicalChannel, control.midiChannel);
            long micros = MidiTimingMapper.controlMicros(cycle.localTiming, timing.tempoPoints(), control);
            result.add(new TimedMidiEvent(cycle.transportStartMicros + micros, channel, control));
        }
        IntPredicate pcmNotes = livePcmNotes.apply(cycle);
        for (MelodyProgram.NoteAction action
                : cycle.program.melody.noteActions) {
            int logical = action.logicalChannel;
            if (logical < 0 || logical >= 16) continue;
            int base = action.channel.percussion ? 35 : 45;
            int note = clamp(0, 127, base + action.pitchOffset);
            if (action.noteOn && pcmNotes.test(action.startOrder)) {
                nativeStarts.add(action.startOrder);
                continue;
            }
            if (!action.noteOn && (nativeStarts.remove(action.startOrder)
                    || initialPcmNotes.test(action.startOrder))) continue;
            result.add(new TimedMidiEvent(
                    cycle.transportMicrosAtRawTick(cycle.rawStartTick + action.rawTick),
                    outputChannel(logical, logical),
                    action.noteOn ? ShortMessage.NOTE_ON : ShortMessage.NOTE_OFF,
                    note,
                    action.noteOn ? clamp(1, 127, action.velocity) : 0,
                    action.order));
        }
        result.sort(TimedMidiEvent.PROJECTION_ORDER);
        return Collections.unmodifiableList(result);
    }

    private int outputChannel(int logicalChannel, int projectedChannel) {
        return logicalChannel >= 0 && logicalChannel < outputChannels.length
                ? outputChannels[logicalChannel] : projectedChannel;
    }

    private static int clamp(int min, int max, int value) {
        return Math.max(min, Math.min(max, value));
    }
}
