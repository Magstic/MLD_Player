package mld.semantic;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Native tempo/timebase model. No host MIDI units are stored here.
 */
public final class TimingModel {
    public static final int DEFAULT_TIMEBASE = 48;
    public static final int DEFAULT_TEMPO = 125;
    public final List<Point> points;
    private final long[] elapsedMicros;

    TimingModel(List<Point> points) {
        this.points = Collections.unmodifiableList(new ArrayList<Point>(points));
        elapsedMicros = new long[points.size()];
        for (int i = 1; i < points.size(); i++) {
            Point previous = points.get(i - 1);
            elapsedMicros[i] = elapsedMicros[i - 1] + previous.durationTo(points.get(i).rawTick);
        }
    }

    /** Native and MIDI clocks share the same tempo boundaries, including ties. */
    public int pointIndexAt(int rawTick) {
        int low = 0;
        int high = points.size();
        while (low + 1 < high) {
            int mid = (low + high) >>> 1;
            if (points.get(mid).rawTick <= rawTick) low = mid;
            else high = mid;
        }
        return low;
    }

    public long rawTickToMicros(int rawTick) {
        if (rawTick <= 0) return 0L;
        int index = pointIndexAt(rawTick);
        return elapsedMicros[index] + points.get(index).durationTo(rawTick);
    }

    /** Round the first partial segment from the loop start, not the preceding tempo change. */
    public long rawIntervalToMicros(int startRawTick, int endRawTick) {
        if (endRawTick <= startRawTick) return 0L;
        int index = pointIndexAt(startRawTick);
        Point current = points.get(index);
        int next = index + 1;
        if (next == points.size() || endRawTick <= points.get(next).rawTick) {
            return rawDurationToMicros(endRawTick - startRawTick, current.timebase, current.tempo);
        }
        long first = rawDurationToMicros(points.get(next).rawTick - startRawTick, current.timebase, current.tempo);
        return first + rawTickToMicros(endRawTick) - elapsedMicros[next];
    }

    /** Last tick whose rounded timestamp is at or before the requested time. */
    public int microsToRawTick(long micros) {
        if (micros <= 0L) return 0;
        int low = 0;
        int high = elapsedMicros.length;
        while (low + 1 < high) {
            int mid = (low + high) >>> 1;
            if (elapsedMicros[mid] <= micros) low = mid;
            else high = mid;
        }
        Point point = points.get(low);
        long remaining = micros - elapsedMicros[low];
        if (remaining >= point.durationTo(Integer.MAX_VALUE)) return Integer.MAX_VALUE;
        // Forward conversion truncates fractions. Include the whole last microsecond.
        long scale = (long) Math.max(1, point.timebase) * Math.max(1, point.tempo);
        long ticks = ((remaining + 1) * scale - 1) / 60000000L;
        return point.rawTick + (int) ticks;
    }

    public static long rawDurationToMicros(int rawDuration, int timebase, int tempo) {
        if (rawDuration <= 0) return 0;
        return (60000000L * rawDuration) / ((long)Math.max(1, timebase) * Math.max(1, tempo));
    }

    public static int durationMilliseconds(int rawDuration, int timebase, int tempo) {
        int tq = 15360000 / Math.max(1, timebase);
        int whole = tq / Math.max(1, tempo);
        int fraction = ((tq % Math.max(1, tempo)) << 8) / Math.max(1, tempo);
        return (((fraction * rawDuration) >>> 8) + (whole * rawDuration)) >>> 8;
    }

    public static final class Point {
        public final int rawTick;
        public final int timebase;
        public final int tempo;
        public final boolean synthetic;

        private long durationTo(int tick) {
            return rawDurationToMicros(tick - rawTick, timebase, tempo);
        }

        public Point(int rawTick, int timebase, int tempo, boolean synthetic) {
            this.rawTick = rawTick;
            this.timebase = timebase;
            this.tempo = tempo;
            this.synthetic = synthetic;
        }
    }
}
