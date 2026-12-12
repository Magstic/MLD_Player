package midi;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import javax.sound.midi.ShortMessage;

import mld.semantic.MelodyProgram;
import mld.semantic.NativeLoopRuntime;

/** Approximates the native 128-sample volume and pan transition with MIDI control steps. */
final class MidiLiveMixChaser {
    private static final int OVERLAP_SAMPLES = 128;
    private static final int SAMPLE_RATE = 32000;
    private static final int MAX_STEPS = 4;

    private static final Comparator<MidiPlan.MappedControlEvent> CONTROL_ORDER =
            Comparator.comparingLong((MidiPlan.MappedControlEvent event) -> event.midiTick)
                    .thenComparingInt(event -> event.order)
                    .thenComparingInt(event -> event.midiChannel)
                    .thenComparingInt(event -> event.data1);

    private final Map<Integer, Integer> lastValues = new LinkedHashMap<>();
    private final Map<Integer, NoteSpan> held = new LinkedHashMap<>();

    private MidiLiveMixChaser() {}

    MidiLiveMixChaser(MidiProjectionState.Result initial, int endRawTick) {
        for (MidiPlan.MappedControlEvent control : initial.controls) {
            if (isVolumeOrPan(control)) lastValues.put(key(control), control.data2);
        }
        for (MidiPlan.CompiledNote note : initial.notes) {
            if (note.rawStartTick < endRawTick && note.rawEndTick > endRawTick) {
                held.put(note.startOrder, new NoteSpan(note.logicalChannel, -1L, Long.MAX_VALUE));
            }
        }
    }

    // A continuing cycle supplies note-on/off actions, including releases for
    // notes that started in an earlier cycle. Its local tick counter restarts at zero.
    List<MidiPlan.MappedControlEvent> applyCycle(NativeLoopRuntime.Cycle cycle, MidiTimingMapper timing,
            List<MidiPlan.MappedControlEvent> controls) {
        Map<Integer, List<NoteSpan>> byChannel = new LinkedHashMap<>();
        for (NoteSpan note : held.values()) {
            note.start = -1L;
            byChannel.computeIfAbsent(note.channel, k -> new ArrayList<>()).add(note);
        }
        for (MelodyProgram.NoteAction action : cycle.program.melody.noteActions) {
            long tick = timing.rawToMidiTick(action.rawTick);
            if (action.noteOn) {
                NoteSpan note = new NoteSpan(action.logicalChannel, tick, Long.MAX_VALUE);
                held.put(action.startOrder, note);
                byChannel.computeIfAbsent(note.channel, k -> new ArrayList<>()).add(note);
            } else {
                NoteSpan note = held.remove(action.startOrder);
                if (note != null) note.end = tick;
            }
        }
        long end = timing.rawToMidiTick(cycle.rawEndTick - cycle.rawStartTick);
        return smooth(controls, byChannel, timing.tempoPoints(), null, end);
    }

    static List<MidiPlan.MappedControlEvent> apply(
            List<MidiPlan.MappedControlEvent> controls,
            List<MidiPlan.CompiledNote> notes,
            List<MidiPlan.TempoPoint> tempos,
            MidiPlan.LoopInfo loop,
            long totalTicks) {
        if (controls.isEmpty() || notes.isEmpty()) return controls;

        List<MidiPlan.MappedControlEvent> ordered = new ArrayList<MidiPlan.MappedControlEvent>(controls);
        ordered.sort(CONTROL_ORDER);
        if (ordered.stream().noneMatch(MidiLiveMixChaser::isSmoothable)) return ordered;

        Map<Integer, List<NoteSpan>> byChannel = new LinkedHashMap<>();
        for (MidiPlan.CompiledNote note : notes) {
            byChannel.computeIfAbsent(note.midiChannel, k -> new ArrayList<>())
                    .add(new NoteSpan(note.midiChannel, note.midiStartTick, note.midiEndTick));
        }
        return new MidiLiveMixChaser().smooth(ordered, byChannel, tempos, loop, totalTicks);
    }

    private static int key(MidiPlan.MappedControlEvent control) {
        return (control.midiChannel << 8) | control.data1;
    }

    private List<MidiPlan.MappedControlEvent> smooth(
            List<MidiPlan.MappedControlEvent> controls, Map<Integer, List<NoteSpan>> byChannel,
            List<MidiPlan.TempoPoint> tempos, MidiPlan.LoopInfo loop, long totalTicks) {
        // Keep volume and pan independent, but include initial and master settings
        // in each stream so a transition always starts at the preceding value.
        Map<Integer, List<MidiPlan.MappedControlEvent>> streams = new LinkedHashMap<>();
        List<MidiPlan.MappedControlEvent> result = new ArrayList<>(controls.size());
        for (MidiPlan.MappedControlEvent control : controls) {
            if (isVolumeOrPan(control)) {
                streams.computeIfAbsent(key(control), k -> new ArrayList<>()).add(control);
            } else {
                result.add(control);
            }
        }

        for (List<NoteSpan> channel : byChannel.values()) {
            channel.sort(Comparator.comparingLong(note -> note.start));
        }

        for (Map.Entry<Integer, List<MidiPlan.MappedControlEvent>> entry : streams.entrySet()) {
            List<MidiPlan.MappedControlEvent> stream = entry.getValue();
            List<NoteSpan> channel = byChannel.get(stream.get(0).midiChannel);
            if (channel == null) result.addAll(stream);
            else smoothStream(result, stream, channel, tempos, loop, totalTicks,
                    lastValues.getOrDefault(entry.getKey(), stream.get(0).data2));
            lastValues.put(entry.getKey(), stream.get(stream.size() - 1).data2);
        }
        result.sort(CONTROL_ORDER);
        return result;
    }

    private static boolean isVolumeOrPan(MidiPlan.MappedControlEvent control) {
        return control.status == ShortMessage.CONTROL_CHANGE && (control.data1 == 7 || control.data1 == 10);
    }

    static boolean isSmoothable(MidiPlan.MappedControlEvent control) {
        if (!isVolumeOrPan(control)) return false;
        if (control.data1 == 10) return control.sourceCommand == 0xE3;
        return control.sourceCommand == 0xE2 || control.sourceCommand == 0xE6;
    }

    private static void smoothStream(
            List<MidiPlan.MappedControlEvent> result, List<MidiPlan.MappedControlEvent> stream,
            List<NoteSpan> notes, List<MidiPlan.TempoPoint> tempos,
            MidiPlan.LoopInfo loop, long totalTicks, int initialValue) {
        int nextNote = 0;
        int nextTempo = 0;
        int mpqn = tempos.isEmpty() ? 500000 : tempos.get(0).mpqn;
        long soundingUntil = 0;
        for (int i = 0; i < stream.size(); i++) {
            MidiPlan.MappedControlEvent control = stream.get(i);
            long tick = control.midiTick;
            int previous = i == 0 ? initialValue : stream.get(i - 1).data2;
            if (previous == control.data2 || !isSmoothable(control)) {
                result.add(control);
                continue;
            }

            // A note must already be sounding and must not end on this tick.
            while (nextNote < notes.size() && notes.get(nextNote).start < tick) {
                soundingUntil = Math.max(soundingUntil, notes.get(nextNote++).end);
            }
            long limit = totalTicks;
            if (i + 1 < stream.size()) limit = Math.min(limit, stream.get(i + 1).midiTick);
            if (loop != null && loop.hasLoop && tick < loop.loopEndMidiTick) {
                limit = Math.min(limit, loop.loopEndMidiTick);
            }
            if (soundingUntil <= tick || limit <= tick) {
                result.add(control);
                continue;
            }
            while (nextTempo < tempos.size() && tempos.get(nextTempo).midiTick <= tick) {
                mpqn = tempos.get(nextTempo++).mpqn;
            }
            long window = Math.min(smoothingTicks(mpqn), limit - tick);
            appendSteps(result, control, previous, window);
        }
    }

    private static final class NoteSpan {
        final int channel;
        long start;
        long end;

        NoteSpan(int channel, long start, long end) {
            this.channel = channel;
            this.start = start;
            this.end = end;
        }
    }

    private static long smoothingTicks(int microsPerQuarter) {
        long numerator = (long) OVERLAP_SAMPLES * MidiPlan.MIDI_PPQ * 1000000L;
        long denominator = (long) SAMPLE_RATE * Math.max(1, microsPerQuarter);
        return Math.max(1L, (numerator + denominator / 2) / denominator);
    }

    private static void appendSteps(List<MidiPlan.MappedControlEvent> result,
            MidiPlan.MappedControlEvent control, int previous, long window) {
        int steps = (int) Math.min(MAX_STEPS, window + 1);
        int delta = control.data2 - previous;
        int last = previous;
        String name = control.sourceName + "_live_mix_chase";
        for (int step = 1; step <= steps; step++) {
            int value = previous + (int) Math.round((double) delta * step / steps);
            if (value == last && step < steps) continue;
            long tick = control.midiTick + window * (step - 1) / (steps - 1);
            result.add(new MidiPlan.MappedControlEvent(control, control.midiChannel, control.midiTrackIndex,
                    tick, value, name, control.order));
            last = value;
        }
    }
}
