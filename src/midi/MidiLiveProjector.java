package midi;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.IntPredicate;
import java.util.function.Function;

import javax.sound.midi.ShortMessage;

import mld.semantic.MelodyProgram;
import mld.semantic.NativeLoopRuntime;
import mld.semantic.NativeProgram;

/** Projects one continuing native semantic cycle into direct-playback MIDI events. */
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

    public List<Event> project(NativeLoopRuntime.Cycle cycle) {
        if (cycle == null) throw new IllegalArgumentException("Native semantic cycle is required.");
        List<Event> result = new ArrayList<Event>();
        MidiTimingMapper timing = new MidiTimingMapper(cycle.localTiming);
        state.setTiming(timing);
        MidiProjectionState.Result projection = state.project(cycle.program);
        List<MidiPlan.MappedControlEvent> controls = mix.applyCycle(cycle, timing, projection.controls);
        state.discardProjectedOutput();
        for (MidiPlan.MappedControlEvent control : controls) {
            int channel = outputChannel(control.logicalChannel, control.midiChannel);
            long micros = MidiTimingMapper.controlMicros(cycle.localTiming, timing.tempoPoints(), control);
            result.add(new Event(
                    cycle.transportStartMicros + micros,
                    1,
                    channel,
                    control.status,
                    control.data1,
                    control.data2,
                    control.executionOrder()));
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
            result.add(new Event(
                    cycle.transportMicrosAtRawTick(cycle.rawStartTick + action.rawTick),
                    action.noteOn ? 2 : 0,
                    outputChannel(logical, logical),
                    action.noteOn ? ShortMessage.NOTE_ON : ShortMessage.NOTE_OFF,
                    note,
                    action.noteOn ? clamp(1, 127, action.velocity) : 0,
                    action.order));
        }
        Collections.sort(result, EVENT_ORDER);
        return Collections.unmodifiableList(result);
    }

    private int outputChannel(int logicalChannel, int projectedChannel) {
        return logicalChannel >= 0 && logicalChannel < outputChannels.length
                ? outputChannels[logicalChannel] : projectedChannel;
    }

    private static int clamp(int min, int max, int value) {
        return Math.max(min, Math.min(max, value));
    }

    private static final Comparator<Event> EVENT_ORDER = new Comparator<Event>() {
        @Override
        public int compare(Event left, Event right) {
            int byTime = Long.compare(left.transportMicros, right.transportMicros);
            if (byTime != 0) return byTime;
            int byChannel = Integer.compare(left.channel, right.channel);
            if (byChannel != 0) return byChannel;
            int byOrder = Integer.compare(left.order, right.order);
            if (byOrder != 0) return byOrder;
            return Integer.compare(left.phase, right.phase);
        }
    };

    public static final class Event {
        public final long transportMicros;
        public final int phase;
        public final int channel;
        public final int command;
        public final int data1;
        public final int data2;
        public final int order;

        Event(
                long transportMicros,
                int phase,
                int channel,
                int command,
                int data1,
                int data2,
                int order) {
            this.transportMicros = transportMicros;
            this.phase = phase;
            this.channel = channel;
            this.command = command;
            this.data1 = data1;
            this.data2 = data2;
            this.order = order;
        }
    }
}
