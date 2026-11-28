package audio;

import java.util.List;

import mld.semantic.AudioProgram;
import mld.semantic.NativeLoopRuntime;
import mld.semantic.NativeProgram;

/** Continues sampled playback across parser cycles whose audio state can change. */
final class NativeSampledLoop {
    private final NativeProgram program;
    private SampledVoiceScheduler scheduler;
    private NativeLoopRuntime runtime;
    private NativeLoopRuntime.Cycle cycle;
    private List<AudioProgram.AudioAction> actions;
    private int actionIndex;
    private long previousWindowStart;
    private long nextCycleMicros;

    NativeSampledLoop(NativeProgram program) {
        this.program = program;
        reset();
    }

    synchronized void mix(MfiAudioMixer.Buses buses, long start, long end, long firstVoiceMicros) {
        if (start < previousWindowStart) reset();
        previousWindowStart = start;
        while (true) {
            if (actionIndex == actions.size()) {
                if (frameAt(nextCycleMicros) >= end) break;
                advanceCycle();
                continue;
            }
            AudioProgram.AudioAction action = actions.get(actionIndex);
            if (cycle == null && action.rawTick > program.nativeLoop.initialEndRawTick()) {
                // These are gate expirations generated for the linear export tail.
                actionIndex = actions.size();
                continue;
            }
            long micros = actionMicros(action.rawTick);
            long frame = frameAt(micros);
            if (frame >= end) break;
            scheduler.discardBefore(Math.min(start, frame));
            scheduler.apply(action, micros);
            actionIndex++;
        }
        scheduler.discardBefore(start);
        scheduler.mix(buses, start, end, firstVoiceMicros);
    }

    private void reset() {
        scheduler = new SampledVoiceScheduler(program.audio.globalSampledLevel);
        runtime = null;
        cycle = null;
        actions = program.audio.executionActions;
        actionIndex = 0;
        previousWindowStart = 0L;
        nextCycleMicros = program.nativeLoop.initialEndMicros();
    }

    private void advanceCycle() {
        if (runtime == null) runtime = program.nativeLoop.openRuntime();
        NativeLoopRuntime.Cycle next = runtime.nextCycle();
        try {
            SampledVoiceScheduler.requireSupported(next.program.audio);
        } catch (IllegalArgumentException e) {
            reset();
            throw e;
        }
        cycle = next;
        actions = cycle.program.audio.executionActions;
        actionIndex = 0;
        nextCycleMicros = cycle.transportEndMicros;
    }

    private long actionMicros(int rawTick) {
        if (cycle != null) return cycle.transportMicrosAtRawTick(cycle.rawStartTick + rawTick);
        if (rawTick == program.nativeLoop.initialEndRawTick()) return nextCycleMicros;
        return AudioPlaybackSource.playbackMicrosAt(program, rawTick);
    }

    private static long frameAt(long micros) {
        return AudioPlaybackSource.microsToFrameFloor(micros, AudioPlaybackSource.NATIVE_SAMPLE_RATE);
    }
}
