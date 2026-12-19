package mld.semantic;

import java.util.ArrayList;
import java.util.List;

import mld.decode.SystemEvent;

/** Tempo changes in execution order, shared by initial playback and later loop cycles. */
final class TimingState {
    private final List<TimingModel.Point> points = new ArrayList<TimingModel.Point>();
    private int timebase = TimingModel.DEFAULT_TIMEBASE;
    private int tempo = TimingModel.DEFAULT_TEMPO;
    private int origin;
    private int lastEventIndex = -1;

    TimingState() {
        points.add(new TimingModel.Point(0, timebase, tempo, true));
    }

    TimingState(TimingModel.Point inherited, int cycleStartRawTick) {
        timebase = inherited.timebase;
        tempo = inherited.tempo;
        beginCycle(cycleStartRawTick);
    }

    void beginCycle(int rawTick) {
        // Keep the tempo reached in the previous cycle, but restart the local clock.
        origin = rawTick;
        points.clear();
        points.add(new TimingModel.Point(0, timebase, tempo, true));
    }

    void apply(SystemEvent event) {
        if (event.trackIndex != 0) return;
        if (isTempo(event)) {
            timebase = event.timebase;
            tempo = boundedTempo(event.value);
        } else if (event.command == 0xBC && event.value < 0x80) {
            tempo = boundedTempo(tempo + event.value - 0x40);
        } else if (event.command == 0xBF) {
            tempo = TimingModel.DEFAULT_TEMPO;
        } else {
            return;
        }

        int tick = event.rawTick - origin;
        int last = points.size() - 1;
        // The first pass selects the last source event at a tick. Live cycles keep
        // all changes, including the inherited tempo at phase zero.
        if (origin == 0 && points.get(last).rawTick == tick) {
            if (event.eventIndex < lastEventIndex) return;
            points.set(last, new TimingModel.Point(tick, timebase, tempo, false));
        } else {
            points.add(new TimingModel.Point(tick, timebase, tempo, false));
        }
        lastEventIndex = event.eventIndex;
    }

    TimingModel snapshot() {
        return new TimingModel(points);
    }

    int durationMilliseconds(int rawTicks) {
        return TimingModel.durationMilliseconds(rawTicks, timebase, tempo);
    }

    static boolean isTempo(SystemEvent event) {
        return event.command >= 0xC0 && event.command <= 0xCF && event.timebase > 0;
    }

    private static int boundedTempo(int value) {
        return Math.max(20, Math.min(255, value));
    }
}
