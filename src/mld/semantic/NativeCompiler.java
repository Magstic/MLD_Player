package mld.semantic;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

import mld.decode.DecodedTrack;
import mld.decode.MachineDependentEvent;
import mld.decode.MachineDescriptorMatcher;
import mld.decode.NoteEvent;
import mld.decode.ResourceEvent;
import mld.decode.SystemEvent;
import mld.decode.TrackEvent;
import mld.format.MldDocument;

/** Coordinates semantic state compilation over the scheduled native execution timeline. */
public final class NativeCompiler {
    private static final MachineDescriptorMatcher MACHINE_DESCRIPTORS = new MachineDescriptorMatcher();

    public boolean usesTrackEvents(MldDocument document) {
        return !AudioState.declaresDirectAdat(document);
    }

    public NativeProgram compile(MldDocument document, List<DecodedTrack> decodedTracks) {
        List<String> warnings = new ArrayList<String>();
        Set<String> keys = new LinkedHashSet<String>();
        ContainerRules.emitFirstOnlyWarnings(document, warnings, keys);
        NativeEventScheduler.Execution execution = NativeEventScheduler.schedule(
                usesTrackEvents(document) ? decodedTracks : Collections.<DecodedTrack>emptyList(), warnings);
        int timingWarningIndex = warnings.size();
        TimingState timing = new TimingState();
        MelodyState melody = new MelodyState(Math.max(16, document.trackCount * 4), warnings, keys);
        AudioSemanticState audio = new AudioSemanticState(document, warnings, keys);
        int linearEnd = 0;
        int semanticEnd = 0;
        int order = 0;
        for (TrackEvent event : execution.events) {
            linearEnd = Math.max(linearEnd, event.rawTick);
            semanticEnd = Math.max(semanticEnd, executeEvent(event, order++, melody, audio, timing));
        }
        TimingModel timeline = timing.snapshot();
        if (timeline.points.size() == 1 && timeline.points.get(0).synthetic) {
            warnings.add(timingWarningIndex, "No tempo event observed; inserting native default 125 BPM / timebase 48 point.");
        }
        semanticEnd = Math.max(semanticEnd, melody.flushExpired(Integer.MAX_VALUE));
        audio.advance(Integer.MAX_VALUE);
        linearEnd = Math.max(linearEnd, execution.endRawTick);
        semanticEnd = Math.max(semanticEnd, execution.endRawTick);
        AudioProgram audioProgram = audio.finish();
        NativeLoopPlan nativeLoop = execution.loop.hasInfiniteLoop()
                ? new NativeLoopPlan(document, execution, timeline) : null;
        return new NativeProgram(
                document.trackCount,
                timeline,
                execution.loop,
                melody.finish(),
                audioProgram,
                nativeLoop,
                linearEnd,
                semanticEnd,
                warnings,
                audioProgram.diagnostics);
    }

    static int executeEvent(TrackEvent event, int order, MelodyState melody,
            AudioSemanticState audio, TimingState timing) {
        int end = Math.max(event.rawTick, melody.flushExpired(event.rawTick));
        audio.advance(event.rawTick);
        if (event instanceof NoteEvent) {
            return Math.max(end, melody.processNote((NoteEvent) event, audio));
        }
        if (event instanceof ResourceEvent) {
            audio.handleResource((ResourceEvent) event, order, melody.voiceMap(), timing);
        } else if (event instanceof MachineDependentEvent) {
            applyMachine((MachineDependentEvent) event, order, melody, audio);
        } else if (event instanceof SystemEvent) {
            SystemEvent system = (SystemEvent) event;
            melody.processSystem(system);
            audio.handleSystem(system, order);
            timing.apply(system);
        }
        return end;
    }

    private static void applyMachine(MachineDependentEvent event, int order,
            MelodyState melody, AudioSemanticState audio) {
        byte[] payload = event.copyPayload();
        MachineDescriptorMatcher.Match match = MACHINE_DESCRIPTORS.match(payload);
        if (match != null) {
            MachineSynthCommand command = MachineSynthCommand.decode(event, match, payload);
            if (command != null) {
                melody.processMachine(command);
                return;
            }
        }
        audio.handleMachine(event, match, payload, order);
    }
}
