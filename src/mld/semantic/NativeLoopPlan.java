package mld.semantic;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import mld.decode.SystemEvent;
import mld.decode.TrackEvent;
import mld.format.MldDocument;

/** Immutable parser-period program used to open a continuing semantic loop runtime. */
public final class NativeLoopPlan {
    private final MldDocument document;
    private final List<TrackEvent> initialEvents;
    private final List<TrackEvent> repeatEvents;
    private final LoopModel loop;
    private final int initialEndRawTick;
    private final long initialEndMicros;

    NativeLoopPlan(MldDocument document, NativeEventScheduler.Execution execution, TimingModel timing) {
        if (document == null || execution == null || !execution.loop.hasInfiniteLoop()) {
            throw new IllegalArgumentException("Native loop plan requires a proven parser cycle.");
        }
        this.document = document;
        this.initialEvents = immutable(execution.events);
        this.repeatEvents = immutable(execution.repeatEvents);
        this.loop = execution.loop;
        this.initialEndRawTick = execution.loop.infiniteRegion.parserCycleEndRawTick;
        this.initialEndMicros = timing.rawTickToMicros(initialEndRawTick);
        if (repeatEvents.isEmpty()) {
            throw new IllegalArgumentException("Native loop parser cycle is empty.");
        }
    }

    public int initialEndRawTick() {
        return initialEndRawTick;
    }

    public long initialEndMicros() {
        return initialEndMicros;
    }

    /** Replay just the clock changes, without advancing any voices or samples. */
    public TimingModel nextCycleTiming(TimingModel previous) {
        TimingModel.Point inherited = previous.points.get(previous.points.size() - 1);
        TimingState timing = new TimingState(inherited, loop.infiniteRegion.parserCycleStartRawTick);
        for (TrackEvent event : repeatEvents) {
            if (event instanceof SystemEvent) {
                timing.apply((SystemEvent) event);
            }
        }
        return timing.snapshot();
    }

    public NativeLoopRuntime openRuntime() {
        return new NativeLoopRuntime(
                document, initialEvents, repeatEvents, loop, initialEndRawTick, initialEndMicros);
    }

    private static List<TrackEvent> immutable(List<TrackEvent> events) {
        return Collections.unmodifiableList(new ArrayList<TrackEvent>(events));
    }
}
