package audio;

import java.util.ArrayList;
import java.util.List;

import mld.semantic.AudioProgram;
import mld.semantic.NativeLoopRuntime;
import mld.semantic.NativeProgram;

/** Continues PCM playback across parser cycles whose audio state can change. */
final class NativePcmLoop {
    private final NativeProgram program;
    private final AudioRenderer.SynthBackend synth;
    private SampledVoiceScheduler scheduler;
    private NormalSynthRenderer normalSynth;
    private FtSynthRenderer ftSynth;
    private NativeLoopRuntime runtime;
    private NativeLoopRuntime.Cycle cycle;
    private List<AudioProgram.AudioAction> actions;
    private List<AudioProgram.ResourceEventState> resourceEvents;
    private Auxiliary3dTimeline spatial;
    private int actionIndex;
    private int resourceEventIndex;
    private long previousWindowStart;
    private long nextCycleMicros;

    NativePcmLoop(NativeProgram program, AudioRenderer.SynthBackend synth) {
        this.program = program;
        this.synth = synth;
        reset();
    }

    synchronized void mix(MfiAudioMixer.Buses buses, long start, long end, long firstVoiceMicros) {
        if (start < previousWindowStart) reset();
        previousWindowStart = start;
        long scheduleEnd = end;
        if (synth != AudioRenderer.SynthBackend.NONE) {
            int block = NormalSynthVoice.BLOCK_FRAMES;
            // A synth event at the end of a block must be queued before that block is rendered.
            scheduleEnd = AudioPlaybackSource.safeAdd(end, (block - end % block) % block + 1);
        }
        collectSpatialEvents(scheduleEnd);
        while (true) {
            if (actionIndex == actions.size()) {
                if (frameAt(nextCycleMicros) >= scheduleEnd) break;
                advanceCycle();
                collectSpatialEvents(scheduleEnd);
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
            if (frame >= scheduleEnd) break;
            scheduler.discardBefore(Math.min(start, frame));
            scheduler.apply(action, micros);
            actionIndex++;
        }
        scheduler.discardBefore(start);
        scheduler.mix(buses, start, end, firstVoiceMicros);
        if (normalSynth != null) normalSynth.mix(buses, start, end, firstVoiceMicros);
        if (ftSynth != null) ftSynth.mix(buses, start, end, firstVoiceMicros);
        if (!spatial.isEmpty()) {
            spatial.discardBefore(start);
            buses.positionAuxiliary(spatial, start, firstVoiceMicros);
        }
    }

    private void collectSpatialEvents(long end) {
        while (resourceEventIndex < resourceEvents.size()) {
            AudioProgram.ResourceEventState event = resourceEvents.get(resourceEventIndex);
            if (event.auxiliary3dDispatchCandidate) {
                long micros = cycle == null ? actionMicros(event.rawTick)
                        : cycle.transportMicrosAtRawTick(event.rawTick);
                if (frameAt(micros) >= end) break;
                spatial.add(event, micros);
            }
            resourceEventIndex++;
        }
    }

    private void reset() {
        scheduler = new SampledVoiceScheduler(program.audio.globalSampledLevel);
        runtime = null;
        cycle = null;
        actions = program.audio.executionActions;
        if (synth == AudioRenderer.SynthBackend.NORMAL) {
            normalSynth = new NormalSynthRenderer(new ArrayList<AudioPlaybackSource.Voice>());
            normalSynth.enqueue(program, 0L, program.nativeLoop.initialEndRawTick());
        } else if (synth == AudioRenderer.SynthBackend.FT) {
            ftSynth = new FtSynthRenderer(new ArrayList<AudioPlaybackSource.Voice>());
            ftSynth.addEvents(program, 0L, program.nativeLoop.initialEndRawTick());
        }
        resourceEvents = program.audio.resourceEvents;
        spatial = new Auxiliary3dTimeline();
        actionIndex = 0;
        resourceEventIndex = 0;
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
        if (normalSynth != null) normalSynth.enqueue(cycle.program, cycle.transportStartMicros, Integer.MAX_VALUE);
        if (ftSynth != null) ftSynth.addEvents(cycle.program, cycle.transportStartMicros, Integer.MAX_VALUE);
        resourceEvents = cycle.program.audio.resourceEvents;
        actionIndex = 0;
        resourceEventIndex = 0;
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
