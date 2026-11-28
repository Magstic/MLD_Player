package midi;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.IntPredicate;

import javax.sound.midi.ShortMessage;

import mld.semantic.MelodyProgram;
import mld.semantic.LoopModel;
import mld.semantic.NativeLoopRuntime;
import mld.semantic.NativeProgram;

/** Projects one continuing native semantic cycle into direct-playback MIDI events. */
public final class MidiLiveProjector {
    private final int[] outputChannels = new int[16];
    private final List<String> warnings = new ArrayList<String>();
    private final MidiProjectionState state;
    private final Set<Long> replacedCycleNotes = new HashSet<Long>();
    private final boolean normalSynthPcm;

    public MidiLiveProjector(MidiPlan basePlan, NativeProgram baseProgram,
            IntPredicate renderedByPcm, boolean normalSynthPcm) {
        if (basePlan == null || baseProgram == null) {
            throw new IllegalArgumentException("Base MIDI and native programs are required.");
        }
        this.normalSynthPcm = normalSynthPcm;
        for (int channel = 0; channel < outputChannels.length; channel++) {
            outputChannels[channel] = channel;
        }
        for (MidiPlan.OutputLaneAudit lane : basePlan.outputLanePlan) {
            if (lane.logicalChannel < 0 || lane.logicalChannel >= outputChannels.length) continue;
            outputChannels[lane.logicalChannel] = lane.midiChannel;
        }
        state = new MidiProjectionState(new MidiTimingMapper(baseProgram.timing), warnings);
        state.project(baseProgram);
        state.discardProjectedOutput();
        LoopModel.InfiniteRegion region = baseProgram.loop.infiniteRegion;
        if (region != null && !normalSynthPcm) {
            int start = region.parserCycleStartRawTick;
            int length = region.parserCycleEndRawTick - start;
            for (MelodyProgram.NativeNote note : baseProgram.melody.notes) {
                if (note.rawStartTick < start || note.rawStartTick >= start + length
                        || !renderedByPcm.test(note.order)) continue;
                int key = clamp(0, 127, (note.channel.percussion ? 35 : 45) + note.pitchOffset);
                replacedCycleNotes.add(noteAtPhase(note.rawStartTick - start, note.logicalChannel, key, true));
                int end = note.rawEndTick - start;
                if (end > length) end = 1 + (end - 1) % length;
                replacedCycleNotes.add(noteAtPhase(end, note.logicalChannel, key, false));
            }
        }
    }

    public List<Event> project(NativeLoopRuntime.Cycle cycle) {
        if (cycle == null) throw new IllegalArgumentException("Native semantic cycle is required.");
        List<Event> result = new ArrayList<Event>();
        state.setTiming(new MidiTimingMapper(cycle.localTiming));
        state.project(cycle.program);
        for (MidiPlan.MappedControlEvent control : state.drainProjectedControls()) {
            int channel = outputChannel(control.logicalChannel, control.midiChannel);
            result.add(new Event(
                    cycle.transportMicrosAtRawTick(cycle.rawStartTick + control.rawTick),
                    1,
                    channel,
                    control.status,
                    control.data1,
                    control.data2,
                    control.executionOrder()));
        }
        for (MelodyProgram.NoteAction action
                : cycle.program.melody.noteActions) {
            int logical = action.logicalChannel;
            if (logical < 0 || logical >= 16) continue;
            int base = action.channel.percussion ? 35 : 45;
            int note = clamp(0, 127, base + action.pitchOffset);
            if (normalSynthPcm ? action.normalReplacementKey >= 0
                    : replacedCycleNotes.contains(noteAtPhase(action.rawTick, logical, note, action.noteOn))) continue;
            result.add(new Event(
                    cycle.transportMicrosAtRawTick(cycle.rawStartTick + action.rawTick),
                    action.noteOn ? 2 : 0,
                    outputChannels[logical],
                    action.noteOn ? ShortMessage.NOTE_ON : ShortMessage.NOTE_OFF,
                    note,
                    action.noteOn ? clamp(1, 127, action.velocity) : 0,
                    action.order));
        }
        Collections.sort(result, EVENT_ORDER);
        return Collections.unmodifiableList(result);
    }

    private static long noteAtPhase(int tick, int channel, int key, boolean noteOn) {
        return ((long)tick << 12) | ((long)channel << 8) | (key << 1) | (noteOn ? 1 : 0);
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
