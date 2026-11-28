package mld.semantic;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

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

    public NativeLoopRuntime openRuntime() {
        return new NativeLoopRuntime(
                document, initialEvents, repeatEvents, loop, initialEndRawTick, initialEndMicros);
    }

    /** True when the compiled proof-cycle PCM projection is safe to repeat unchanged. */
    public boolean isPcmTemplatePeriodic(NativeProgram program) {
        if (program == null || program.nativeLoop != this) return false;
        NativeLoopRuntime runtime = openRuntime();
        String initialState = runtime.stateFingerprint();
        NativeLoopRuntime.Cycle next = runtime.nextCycle();
        if (!initialState.equals(runtime.stateFingerprint())) return false;

        LoopModel.InfiniteRegion region = loop.infiniteRegion;
        long proofDuration = program.timing.rawIntervalToMicros(
                region.parserCycleStartRawTick, region.parserCycleEndRawTick);
        if (proofDuration != next.transportEndMicros - next.transportStartMicros) return false;

        List<String> proofActions = new ArrayList<String>();
        for (AudioProgram.AudioAction action : program.audio.executionActions) {
            if (action.rawTick >= region.parserCycleStartRawTick
                    && action.rawTick < region.parserCycleEndRawTick) {
                long phaseMicros = program.timing.rawIntervalToMicros(
                        region.parserCycleStartRawTick, action.rawTick);
                proofActions.add(actionSignature(action, phaseMicros));
            }
        }
        List<String> nextActions = new ArrayList<String>();
        for (AudioProgram.AudioAction action : next.program.audio.executionActions) {
            nextActions.add(actionSignature(action, next.localTiming.rawTickToMicros(action.rawTick)));
        }
        return proofActions.equals(nextActions)
                && auxiliary3dSignature(program.audio.resourceEvents, program.timing,
                        region.parserCycleStartRawTick, region.parserCycleEndRawTick, 0)
                        .equals(auxiliary3dSignature(next.program.audio.resourceEvents, next.localTiming,
                                next.rawStartTick, next.rawEndTick, next.rawStartTick));
    }

    private static List<String> auxiliary3dSignature(
            List<AudioProgram.ResourceEventState> events, TimingModel timing, int start, int end,
            int timingOffset) {
        List<String> signature = new ArrayList<String>();
        for (AudioProgram.ResourceEventState event : events) {
            if (!event.auxiliary3dDispatchCandidate || event.rawTick < start || event.rawTick >= end) continue;
            long micros = timing.rawIntervalToMicros(start - timingOffset, event.rawTick - timingOffset);
            signature.add(micros + "|" + event.auxiliary3dSourceIndex + "|" + event.auxiliary3dDistanceRaw
                    + "|" + event.auxiliary3dAngleA + "|" + event.auxiliary3dAngleB
                    + "|" + event.auxiliary3dDurationMs);
        }
        return signature;
    }

    private static String actionSignature(AudioProgram.AudioAction action, long phaseMicros) {
        return phaseMicros + "|" + action.sourceKind + "|" + action.kind + "|"
                + action.sourceTrack + "|" + action.eventIndex + "|"
                + action.descriptorIndex + "|" + action.handlerId + "|"
                + action.logicalChannel + "|" + action.slot + "|"
                + action.resourceIndex + "|" + action.linkedCatalogIndex + "|"
                + action.audioType + "|" + action.operation + "|"
                + action.formatCode + "|" + action.sampleRate + "|"
                + action.codedBits + "|" + action.channelCount + "|"
                + action.controlFlag + "|" + action.durationByteCount + "|"
                + action.durationMs + "|" + action.value + "|"
                + action.cacheAware + "|" + action.phaseGated + "|"
                + action.layeredStartEligible + "|" + action.rendererSupport + "|"
                + action.layeredEffect + "|" + action.monolithicEffect + "|"
                + action.followsChannelRoute + "|"
                + java.util.Base64.getEncoder().encodeToString(action.copyEncodedPayload());
    }

    private static List<TrackEvent> immutable(List<TrackEvent> events) {
        return Collections.unmodifiableList(new ArrayList<TrackEvent>(events));
    }
}
