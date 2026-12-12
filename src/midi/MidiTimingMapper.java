package midi;

import java.util.ArrayList;
import java.util.List;

import mld.semantic.LoopModel;
import mld.semantic.TimingModel;

/**
 * Host PPQ projection of native raw-tick timing.
 */
final class MidiTimingMapper {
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
