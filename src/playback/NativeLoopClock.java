package playback;

import mld.semantic.LoopModel;
import mld.semantic.NativeLoopPlan;
import mld.semantic.NativeProgram;
import mld.semantic.TimingModel;

/** Follows the tempo of each DD pass while keeping the first pass as the seek reference. */
final class NativeLoopClock {
    private final NativeLoopPlan plan;
    private final TimingModel initial;
    private final LoopModel.InfiniteRegion region;
    private final int lengthTicks;
    private final long loopStart;

    private TimingModel timing;
    private long pass;
    private long start;
    private long duration;
    private boolean stable;

    NativeLoopClock(NativeProgram program) {
        plan = program.nativeLoop;
        initial = program.timing;
        region = program.loop.infiniteRegion;
        lengthTicks = region.loopEndRawTick - region.loopStartRawTick;
        loopStart = initial.rawTickToMicros(region.loopStartRawTick);
        reset();
    }

    private void reset() {
        timing = initial;
        pass = 1;
        start = loopStart;
        duration = initial.rawTickToMicros(region.loopEndRawTick) - start;
        stable = false;
    }

    private void locate(long micros) {
        if (micros < start) reset();
        while (micros - start >= duration) {
            if (stable) {
                long passes = (micros - start) / duration;
                start += passes * duration;
                pass += passes;
                return;
            }

            start += duration;
            pass++;
            if (start < plan.initialEndMicros()) {
                // The parser already executed a second pass to prove periodicity.
                duration = plan.initialEndMicros() - start;
                continue;
            }

            timing = plan.nextCycleTiming(timing);
            duration = timing.rawTickToMicros(lengthTicks);
            // Identical inherited and final tempo states imply an identical next clock.
            TimingModel.Point inherited = timing.points.get(0);
            TimingModel.Point last = timing.points.get(timing.points.size() - 1);
            stable = inherited.tempo == last.tempo && inherited.timebase == last.timebase;
        }
    }

    long passAt(long micros) {
        locate(micros);
        return pass;
    }

    long microsUntilBoundary(long micros) {
        if (micros < loopStart) return loopStart - micros;
        locate(micros);
        return duration - (micros - start);
    }

    long firstPassMicros(long micros) {
        if (micros < loopStart) return micros;
        locate(micros);
        if (pass == 1) return micros;

        // Precompiled ticks are absolute. Continuing cycles start their clock at zero.
        boolean precompiled = start < plan.initialEndMicros();
        long localMicros = precompiled ? micros : micros - start;
        int localStart = precompiled ? region.parserCycleStartRawTick : 0;
        int tick = timing.microsToRawTick(localMicros);
        int referenceTick = region.loopStartRawTick + (tick - localStart);
        return LoopPlayhead.mapWithinTick(timing, tick, localMicros,
                initial.rawTickToMicros(referenceTick), initial.rawTickToMicros(referenceTick + 1));
    }
}
