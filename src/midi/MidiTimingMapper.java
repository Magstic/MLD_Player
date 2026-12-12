package midi;

import java.util.ArrayList;
import java.util.List;

import mld.semantic.LoopModel;
import mld.semantic.TimingModel;

/**
 * Host PPQ projection of native raw-tick timing.
 */
public final class MidiTimingMapper {
    private final TimingModel timing;
    private final List<MidiPlan.TempoPoint> points;

    MidiTimingMapper(TimingModel timing) {
        this.timing = timing;
        points = build(timing);
    }

    List<MidiPlan.TempoPoint> tempoPoints() {
        return points;
    }

    long rawToMidiTick(int raw) {
        MidiPlan.TempoPoint point = points.get(timing.pointIndexAt(raw));
        return point.midiTick + ((long) raw - point.rawTick) * MidiPlan.MIDI_PPQ / point.timebase;
    }

    /** A mix step can fall between native ticks, or after a tempo change within the ramp. */
    public static long controlMicros(TimingModel timing, List<MidiPlan.TempoPoint> points,
            MidiPlan.MappedControlEvent control) {
        if (!MidiLiveMixChaser.isSmoothable(control)) return timing.rawTickToMicros(control.rawTick);
        int index = timing.pointIndexAt(control.rawTick);
        while (index + 1 < points.size() && points.get(index + 1).midiTick <= control.midiTick) index++;
        MidiPlan.TempoPoint point = points.get(index);
        // Anchor each tempo segment to the native clock to avoid accumulating MIDI rounding error.
        long ticks = control.midiTick - point.midiTick;
        return timing.rawTickToMicros(point.rawTick) + ticks * (60000000L / MidiPlan.MIDI_PPQ) / Math.max(1, point.tempo);
    }

    MidiPlan.LoopInfo projectLoop(LoopModel l) {
        if (l == null || !l.hasInfiniteLoop()) {
            return new MidiPlan.LoopInfo(false, -1L, -1L);
        }
        LoopModel.InfiniteRegion r = l.infiniteRegion;
        return new MidiPlan.LoopInfo(
                true,
                rawToMidiTick(r.loopStartRawTick),
                rawToMidiTick(r.loopEndRawTick));
    }

    private static List<MidiPlan.TempoPoint> build(TimingModel timing) {
        List<MidiPlan.TempoPoint> result = new ArrayList<MidiPlan.TempoPoint>(timing.points.size());
        long midiTick = 0L;
        TimingModel.Point previous = timing.points.get(0);
        for (TimingModel.Point point : timing.points) {
            midiTick += (long) (point.rawTick - previous.rawTick) * MidiPlan.MIDI_PPQ / previous.timebase;
            result.add(new MidiPlan.TempoPoint(point.rawTick, midiTick, point.timebase, point.tempo,
                    60000000 / Math.max(1, point.tempo), point.synthetic));
            previous = point;
        }
        return result;
    }
}
