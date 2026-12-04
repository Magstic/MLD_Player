package playback;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.TreeSet;

import mld.semantic.LoopModel;
import mld.semantic.NativeLoopRuntime;
import mld.semantic.TimingModel;

/** Pure shared-transport policy in microseconds for MIDI and PCM participants. */
final class TransportTimeline {
    final boolean infinite;
    final boolean hasLoopRegion;
    final boolean nativeLoop;
    final long loopStartMicros;
    final long loopEndMicros;
    final long loopBodyMicros;
    final long baseDurationMicros;
    final long totalDurationMicros;
    final int totalPasses;
    private final LoopPlayhead playhead;
    private final LoopModel loop;
    private volatile NativeLoopRuntime.Cycle observedNativeCycle;
    private volatile long observedNativeCycleNumber = 2L;

    private TransportTimeline(
            boolean infinite,
            boolean hasLoopRegion,
            boolean nativeLoop,
            long loopStartMicros,
            long loopEndMicros,
            long baseDurationMicros,
            long totalDurationMicros,
            int totalPasses,
            TimingModel timing,
            LoopModel loop) {
        this.infinite = infinite;
        this.hasLoopRegion = hasLoopRegion;
        this.nativeLoop = nativeLoop;
        this.loopStartMicros = Math.max(0L, loopStartMicros);
        this.loopEndMicros = Math.max(this.loopStartMicros, loopEndMicros);
        this.loopBodyMicros = Math.max(1L, this.loopEndMicros - this.loopStartMicros);
        this.baseDurationMicros = Math.max(1L, baseDurationMicros);
        this.totalDurationMicros = infinite ? Long.MAX_VALUE : Math.max(1L, totalDurationMicros);
        this.totalPasses = totalPasses;
        this.loop = loop;
        playhead = loop != null && timing != null && loop.hasNativeLoops()
                ? new LoopPlayhead(timing, loop, nativeLoop ? this.loopEndMicros : this.baseDurationMicros) : null;
    }

    static TransportTimeline from(PlaybackContent content, int requestedLoopCount) {
        long midiDuration = content.midiDurationMicros();
        long audioDuration = content.audio == null ? 0L : content.audio.getLinearDurationMicros();
        long baseDuration = Math.max(1L, Math.max(midiDuration, audioDuration));

        TimingModel timing = content.program == null ? null : content.program.timing;
        LoopModel loop = content.program == null ? null : content.program.loop;
        if (loop != null && loop.hasInfiniteLoop() && timing != null) {
            LoopModel.InfiniteRegion region = loop.infiniteRegion;
            long start = timing.rawTickToMicros(region.loopStartRawTick);
            long end = timing.rawTickToMicros(region.loopEndRawTick);
            if (end <= start) end = start + 1L;
            return new TransportTimeline(
                    true,
                    true,
                    true,
                    start,
                    end,
                    Math.max(baseDuration, end),
                    Long.MAX_VALUE,
                    -1,
                    timing,
                    loop);
        }

        if (requestedLoopCount < 0) {
            return new TransportTimeline(
                    true,
                    true,
                    false,
                    0L,
                    baseDuration,
                    baseDuration,
                    Long.MAX_VALUE,
                    -1,
                    timing,
                    loop);
        }
        if (requestedLoopCount > 0) {
            int passes = requestedLoopCount + 1;
            long total = safeMultiply(baseDuration, passes);
            if (content.audio != null) {
                total = Math.max(total, content.audio.transportDurationMicros(requestedLoopCount, baseDuration));
            }
            return new TransportTimeline(
                    false,
                    true,
                    false,
                    0L,
                    baseDuration,
                    baseDuration,
                    total,
                    passes,
                    timing,
                    loop);
        }
        return new TransportTimeline(
                false,
                false,
                false,
                0L,
                baseDuration,
                baseDuration,
                baseDuration,
                1,
                timing,
                loop);
    }

    long midiPositionMicros(long transportMicros) {
        long position = Math.max(0L, transportMicros);
        return hasLoopRegion ? sourcePositionMicros(position) : position;
    }

    long pollSleepMillis(long transportMicros, long defaultMillis) {
        if (!hasLoopRegion || defaultMillis <= 1L) return Math.max(1L, defaultMillis);
        long position = Math.max(0L, transportMicros);
        long nextBoundary;
        if (nativeLoop) {
            NativeLoopRuntime.Cycle cycle = observedNativeCycle;
            if (cycle != null && position >= cycle.transportStartMicros
                    && position < cycle.transportEndMicros) {
                nextBoundary = cycle.transportEndMicros;
            } else {
                long pass = position < loopStartMicros
                        ? -1L : (position - loopStartMicros) / loopBodyMicros;
                nextBoundary = pass < 0L
                        ? loopStartMicros
                        : safeAdd(loopStartMicros, safeMultiply(pass + 1L, loopBodyMicros));
            }
        } else {
            long pass = position / baseDurationMicros;
            nextBoundary = safeMultiply(pass + 1L, baseDurationMicros);
        }
        long remainingMicros = Math.max(0L, nextBoundary - position);
        long boundaryMillis = Math.max(1L, (remainingMicros + 999L) / 1000L);
        return Math.max(1L, Math.min(defaultMillis, boundaryMillis));
    }

    PlaybackMonitor.Progress progress(long transportMicros, boolean finalFrame) {
        long position = Math.max(0L, transportMicros);
        if (!infinite) {
            position = Math.min(position, totalDurationMicros);
            if (finalFrame) position = totalDurationMicros;
        }
        long displayTotal = infinite && nativeLoop ? loopEndMicros
                : (infinite ? baseDurationMicros : totalDurationMicros);
        long displayPosition;
        double fraction;
        if (playhead != null) {
            displayTotal = playhead.durationMicros();
            displayPosition = !infinite && position >= totalDurationMicros ? displayTotal
                    : playhead.displayMicros(midiPositionMicros(position));
            fraction = (double) displayPosition / displayTotal;
        } else if (infinite) {
            long source = sourcePositionMicros(position);
            displayPosition = Math.max(0L, source);
            fraction = (double) Math.min(displayPosition, displayTotal) / (double) displayTotal;
        } else {
            displayPosition = position;
            fraction = (double) position / (double) Math.max(1L, totalDurationMicros);
        }
        fraction = Math.max(0.0, Math.min(1.0, fraction));
        return new PlaybackMonitor.Progress(
                displayPosition,
                Math.max(1L, displayTotal),
                fraction,
                label(position, finalFrame));
    }

    long seekTargetMicros(double fraction) {
        long range = playhead == null ? seekRangeMicros() : playhead.durationMicros();
        long target = Math.round(Math.max(0.0, Math.min(1.0, fraction)) * range);
        if (!infinite && target == range) return totalDurationMicros;
        if (infinite) target = Math.min(target, range - 1L);
        return playhead == null ? target : playhead.seekMicros(target);
    }

    private long seekRangeMicros() {
        if (!infinite) return totalDurationMicros;
        return nativeLoop ? loopEndMicros : baseDurationMicros;
    }

    List<Double> loopMarkerFractions() {
        if (playhead == null) return Collections.emptyList();
        TreeSet<Long> points = new TreeSet<Long>();
        for (LoopModel.Activation activation : loop.activations) {
            points.add(playhead.displayAtTick(activation.sourceStartRawTick));
            points.add(playhead.displayAtTick(activation.sourceEndRawTick));
        }
        long range = playhead.durationMicros();
        List<Double> markers = new ArrayList<Double>(points.size());
        for (long point : points) {
            if (point <= range) markers.add((double) point / range);
        }
        return markers;
    }

    boolean isComplete(long transportMicros) {
        return !infinite && transportMicros >= totalDurationMicros;
    }

    void observeNativeCycle(NativeLoopRuntime.Cycle cycle) {
        if (!nativeLoop || cycle == null) return;
        NativeLoopRuntime.Cycle previous = observedNativeCycle;
        if (previous == null || cycle.transportStartMicros > previous.transportStartMicros) {
            observedNativeCycleNumber++;
        }
        observedNativeCycle = cycle;
    }

    void resetNativeCycle() {
        observedNativeCycle = null;
        observedNativeCycleNumber = 2L;
    }

    String describeLoop() {
        if (!hasLoopRegion) return "once";
        if (infinite) return "infinite";
        return totalPasses <= 1 ? "once" : totalPasses + " passes";
    }

    private long sourcePositionMicros(long position) {
        if (!hasLoopRegion) return position;
        if (nativeLoop) {
            if (position < loopStartMicros) return position;
            NativeLoopRuntime.Cycle cycle = observedNativeCycle;
            if (cycle != null && position >= cycle.transportStartMicros
                    && position < cycle.transportEndMicros) {
                long duration = Math.max(1L, cycle.transportEndMicros - cycle.transportStartMicros);
                long phase = position - cycle.transportStartMicros;
                return loopStartMicros + (phase * loopBodyMicros) / duration;
            }
            return loopStartMicros + ((position - loopStartMicros) % loopBodyMicros);
        }
        if (!infinite && position >= totalDurationMicros) return -1L;
        return position % baseDurationMicros;
    }

    private String label(long position, boolean finalFrame) {
        if (!hasLoopRegion) return "play";
        if (nativeLoop) {
            if (position < loopStartMicros && !finalFrame) return "intro";
            NativeLoopRuntime.Cycle cycle = observedNativeCycle;
            if (cycle != null && position >= cycle.transportStartMicros
                    && position < cycle.transportEndMicros) {
                return "loop " + Math.min(Integer.MAX_VALUE, observedNativeCycleNumber) + "/inf";
            }
            long relative = Math.max(0L, position - loopStartMicros);
            long pass = (relative / loopBodyMicros) + 1L;
            return "loop " + Math.min(Integer.MAX_VALUE, pass) + "/inf";
        }
        int pass = (int) Math.min(Integer.MAX_VALUE, position / baseDurationMicros) + 1;
        if (!infinite) pass = Math.min(pass, Math.max(1, totalPasses));
        return "pass " + pass + "/" + (infinite ? "inf" : String.valueOf(Math.max(1, totalPasses)));
    }

    private static long safeMultiply(long left, long right) {
        if (left == 0L || right == 0L) return 0L;
        if (left > Long.MAX_VALUE / right) return Long.MAX_VALUE;
        return left * right;
    }

    private static long safeAdd(long left, long right) {
        if (right > 0L && left > Long.MAX_VALUE - right) return Long.MAX_VALUE;
        return left + right;
    }
}
