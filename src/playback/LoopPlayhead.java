package playback;

import java.util.NavigableMap;
import java.util.TreeMap;

import mld.semantic.LoopModel;
import mld.semantic.TimingModel;

/** The seek bar contains each stretch of the score once, timed on its first traversal. */
final class LoopPlayhead {
    private final TimingModel timing;
    private final LoopModel loop;
    private final NavigableMap<Integer, Span> bySourceTick = new TreeMap<Integer, Span>();
    private final NavigableMap<Long, Span> byDisplayTime = new TreeMap<Long, Span>();
    private long duration;

    LoopPlayhead(TimingModel timing, LoopModel loop, long endMicros) {
        this.timing = timing;
        this.loop = loop;
        int frontier = 0;
        int executedStart = 0;
        int sourceStart = 0;
        for (LoopModel.Rewind rewind : loop.rewinds) {
            long end = timing.rawTickToMicros(rewind.executedRawTick);
            if (end >= endMicros) break;
            int sourceEnd = sourceStart + (rewind.executedRawTick - executedStart);
            if (sourceEnd > frontier) {
                append(frontier, executedStart + (frontier - sourceStart), end);
                frontier = sourceEnd;
            }
            executedStart = rewind.executedRawTick;
            sourceStart = rewind.sourceRawTick;
        }
        // Include any sounding tail beyond the last parser event.
        long resume = (long) executedStart + frontier - sourceStart;
        if (resume <= Integer.MAX_VALUE) append(frontier, (int) resume, endMicros);
    }

    private void append(int sourceTick, int executedTick, long endMicros) {
        long start = timing.rawTickToMicros(executedTick);
        if (start >= endMicros) return;
        Span span = new Span(sourceTick, executedTick, start, duration);
        bySourceTick.put(sourceTick, span);
        byDisplayTime.put(duration, span);
        duration += endMicros - start;
    }

    long durationMicros() {
        return duration;
    }

    long seekMicros(long displayMicros) {
        Span span = byDisplayTime.floorEntry(displayMicros).getValue();
        return span.executedMicros + (displayMicros - span.displayMicros);
    }

    long displayAtTick(int sourceTick) {
        Span span = bySourceTick.floorEntry(sourceTick).getValue();
        return Math.min(duration, span.displayMicros + (timing.rawTickToMicros(
                span.executedTick + (sourceTick - span.sourceTick)) - span.executedMicros));
    }

    long displayMicros(long executedMicros) {
        Span last = byDisplayTime.lastEntry().getValue();
        if (executedMicros >= last.executedMicros
                && executedMicros < last.executedMicros + (duration - last.displayMicros)) {
            return last.displayMicros + (executedMicros - last.executedMicros);
        }
        int tick = timing.microsToRawTick(executedMicros);
        int sourceTick = loop.sourceRawTickAt(tick);
        long start = displayAtTick(sourceTick);
        if (tick == Integer.MAX_VALUE || sourceTick == Integer.MAX_VALUE) return start;
        return mapWithinTick(timing, tick, executedMicros, start, displayAtTick(sourceTick + 1));
    }

    static long mapWithinTick(TimingModel clock, int tick, long micros, long targetStart, long targetEnd) {
        long start = clock.rawTickToMicros(tick);
        long elapsed = micros - start;
        if (elapsed == 0) return targetStart;

        // Both ticks are half-open. Truncate so the last microsecond cannot reach the next tick.
        long duration = clock.rawTickToMicros(tick + 1) - start;
        return targetStart + elapsed * (targetEnd - targetStart) / duration;
    }

    private static final class Span {
        final int sourceTick;
        final int executedTick;
        final long executedMicros;
        final long displayMicros;

        Span(int sourceTick, int executedTick, long executedMicros, long displayMicros) {
            this.sourceTick = sourceTick;
            this.executedTick = executedTick;
            this.executedMicros = executedMicros;
            this.displayMicros = displayMicros;
        }
    }
}
