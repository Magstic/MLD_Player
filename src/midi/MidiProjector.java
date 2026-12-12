package midi;

import java.util.ArrayList;
import java.util.List;

import mld.semantic.NativeProgram;

/**
 * Projects authoritative native MLD semantics onto the current host MIDI approximation.
 */
public final class MidiProjector {

    public MidiPlan project(NativeProgram program) {
        if (program == null) throw new IllegalArgumentException("Native program is required.");
        List<String> warnings = new ArrayList<String>();
        MidiTimingMapper timing = new MidiTimingMapper(program.timing);
        MidiPlan.LoopInfo loop = timing.projectLoop(program.loop);
        MidiProjectionState.Result projection = new MidiProjectionState(timing, warnings).project(program);
        // Held notes can outlast the precompiled passes. Finish their controller
        // ramps before the live projector takes over at the next cycle boundary.
        long mixEnd = program.nativeLoop == null ? projection.totalMidiTicks
                : timing.rawToMidiTick(program.nativeLoop.initialEndRawTick());
        MidiLaneMapper.Result mapped = MidiLaneMapper.finalizeOutput(
                program.sourceTrackCount,
                program.melody.copyFinalVoiceMap(),
                projection.laneTracker,
                projection.notes,
                projection.controls,
                timing.tempoPoints(),
                loop,
                mixEnd,
                warnings);
        return new MidiPlan(timing.tempoPoints(), loop, mapped.outputChannels,
                mapped.notes, mapped.mappedControls, Math.max(projection.totalMidiTicks, mapped.totalMidiTicks), warnings);
    }
}
