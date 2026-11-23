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

    TimingModel(List<Point> points) {
        this.points = Collections.unmodifiableList(new ArrayList<Point>(points));
    }

    public long rawTickToMicros(int rawTick) {
        return rawIntervalToMicros(0, rawTick);
    }

    /** Integrates elapsed time with the starting tick as the rounding origin. */
    public long rawIntervalToMicros(int startRawTick, int endRawTick) {
        if (endRawTick <= startRawTick) return 0L;
        long micros = 0;
        Point current = points.get(0);
        int currentRaw = startRawTick;
        for (int i = 1; i < points.size(); i++) {
            Point next = points.get(i);
            if (next.rawTick > endRawTick) break;
            if (next.rawTick > currentRaw) {
                micros += rawDurationToMicros(next.rawTick - currentRaw, current.timebase, current.tempo);
                currentRaw = next.rawTick;
            }
            current = next;
        }
        micros += rawDurationToMicros(endRawTick - currentRaw, current.timebase, current.tempo);
        return micros;
    }

    /** Inverse of the executed raw-tick clock, used for transport presentation. */
    public int microsToRawTick(long micros) {
        if (micros <= 0L) return 0;
        long remaining = micros;
        Point current = points.get(0);
        int currentRaw = 0;
        for (int i = 1; i < points.size(); i++) {
            Point next = points.get(i);
            int rawDelta = Math.max(0, next.rawTick - currentRaw);
            long segmentMicros = rawDurationToMicros(rawDelta, current.timebase, current.tempo);
            if (remaining < segmentMicros) {
                return normalizeInverse(micros, safeRawAdd(currentRaw, microsToRawDuration(
                        remaining, current.timebase, current.tempo)));
            }
            remaining -= segmentMicros;
            currentRaw = next.rawTick;
            current = next;
        }
        return normalizeInverse(micros, safeRawAdd(currentRaw, microsToRawDuration(
                remaining, current.timebase, current.tempo)));
    }

    private int normalizeInverse(long micros, int candidate) {
        int raw = Math.max(0, candidate);
        while (raw < Integer.MAX_VALUE && rawTickToMicros(raw + 1) <= micros) raw++;
        while (raw > 0 && rawTickToMicros(raw) > micros) raw--;
        return raw;
    }

    private static int microsToRawDuration(long micros, int timebase, int tempo) {
        if (micros <= 0L) return 0;
        long scale = (long) Math.max(1, timebase) * Math.max(1, tempo);
        if (micros > Long.MAX_VALUE / scale) return Integer.MAX_VALUE;
        long raw = (micros * scale) / 60000000L;
        return raw > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) raw;
    }

    private static int safeRawAdd(int left, int right) {
        long sum = (long) left + right;
        return sum > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) sum;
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

        public Point(int rawTick, int timebase, int tempo, boolean synthetic) {
            this.rawTick = rawTick;
            this.timebase = timebase;
            this.tempo = tempo;
            this.synthetic = synthetic;
        }
    }
}
