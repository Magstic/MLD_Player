package audio;

import java.util.ArrayList;
import java.util.List;

import mld.semantic.AudioProgram.ResourceEventState;

/** Positions of the eight mono auxiliary buses on the native output block clock. */
final strictfp class Auxiliary3dTimeline {
    static final int SOURCE_COUNT = 8;
    static final int BLOCK_FRAMES = 4096;
    private static final long BLOCK_MICROS = 128000L;
    private static final double RADIANS_PER_DEGREE = 0.01745329251944444;
    private static final float MIN_DISTANCE = 0.6f;
    private static final float MAX_DISTANCE = 12.75f;

    private final Source[] sources;
    private final long repeatStart;
    private final long repeatDuration;
    private final int repeatPasses;

    Auxiliary3dTimeline() {
        this(new Source[SOURCE_COUNT], 0L, 0L, 1);
    }

    private Auxiliary3dTimeline(Source[] sources, long repeatStart, long repeatDuration, int repeatPasses) {
        this.sources = sources;
        this.repeatStart = repeatStart;
        this.repeatDuration = repeatDuration;
        this.repeatPasses = repeatPasses;
    }

    Auxiliary3dTimeline repeating(long startMicros, long durationMicros, int passes) {
        return new Auxiliary3dTimeline(sources, startMicros, durationMicros, passes);
    }

    boolean isEmpty() {
        for (Source source : sources) {
            if (source != null) return false;
        }
        return true;
    }

    void add(ResourceEventState event, long micros) {
        int index = event.auxiliary3dSourceIndex;
        if (!event.auxiliary3dDispatchCandidate || index >= SOURCE_COUNT) return;
        int steps = event.auxiliary3dDurationMs * AudioPlaybackSource.NATIVE_SAMPLE_RATE
                / (1000 * BLOCK_FRAMES) + 1;
        if (steps <= 0) return;
        if (sources[index] == null) sources[index] = new Source();
        double distance = event.auxiliary3dDistanceRaw * 0.05;
        double azimuth = event.auxiliary3dAngleA * RADIANS_PER_DEGREE;
        double elevation = event.auxiliary3dAngleB * RADIANS_PER_DEGREE;
        double horizontal = StrictMath.cos(elevation);
        sources[index].moves.add(new Move(micros, steps,
                (float)(StrictMath.sin(azimuth) * horizontal * distance),
                (float)(StrictMath.sin(elevation) * distance),
                (float)(StrictMath.cos(azimuth) * horizontal * distance)));
    }

    void discardBefore(long frame) {
        long cutoff = blockMicros(frame);
        for (Source source : sources) {
            if (source == null) continue;
            int discard = source.lowerBound(cutoff) - 2;
            if (discard > 0) source.moves.subList(0, discard).clear();
        }
    }

    void gainsAt(long block, long seekMicros, Gains[] gains) {
        long cutoff = AudioPlaybackSource.safeMultiply(block, BLOCK_MICROS);
        for (int bus = 0; bus < sources.length; bus++) {
            Source source = sources[bus];
            if (source == null) continue;
            Occurrence current = latest(source, cutoff);
            gains[bus] = current == null || current.micros < seekMicros
                    ? null : current.gains(block, seekMicros);
        }
    }

    private Occurrence latest(Source source, long cutoff) {
        long shift = 0L;
        long previousShift = 0L;
        int previous = -1;
        int index;
        if (repeatDuration > 0L && cutoff > repeatStart) {
            int first = source.lowerBound(repeatStart);
            int limit = source.lowerBound(AudioPlaybackSource.safeAdd(repeatStart, repeatDuration));
            index = first - 1;
            if (first < limit) {
                long pass = (cutoff - 1L - repeatStart) / repeatDuration;
                if (repeatPasses >= 0) pass = Math.min(pass, repeatPasses - 1L);
                shift = pass * repeatDuration;
                index = Math.min(limit, source.lowerBound(cutoff - shift)) - 1;
                if (index < first && pass > 0L) {
                    pass--;
                    shift -= repeatDuration;
                    index = limit - 1;
                }
                if (index == first && pass > 0L) {
                    previous = limit - 1;
                    previousShift = shift - repeatDuration;
                } else if (index > first) {
                    previousShift = shift;
                }
            }
        } else {
            index = source.lowerBound(cutoff) - 1;
        }
        if (index < 0) return null;
        if (previous < 0) previous = index - 1;
        Move move = source.moves.get(index);
        Move predecessor = previous < 0 ? null : source.moves.get(previous);
        return new Occurrence(move, move.micros + shift, predecessor, previousShift);
    }

    private static long blockMicros(long frame) {
        return AudioPlaybackSource.safeMultiply(frame / BLOCK_FRAMES, BLOCK_MICROS);
    }

    static final class Gains {
        final double left;
        final double right;

        Gains(double left, double right) {
            this.left = left;
            this.right = right;
        }
    }

    private static final class Source {
        final List<Move> moves = new ArrayList<Move>();

        int lowerBound(long micros) {
            int start = 0;
            int end = moves.size();
            while (start < end) {
                int mid = (start + end) >>> 1;
                if (moves.get(mid).micros < micros) start = mid + 1;
                else end = mid;
            }
            return start;
        }
    }

    private static final class Move {
        final long micros;
        final int steps;
        final float x;
        final float y;
        final float z;

        Move(long micros, int steps, float x, float y, float z) {
            this.micros = micros;
            this.steps = steps;
            this.x = x;
            this.y = y;
            this.z = z;
        }
    }

    private static final class Occurrence {
        final Move move;
        final long micros;
        final Move previous;
        final long previousShift;

        Occurrence(Move move, long micros, Move previous, long previousShift) {
            this.move = move;
            this.micros = micros;
            this.previous = previous;
            this.previousShift = previousShift;
        }

        Gains gains(long block, long seekMicros) {
            long step = block - micros / BLOCK_MICROS;
            float x = move.x;
            float y = move.y;
            float z = move.z;
            if (step < move.steps) {
                boolean resume = previous != null && previous.micros + previousShift >= seekMicros;
                x = advance(resume ? previous.x : 0f, x, (int)step, move.steps);
                y = advance(resume ? previous.y : 0f, y, (int)step, move.steps);
                z = advance(resume ? previous.z : 0f, z, (int)step, move.steps);
            }
            double distance = StrictMath.sqrt((double)x * x + (double)y * y + (double)z * z);
            double side = distance == 0.0 ? 0.0 : StrictMath.asin(x / distance) / StrictMath.PI;
            double attenuation = MIN_DISTANCE / Math.max(MIN_DISTANCE, Math.min(MAX_DISTANCE, distance));
            return new Gains(attenuation * StrictMath.sqrt(0.5 - side),
                    attenuation * StrictMath.sqrt(0.5 + side));
        }

        private static float advance(float from, float to, int step, int total) {
            float increment = (float)(((double)to - from) / total);
            for (int i = 0; i < step; i++) from += increment;
            return from;
        }
    }
}
