package midi;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import javax.sound.midi.ShortMessage;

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

    private MidiLiveMixChaser() {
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

        // Keep volume and pan independent, but include initial and master settings
        // in each stream so a transition always starts at the preceding value.
        Map<Integer, List<MidiPlan.MappedControlEvent>> streams = new LinkedHashMap<>();
        List<MidiPlan.MappedControlEvent> result = new ArrayList<>(controls.size());
        for (MidiPlan.MappedControlEvent control : ordered) {
            if (isVolumeOrPan(control)) {
                int key = (control.midiChannel << 8) | control.data1;
                streams.computeIfAbsent(key, k -> new ArrayList<>()).add(control);
            } else {
                result.add(control);
            }
        }

        Map<Integer, List<MidiPlan.CompiledNote>> byChannel = new LinkedHashMap<>();
        for (MidiPlan.CompiledNote note : notes) {
            byChannel.computeIfAbsent(note.midiChannel, k -> new ArrayList<>()).add(note);
        }
        for (List<MidiPlan.CompiledNote> channel : byChannel.values()) {
            channel.sort(Comparator.comparingLong(note -> note.midiStartTick));
        }

        for (List<MidiPlan.MappedControlEvent> stream : streams.values()) {
            List<MidiPlan.CompiledNote> channel = byChannel.get(stream.get(0).midiChannel);
            if (channel == null) result.addAll(stream);
            else smoothStream(result, stream, channel, tempos, loop, totalTicks);
        }
        result.sort(CONTROL_ORDER);
        return result;
    }

    private static boolean isVolumeOrPan(MidiPlan.MappedControlEvent control) {
        return control.status == ShortMessage.CONTROL_CHANGE && (control.data1 == 7 || control.data1 == 10);
    }

    private static boolean isSmoothable(MidiPlan.MappedControlEvent control) {
        if (!isVolumeOrPan(control)) return false;
        if (control.data1 == 10) return control.sourceCommand == 0xE3;
        return control.sourceCommand == 0xE2 || control.sourceCommand == 0xE6;
    }

    private static void smoothStream(
            List<MidiPlan.MappedControlEvent> result, List<MidiPlan.MappedControlEvent> stream,
            List<MidiPlan.CompiledNote> notes, List<MidiPlan.TempoPoint> tempos,
            MidiPlan.LoopInfo loop, long totalTicks) {
        int nextNote = 0;
        int nextTempo = 0;
        int mpqn = tempos.isEmpty() ? 500000 : tempos.get(0).mpqn;
        long soundingUntil = 0;
        result.add(stream.get(0));
        for (int i = 1; i < stream.size(); i++) {
            MidiPlan.MappedControlEvent control = stream.get(i);
            long tick = control.midiTick;
            int previous = stream.get(i - 1).data2;
            if (previous == control.data2 || !isSmoothable(control)) {
                result.add(control);
                continue;
            }

            // A note must already be sounding and must not end on this tick.
            while (nextNote < notes.size() && notes.get(nextNote).midiStartTick < tick) {
                soundingUntil = Math.max(soundingUntil, notes.get(nextNote++).midiEndTick);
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
