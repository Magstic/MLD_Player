package audio;

import java.util.List;

import mld.semantic.AudioProgram;
import mld.semantic.NativeLoopRuntime;
import mld.semantic.NativeProgram;

/** Continues PCM playback across parser cycles whose audio state can change. */
final class NativePcmLoop {
    private final NativeProgram program;
    private final SynthPass.Loop loopSynth;
    private SampledVoiceScheduler scheduler;
    private SynthPass synth;
    private NativeLoopRuntime runtime;
    private NativeLoopRuntime.Cycle cycle;
    private List<AudioProgram.AudioAction> actions;
    private List<AudioProgram.ResourceEventState> resourceEvents;
    private Auxiliary3dTimeline spatial;
    private MelodyActivity melody;
    private int actionIndex;
    private int resourceEventIndex;
    private long previousWindowStart;
    private long nextCycleMicros;

    NativePcmLoop(NativeProgram program, SynthPass.Loop loopSynth) {
        this.program = program;
        this.loopSynth = loopSynth;
        reset();
    }

    synchronized void mix(MfiAudioMixer.Buses buses, long start, long end, long firstVoiceMicros) {
        if (start < previousWindowStart
                || (synth != null && !synth.canContinue(start, firstVoiceMicros))) {
            reset();
        }
        previousWindowStart = start;
        long scheduleEnd = end;
        if (synth != null) {
            int block = SynthEvent.BLOCK_FRAMES;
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
        melody.discardBefore(AudioPlaybackSource.frameToMicrosCeil(start, AudioPlaybackSource.NATIVE_SAMPLE_RATE));
        buses.balanceSamples(melody, start, 0L, 1);
        scheduler.mix(buses, start, end, firstVoiceMicros);
        if (synth != null) synth.mix(buses, start, end, firstVoiceMicros);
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
        scheduler = new SampledVoiceScheduler(program.audio.globalSampledLevel, true);
        runtime = null;
        cycle = null;
        actions = program.audio.executionActions;
        if (loopSynth != null) {
            synth = loopSynth.start(false);
            synth.addEvents(program, 0L, program.nativeLoop.initialEndRawTick());
        }
        resourceEvents = program.audio.resourceEvents;
        spatial = new Auxiliary3dTimeline();
        actionIndex = 0;
        resourceEventIndex = 0;
        previousWindowStart = 0L;
        nextCycleMicros = program.nativeLoop.initialEndMicros();
        melody = new MelodyActivity();
        melody.append(program.melody.noteActions, program.nativeLoop.initialEndRawTick(), this::actionMicros);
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
        if (synth != null) synth.addEvents(cycle.program, cycle.transportStartMicros, Integer.MAX_VALUE);
        resourceEvents = cycle.program.audio.resourceEvents;
        actionIndex = 0;
        resourceEventIndex = 0;
        nextCycleMicros = cycle.transportEndMicros;
        melody.append(cycle.program.melody.noteActions, Integer.MAX_VALUE, this::actionMicros);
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
