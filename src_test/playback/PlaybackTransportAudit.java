package playback;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.Consumer;

import javax.sound.midi.MetaMessage;
import javax.sound.midi.MidiEvent;
import javax.sound.midi.MidiMessage;
import javax.sound.midi.MidiSystem;
import javax.sound.midi.Sequence;
import javax.sound.midi.ShortMessage;
import javax.sound.midi.SysexMessage;
import javax.sound.midi.Track;

import audio.AudioPcmTimeline;
import audio.AudioPlaybackSource;
import audio.AudioRenderer;
import audio.StereoPcm;
import midi.MidiPlan;
import midi.MidiProjector;
import midi.MidiSequenceEncoder;
import midi.StandardMidiFile;
import midi.TimedMidiEvent;
import mld.decode.DecodedTrack;
import mld.decode.MachineDependentEvent;
import mld.decode.NoteEvent;
import mld.decode.SystemEvent;
import mld.decode.TrackDecoder;
import mld.decode.TrackEvent;
import mld.format.MldDocument;
import mld.semantic.NativeCompiler;
import mld.semantic.NativeLoopRuntime;
import mld.semantic.NativeProgram;

/** Deterministic shared-clock, loop, and PCM mapping audit without hardware output. */
public final class PlaybackTransportAudit {
    public static void main(String[] args) throws Exception {
        auditMonotonicPauseClock();
        auditPollDelayAccountsForElapsedWork();
        auditDispatchBeforeNativeCycleProjection();
        auditStandardMidiPlayback();
        auditFiniteNativeLoopTimeline();
        auditInfiniteNativeLoopTimeline();
        auditNativeLoopProgressRewinds();
        auditChangingLoopTempo();
        auditNestedLoopPlayhead();
        auditWholeProgramRepeatTimeline();
        auditPcmLoopFrameMapping();
        auditEvolvingNativeLoopPcmUsesCycleTime();
        auditPreLoopVoiceTailIsNotRepeated();
        auditLoopVoiceTailCrossesPassBoundary();
        auditPcmOnlyWholeRepeatIncludesTail();
        auditMixedWholeRepeatBoundaryRestart();
        auditSynthNoteOwnershipAcrossNativeLoop(true);
        auditSynthNoteOwnershipAcrossNativeLoop(false);
        auditPauseResumeRestoresHeldNotes();
        auditMidiSeek();
        auditPcmSeek();
        auditSameTickStopAndReset();
        auditSessionResetTiming();
        auditLiveMixTiming();
        auditMixTempoChange();
        auditMixPlaybackParity();
        auditLoopMixTiming();
        auditNativeInfiniteDirectRepeat();
        auditLateNativeLoopRebuildsCurrentState();
        System.out.println("PlaybackTransportAudit: PASS");
    }

    private static void auditStandardMidiPlayback() throws Exception {
        Sequence input = new Sequence(Sequence.PPQ, 96);
        Track tempoTrack = input.createTrack();
        MetaMessage tempo = new MetaMessage();
        tempo.setMessage(0x51, new byte[] {0x03, (byte) 0xD0, (byte) 0x90}, 3);
        tempoTrack.add(new MidiEvent(tempo, 96));
        Track melody = input.createTrack();
        SysexMessage sysex = new SysexMessage();
        byte[] reset = {(byte) 0xF0, 0x7E, 0x7F, 0x09, 1, (byte) 0xF7};
        sysex.setMessage(reset, reset.length);
        melody.add(new MidiEvent(sysex, 0));
        ShortMessage program = new ShortMessage();
        program.setMessage(ShortMessage.PROGRAM_CHANGE, 3, 24, 0);
        ShortMessage noteOn = new ShortMessage();
        noteOn.setMessage(ShortMessage.NOTE_ON, 3, 60, 79);
        ShortMessage noteOff = new ShortMessage();
        noteOff.setMessage(ShortMessage.NOTE_OFF, 3, 60, 0);
        melody.add(new MidiEvent(program, 0));
        melody.add(new MidiEvent(noteOn, 96));
        melody.add(new MidiEvent(noteOff, 192));
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        MidiSystem.write(input, 1, bytes);

        PlaybackContent content = new PlaybackContent(StandardMidiFile.read(new ByteArrayInputStream(bytes.toByteArray())));
        TransportTimeline timeline = TransportTimeline.from(content, 0);
        eqLong("MIDI duration uses the tempo change", 750000L, timeline.baseDurationMicros);
        List<MidiMessage> received = new ArrayList<MidiMessage>();
        MidiPlaybackParticipant participant = MidiPlaybackParticipant.open(content, timeline, received::addAll);
        try {
            participant.sync(0L);
            participant.sync(499999L);
            eq("MIDI startup messages", 2, received.size());
            eq("SysEx keeps file ordering", 0xF0, received.get(0).getStatus());
            eq("Program change keeps its channel", 0xC3, received.get(1).getStatus());
            participant.sync(500000L);
            eq("MIDI note starts on time", 0x93, received.get(2).getStatus());
            participant.sync(750000L);
            eq("MIDI note ends on time", 0x83, received.get(3).getStatus());
        } finally {
            participant.close();
        }
    }

    private static void auditMonotonicPauseClock() {
        AtomicLong nanos = new AtomicLong(1000000L);
        MonotonicTransportClock clock = new MonotonicTransportClock(nanos::get);
        clock.start();
        nanos.addAndGet(2500000L);
        eqLong("clock running", 2500L, clock.positionMicros());
        clock.pause();
        nanos.addAndGet(9000000L);
        eqLong("clock paused", 2500L, clock.positionMicros());
        clock.resume();
        nanos.addAndGet(1500000L);
        eqLong("clock resumed", 4000L, clock.positionMicros());
        clock.pause();
        clock.seek(9000L);
        nanos.addAndGet(5000000L);
        eqLong("clock stays at paused seek target", 9000L, clock.positionMicros());
        clock.resume();
        nanos.addAndGet(1000000L);
        eqLong("clock continues from seek target", 10000L, clock.positionMicros());
    }

    private static void auditPollDelayAccountsForElapsedWork() {
        List<TrackEvent> events = new ArrayList<TrackEvent>();
        events.add(system(0, 0, 0xDD, 0));
        events.add(note(1, 1, 1, 0));
        events.add(system(2, 5, 0xDD, 1));
        NativeProgram program = compile(events, 5);
        PlaybackContent content = new PlaybackContent(new MidiProjector().project(program), null, program);
        TransportTimeline timeline = TransportTimeline.from(content, 0);
        RecordingReceiver receiver = new RecordingReceiver();
        MidiPlaybackParticipant participant = MidiPlaybackParticipant.open(content, timeline, receiver::sendBatch);
        AtomicLong nanos = new AtomicLong();
        MonotonicTransportClock clock = new MonotonicTransportClock(nanos::get);
        try {
            clock.start();
            participant.sync(0L);
            long nextNote = program.timing.rawTickToMicros(1);
            nanos.set((nextNote - 3000L) * 1000L);
            eqLong("work before the next note shortens the wait", 3000L,
                    PlaybackSession.pollDelayMicros(timeline, participant, clock, 0L, false));

            nanos.set((nextNote + 1000L) * 1000L);
            eqLong("an overdue note is dispatched without another wait", 0L,
                    PlaybackSession.pollDelayMicros(timeline, participant, clock, 0L, false));
            participant.sync(clock.positionMicros());
            eq("the scheduled note reaches the receiver", 1, receiver.activeNotes());
        } finally {
            participant.close();
        }
    }

    private static void auditDispatchBeforeNativeCycleProjection() {
        List<TrackEvent> events = new ArrayList<TrackEvent>();
        events.add(system(0, 0, 0xDD, 0));
        events.add(note(1, 0, 4, 0));
        events.add(system(2, 4, 0xDD, 1));
        NativeProgram program = compile(events, 4);
        PlaybackContent content = new PlaybackContent(new MidiProjector().project(program), null, program);
        TransportTimeline timeline = TransportTimeline.from(content, 0);
        List<Integer> noteBatches = new ArrayList<Integer>();
        Consumer<List<MidiMessage>> recordNoteBatch = messages -> {
            for (MidiMessage event : messages) {
                ShortMessage message = (ShortMessage) event;
                int command = message.getCommand();
                if (command == ShortMessage.NOTE_ON || command == ShortMessage.NOTE_OFF) {
                    noteBatches.add(command);
                    break;
                }
            }
        };
        MidiPlaybackParticipant participant = MidiPlaybackParticipant.open(content, timeline, recordNoteBatch);
        try {
            long end = program.nativeLoop.initialEndMicros();
            for (long time = 0; time < end; time += program.timing.rawTickToMicros(4)) {
                participant.sync(time);
            }
            noteBatches.clear();
            participant.sync(end);
            eq("loop-boundary note batches", 2, noteBatches.size());
            eq("final note-off is sent before projecting the next cycle",
                    ShortMessage.NOTE_OFF, noteBatches.get(0));
            eq("next cycle begins with a separate note-on",
                    ShortMessage.NOTE_ON, noteBatches.get(1));
        } finally {
            participant.close();
        }
    }

    private static void auditFiniteNativeLoopTimeline() throws Exception {
        NativeProgram program = finiteLoopProgram();
        MidiPlan midi = new MidiProjector().project(program);
        TransportTimeline timeline = TransportTimeline.from(
                new PlaybackContent(midi, null, program), 0);

        eqBool("finite DD is semantically materialized", false, program.loop.hasInfiniteLoop());
        eqBool("finite DD transport is linear", false, timeline.hasLoopRegion);
        eq("finite DD native rewinds", 2, program.loop.finiteRewindCount);
        eqLong("finite right edge seeks past all repeats", timeline.totalDurationMicros,
                timeline.seekTargetMicros(1.0));
        eqLong("finite DD MIDI stays linear", timeline.baseDurationMicros / 2L,
                timeline.midiPositionMicros(timeline.baseDurationMicros / 2L));
    }

    private static void auditInfiniteNativeLoopTimeline() throws Exception {
        NativeProgram program = infiniteLoopProgram(false);
        PlaybackContent content = new PlaybackContent(new MidiProjector().project(program), null, program);
        TransportTimeline timeline = TransportTimeline.from(content, 0);

        eqBool("native infinite", true, timeline.infinite);
        List<Double> markers = timeline.loopMarkerFractions();
        eq("infinite loop marker count", 2, markers.size());
        eqLong("infinite loop marker seeks to its start", timeline.loopStartMicros,
                timeline.seekTargetMicros(markers.get(0)));
        eqBool("infinite loop end at right edge", true, markers.get(1) == 1.0);
        long halfLoop = timeline.loopBodyMicros / 2L;
        eqLong("native infinite intro source", timeline.loopStartMicros - 1L,
                timeline.midiPositionMicros(timeline.loopStartMicros - 1L));
        eqLong("native infinite cycle pass 1", timeline.loopStartMicros + halfLoop,
                timeline.midiPositionMicros(timeline.loopStartMicros + halfLoop));
        eqLong("native infinite cycle pass 2", timeline.loopStartMicros + halfLoop,
                timeline.midiPositionMicros(timeline.loopEndMicros + halfLoop));

        RecordingReceiver receiver = new RecordingReceiver();
        try (MidiPlaybackParticipant participant = MidiPlaybackParticipant.open(content, timeline, receiver::sendBatch)) {
            long now = program.nativeLoop.initialEndMicros();
            participant.sync(now);
            receiver.messages.clear();
            for (int pass = 0; pass < 3; pass++) {
                eqLong("silent loop advances once", timeline.loopBodyMicros, participant.microsUntilNextEvent(now));
                now += timeline.loopBodyMicros;
                participant.sync(now);
            }
            eq("silent cycles send no messages", 0, receiver.messages.size());
        }
    }

    private static void auditNativeLoopProgressRewinds() throws Exception {
        List<TrackEvent> finiteEvents = new ArrayList<TrackEvent>();
        finiteEvents.add(system(0, 10, 0xDD, 0x00));
        finiteEvents.add(system(1, 15, 0xB3, 0x11));
        finiteEvents.add(system(2, 20, 0xDD, 0x05));
        finiteEvents.add(system(3, 30, 0xB3, 0x22));
        NativeProgram finiteProgram = compile(finiteEvents, 30);
        MidiPlan finiteMidi = new MidiProjector().project(finiteProgram);
        TransportTimeline finite = TransportTimeline.from(
                new PlaybackContent(finiteMidi, null, finiteProgram), 0);
        double finiteBefore = finite.progress(
                finiteProgram.timing.rawTickToMicros(19), false).fraction;
        double finiteAfter = finite.progress(
                finiteProgram.timing.rawTickToMicros(20), false).fraction;
        if (!(finiteAfter < finiteBefore)) {
            fail("finite DD progress rewind", "progress did not jump back at parser rewind");
        }
        long afterRewind = finiteProgram.timing.rawTickToMicros(20);
        List<Double> finiteMarkers = finite.loopMarkerFractions();
        eq("finite loop marker count", 2, finiteMarkers.size());
        eqLong("finite loop start marker", finiteProgram.timing.rawTickToMicros(10),
                finite.seekTargetMicros(finiteMarkers.get(0)));
        eqLong("finite loop end seeks to the continuation", finiteProgram.timing.rawTickToMicros(30),
                finite.seekTargetMicros(finiteMarkers.get(1)));
        eqLong("finite DD slider seeks to the first traversal", finiteProgram.timing.rawTickToMicros(10),
                finite.seekTargetMicros(finite.progress(afterRewind, false).fraction));

        NativeProgram infiniteProgram = infiniteLoopProgram(false);
        MidiPlan infiniteMidi = new MidiProjector().project(infiniteProgram);
        TransportTimeline infinite = TransportTimeline.from(
                new PlaybackContent(infiniteMidi, null, infiniteProgram), 0);
        double infiniteBefore = infinite.progress(infinite.loopEndMicros - 1L, false).fraction;
        double infiniteAfter = infinite.progress(infinite.loopEndMicros, false).fraction;
        if (!(infiniteBefore > 0.8 && infiniteAfter < infiniteBefore)) {
            fail("infinite DD progress rewind", "progress did not reach the loop end then jump back");
        }
        eqLong("infinite DD slider maps the repeated phase to the first traversal",
                infinite.loopStartMicros, infinite.seekTargetMicros(
                        infinite.progress(infinite.loopEndMicros, false).fraction));
        eqLong("infinite DD right edge stays inside the seek range",
                infinite.loopEndMicros - 1L, infinite.seekTargetMicros(1.0));
    }

    private static void auditChangingLoopTempo() {
        for (int delta : new int[] {0, 32, -32, 1, -1}) {
            for (int tick : new int[] {10, 15, 20}) {
                checkLoopClock("delta=" + delta + " at " + tick, system(1, tick, 0xBC, 64 + delta));
            }
        }
        checkLoopClock("timebase change", new SystemEvent(0, 1, 0, 15, 0xCE, 137, "tempo", -1, 960));

        // A slower finite pass must not seek into the outro before the last tick expires.
        List<TrackEvent> events = new ArrayList<>();
        events.add(system(0, 10, 0xDD, 0));
        events.add(system(1, 15, 0xBC, 0));
        events.add(system(2, 20, 0xDD, 5));
        events.add(system(3, 30, 0xB3, 0));
        NativeProgram program = compile(events, 30);
        PlaybackContent content = new PlaybackContent(new MidiProjector().project(program), null, program);
        TransportTimeline timeline = TransportTimeline.from(content, 0);
        long end = program.timing.rawTickToMicros(30);
        double beforeEnd = timeline.progress(end - 1, false).fraction;
        eqBool("last microsecond belongs to the loop", true, timeline.seekTargetMicros(beforeEnd) < end);
    }

    private static void checkLoopClock(String name, SystemEvent change) {
        List<TrackEvent> events = new ArrayList<>();
        events.add(system(0, 10, 0xDD, 0));
        events.add(change);
        events.add(system(2, 20, 0xDD, 1));
        NativeProgram program = compile(events, 20);
        PlaybackContent content = new PlaybackContent(new MidiProjector().project(program), null, program);
        TransportTimeline timeline = TransportTimeline.from(content, 0);
        NativeLoopRuntime runtime = program.nativeLoop.openRuntime();

        // Read timestamps from the actual executor, including both precompiled passes.
        long[][] times = new long[11][11];
        for (int pass = 1; pass <= 10; pass++) {
            NativeLoopRuntime.Cycle cycle = pass <= 2 ? null : runtime.nextCycle();
            for (int offset = 0; offset <= 10; offset++) {
                times[pass][offset] = cycle == null
                        ? program.timing.rawTickToMicros(pass * 10 + offset)
                        : cycle.transportMicrosAtRawTick(cycle.rawStartTick + offset);
            }
        }

        // Include a forward jump past the tempo clamps and a backward seek.
        for (int pass : new int[] {1, 2, 3, 6, 10, 2, 1}) {
            for (int offset = 0; offset < 10; offset++) {
                long now = times[pass][offset];
                long expected = times[1][offset];
                String label = name + " pass=" + pass + " offset=" + offset;
                PlaybackMonitor.Progress progress = timeline.progress(now, false);
                eqLong(label + " cursor", expected, progress.position);
                eqLong(label + " seek", expected, timeline.seekTargetMicros(progress.fraction));
                eqBool(label + " pass number", true, progress.label.equals("loop " + pass + "/inf"));

                long beforeNext = timeline.progress(times[pass][offset + 1] - 1, false).position;
                eqBool(label + " stays within tick", true, beforeNext >= expected && beforeNext < times[1][offset + 1]);
            }
            eqLong(name + " poll before rewind", 1L, timeline.pollSleepMillis(times[pass][10] - 1, 10L));
        }
    }

    private static void auditWholeProgramRepeatTimeline() throws Exception {
        NativeProgram program = plainProgram();
        MidiPlan midi = new MidiProjector().project(program);
        PlaybackContent content = new PlaybackContent(midi, null, program);
        TransportTimeline finite = TransportTimeline.from(content, 2);
        long base = finite.baseDurationMicros;
        eq("whole repeat passes", 3, finite.totalPasses);
        eqLong("whole repeat total", base * 3L, finite.totalDurationMicros);
        eqLong("whole repeat source", base / 2L, finite.midiPositionMicros(base + (base / 2L)));

        TransportTimeline infinite = TransportTimeline.from(content, -1);
        eqBool("whole infinite", true, infinite.infinite);
        eqBool("player repeat has no file loop markers", true, infinite.loopMarkerFractions().isEmpty());
        eqLong("whole infinite source", 7L, infinite.midiPositionMicros(base + 7L));
    }

    private static void auditNestedLoopPlayhead() {
        List<TrackEvent> events = new ArrayList<TrackEvent>();
        events.add(system(0, 10, 0xDD, 0x00));
        events.add(system(1, 20, 0xDD, 0x40));
        events.add(system(2, 25, 0xC3, 60));
        events.add(system(3, 30, 0xDD, 0x45));
        events.add(system(4, 40, 0xDD, 0x05));
        events.add(system(5, 50, 0xB3, 0x22));
        NativeProgram program = compile(events, 50);
        TransportTimeline timeline = TransportTimeline.from(
                new PlaybackContent(new MidiProjector().project(program), null, program), -1);
        List<Double> markers = timeline.loopMarkerFractions();
        eq("two nested regions have four score markers", 4, markers.size());
        int[] boundaries = {30, 50, 70};
        int[] destinations = {1, 0, 1};
        for (int i = 0; i < boundaries.length; i++) {
            long boundary = program.timing.rawTickToMicros(boundaries[i]);
            PlaybackMonitor.Progress at = timeline.progress(boundary, false);
            eqBool("nested rewind lands on its own marker", true, at.fraction == markers.get(destinations[i]));
            eqBool("clock rewinds with the thumb", true, timeline.progress(boundary - 1, false).position > at.position);
        }
        long outro = program.timing.rawTickToMicros(95);
        eqLong("seek beyond both loops reaches the outro", outro,
                timeline.seekTargetMicros(timeline.progress(outro, false).fraction));
    }

    private static void auditPcmLoopFrameMapping() throws Exception {
        NativeProgram program = infiniteLoopProgram(true);
        AudioRenderer renderer = new AudioRenderer();
        AudioPlaybackSource source = renderer.preparePlayback(program);
        StereoPcm linear = renderer.render(program);
        MidiPlan midi = new MidiProjector().project(program);
        TransportTimeline timeline = TransportTimeline.from(
                new PlaybackContent(midi, source, program), 0);
        AudioPcmTimeline pcm = source.forTransport(0, timeline.baseDurationMicros);

        long loopStartFrame = (timeline.loopStartMicros * linear.getSampleRate()) / 1000000L;
        long loopBodyFrames = (timeline.loopBodyMicros * linear.getSampleRate()) / 1000000L;
        byte[] first = pcm.renderFrames(loopStartFrame, 8);
        byte[] repeated = pcm.renderFrames(loopStartFrame + loopBodyFrames, 8);
        eqBytes("16k PCM mapping preserves source frames",
                pcmBytes(linear.copyInterleavedPcm16(), (int) loopStartFrame, 8), first);
        eqBytes("PCM loop body repeats from native boundary", first, repeated);
    }

    private static void auditEvolvingNativeLoopPcmUsesCycleTime() {
        List<TrackEvent> events = new ArrayList<TrackEvent>();
        events.add(system(0, 10, 0xDD, 0x00));
        events.add(audio(1, 10, 50, 0x4D));
        events.add(system(2, 15, 0xBC, 0x41));
        events.add(system(3, 20, 0xDD, 0x01));
        NativeProgram program = compile(events, 20);
        AudioRenderer renderer = new AudioRenderer();
        eqBool("evolving native PCM is playable", true, renderer.hasRenderableAudio(program));
        AudioPlaybackSource source = renderer.preparePlayback(program);
        AudioPcmTimeline pcm = source.forTransport(0, source.getLinearDurationMicros());
        NativeLoopRuntime runtime = program.nativeLoop.openRuntime();
        NativeLoopRuntime.Cycle first = runtime.nextCycle();
        NativeLoopRuntime.Cycle second = runtime.nextCycle();
        if (first.transportEndMicros - first.transportStartMicros
                == second.transportEndMicros - second.transportStartMicros) {
            fail("evolving native PCM clock", "the fixture did not change the tempo");
        }
        for (NativeLoopRuntime.Cycle cycle : new NativeLoopRuntime.Cycle[] {first, second}) {
            long startFrame = cycle.transportStartMicros * source.getSampleRate() / 1000000L;
            eqBool("continued sampled start follows the cycle clock",
                    true, hasNonZero(pcm.renderFrames(startFrame, 48)));
        }
        eqBool("native PCM has no natural end", true, pcm.isInfinite());
    }


    private static void auditPreLoopVoiceTailIsNotRepeated() throws Exception {
        List<TrackEvent> events = new ArrayList<TrackEvent>();
        events.add(audio(0, 9, 240, 0x4D));
        events.add(system(1, 10, 0xDD, 0x00));
        events.add(system(2, 20, 0xDD, 0x09));
        NativeProgram program = compile(events, 20);
        AudioPlaybackSource source = new AudioRenderer().preparePlayback(program);
        long passMicros = program.timing.rawTickToMicros(20);
        AudioPcmTimeline pcm = source.forTransport(1, passMicros);
        int rate = source.getSampleRate();
        long firstEarlyLoop = (program.timing.rawTickToMicros(10) * rate) / 1000000L;
        long secondEarlyLoop = (program.timing.rawTickToMicros(20) * rate) / 1000000L;
        byte[] first = pcm.renderFrames(firstEarlyLoop, 80);
        byte[] second = pcm.renderFrames(secondEarlyLoop, 80);
        if (!hasNonZero(first)) {
            fail("pre-loop tail fixture", "expected first-pass tail at loop entry");
        }
        if (hasNonZero(second)) {
            fail("pre-loop tail repeat", "pre-loop voice tail repeated into later pass");
        }
    }

    private static void auditLoopVoiceTailCrossesPassBoundary() throws Exception {
        List<TrackEvent> events = new ArrayList<TrackEvent>();
        events.add(system(0, 10, 0xDD, 0x00));
        events.add(audio(1, 19, 240, 0x4D));
        events.add(system(2, 20, 0xDD, 0x09));
        NativeProgram program = compile(events, 20);
        AudioPlaybackSource source = new AudioRenderer().preparePlayback(program);
        long passMicros = program.timing.rawTickToMicros(20);
        AudioPcmTimeline pcm = source.forTransport(1, passMicros);
        int rate = source.getSampleRate();
        long secondPassStart = (program.timing.rawTickToMicros(20) * rate) / 1000000L;
        byte[] boundaryTail = pcm.renderFrames(secondPassStart, 160);
        if (!hasNonZero(boundaryTail)) {
            fail("loop voice tail carry", "loop-local voice tail was clipped at pass boundary");
        }
    }


    private static void auditPcmOnlyWholeRepeatIncludesTail() throws Exception {
        List<TrackEvent> events = new ArrayList<TrackEvent>();
        events.add(system(0, 10, 0xDD, 0x00));
        events.add(audio(1, 19, 240, 0x4D));
        events.add(system(2, 20, 0xDD, 0x09));
        NativeProgram program = compile(events, 20);
        AudioPlaybackSource source = new AudioRenderer().preparePlayback(program);
        PlaybackContent content = new PlaybackContent(null, source, program);
        TransportTimeline timeline = TransportTimeline.from(content, 1);
        long audioDuration = source.transportDurationMicros(1, timeline.baseDurationMicros);
        eqLong("PCM-only whole-repeat duration", audioDuration, timeline.totalDurationMicros);
        eqLong("PCM-only whole-repeat uses completed semantic pass",
                timeline.baseDurationMicros * 2L, timeline.totalDurationMicros);
    }

    private static void auditMixedWholeRepeatBoundaryRestart() throws Exception {
        List<TrackEvent> midiEvents = new ArrayList<TrackEvent>();
        midiEvents.add(system(0, 1, 0xE2, 0x20));
        NativeProgram midiProgram = compile(midiEvents, 1);
        MidiPlan midi = new MidiProjector().project(midiProgram);

        List<TrackEvent> audioEvents = new ArrayList<TrackEvent>();
        audioEvents.add(audio(0, 0, 2400, 0x45));
        NativeProgram audioProgram = compile(audioEvents, 0);
        AudioPlaybackSource audio = new AudioRenderer().preparePlayback(audioProgram);
        PlaybackContent content = new PlaybackContent(midi, audio, midiProgram);
        TransportTimeline timeline = TransportTimeline.from(content, 2);
        long boundary = timeline.baseDurationMicros;

        RecordingReceiver receiver = new RecordingReceiver();
        MidiPlaybackParticipant participant = MidiPlaybackParticipant.open(
                content, timeline, receiver::sendBatch);
        long eventMicros = midiProgram.timing.rawTickToMicros(1);
        participant.sync(eventMicros);
        int firstPassMessages = receiver.messages.size();
        if (firstPassMessages <= 0) {
            fail("mixed direct MIDI fixture", "first pass produced no MIDI event");
        }
        participant.sync(boundary + eventMicros);
        eq("mixed direct MIDI restarts at transport pass boundary",
                firstPassMessages * 2, receiver.messages.size());
        participant.close();
    }

    private static void auditSynthNoteOwnershipAcrossNativeLoop(boolean ft) {
        List<TrackEvent> events = new ArrayList<TrackEvent>();
        byte[] command = ft ? new byte[] {0x71, (byte)0x92, 0x41, 1, 60, 0}
                : new byte[] {0x71, 0x12, 7, 0, 4, (byte)0x80, 0, 0, 0};
        events.add(new MachineDependentEvent(0, 0, 0, 0, 0xFF, command));
        events.add(new SystemEvent(0, 1, 0, 0, 0xE0, 65, "program", 1, 0));
        events.add(system(2, 2, 0xDD, 0x00));
        events.add(note(3, 3, 2, 15));
        events.add(new NoteEvent(0, 4, 0, 4, 0x54, 1, 20, 2, 48, 0, 0));
        events.add(system(5, 8, 0xDD, 0x01));
        NativeProgram program = compile(events, 8);
        MidiPlan midi = new MidiProjector().project(program);
        AudioRenderer renderer = new AudioRenderer();
        eqBool("FT fixture has live PCM", ft, renderer.hasPlayableAudio(program));
        PlaybackContent content = new PlaybackContent(
                midi, ft ? renderer.preparePlayback(program) : null, program);
        eqBool("ordinary note keeps the MIDI participant", true, content.hasMidi());
        TransportTimeline timeline = TransportTimeline.from(content, 0);
        RecordingReceiver receiver = new RecordingReceiver();
        MidiPlaybackParticipant participant = MidiPlaybackParticipant.open(content, timeline, receiver::sendBatch);
        try {
            long cycleEnd = program.timing.rawTickToMicros(program.nativeLoop.initialEndRawTick());
            participant.sync(cycleEnd - 1);
            int ordinaryNote = midiNoteAt(midi, 4);
            int replacedNote = midiNoteAt(midi, 3);
            int ordinaryStarts = receiver.count(ShortMessage.NOTE_ON, ordinaryNote);
            int replacedStarts = receiver.count(ShortMessage.NOTE_ON, replacedNote);
            if (ordinaryStarts == 0) fail("synth fixture MIDI", "ordinary note did not play in the initial passes");
            eq("initial replacement note ownership", ft ? 0 : ordinaryStarts, replacedStarts);
            participant.sync(cycleEnd + timeline.loopBodyMicros - 1);
            eq("ordinary note continues into the next cycle", ordinaryStarts + 1,
                    receiver.count(ShortMessage.NOTE_ON, ordinaryNote));
            int expectedStarts = ft ? 0 : replacedStarts + 1;
            eq("replacement note-on reaches its backend", expectedStarts,
                    receiver.count(ShortMessage.NOTE_ON, replacedNote));
            eq("replacement note-off reaches its backend", expectedStarts,
                    receiver.count(ShortMessage.NOTE_OFF, replacedNote));
        } finally {
            participant.close();
        }
    }

    private static void auditSameTickStopAndReset() {
        for (int command : new int[] {0xBE, 0xBF}) {
            for (int gate : new int[] {0, 10}) {
                for (boolean looping : new boolean[] {false, true}) {
                    for (boolean restart : new boolean[] {false, true}) {
                        List<TrackEvent> events = new ArrayList<TrackEvent>();
                        int index = 0;
                        if (looping) events.add(system(index++, 0, 0xDD, 0));
                        events.add(note(index++, 0, gate, 0));
                        events.add(system(index++, 0, command, 0));
                        if (restart) events.add(note(index++, 0, 1, 0));
                        events.add(system(index, 2, looping ? 0xDD : 0xDF, looping ? 1 : 0));
                        NativeProgram program = compile(events, 2);
                        MidiPlan midi = new MidiProjector().project(program);
                        TransportTimeline timeline = TransportTimeline.from(
                                new PlaybackContent(midi, null, program), 0);
                        RecordingReceiver receiver = new RecordingReceiver();
                        MidiPlaybackParticipant participant = MidiPlaybackParticipant.open(
                                new PlaybackContent(midi, null, program), timeline, receiver::sendBatch);
                        try {
                            long cycleMicros = program.timing.rawTickToMicros(2);
                            for (int pass = 0; pass < (looping ? 4 : 1); pass++) {
                                participant.sync(pass * cycleMicros);
                                eq("same-tick restart state", restart ? 1 : 0, receiver.activeNotes());
                                participant.sync(pass * cycleMicros + program.timing.rawTickToMicros(1));
                                eq("stop/reset leaves no held note", 0, receiver.activeNotes());
                            }
                        } finally {
                            participant.close();
                        }
                    }
                }
            }
        }
    }

    private static void auditSessionResetTiming() {
        List<TrackEvent> events = new ArrayList<TrackEvent>();
        events.add(system(0, 0, 0xE2, 10));
        events.add(note(1, 1, 10, 0));
        events.add(system(2, 5, 0xBF, 0));
        events.add(note(3, 5, 1, 0));
        NativeProgram program = compile(events, 6);
        MidiPlan midi = new MidiProjector().project(program);
        RecordingReceiver receiver = new RecordingReceiver();
        PlaybackContent content = new PlaybackContent(midi, null, program);
        MidiPlaybackParticipant participant = MidiPlaybackParticipant.open(
                content, TransportTimeline.from(content, 0), receiver::sendBatch);
        try {
            participant.sync(program.timing.rawTickToMicros(1));
            eq("level remains unchanged before reset", 20, receiver.lastControlValue(0, 7));
            participant.sync(program.timing.rawTickToMicros(5));
            eq("reset defaults arrive at reset time", 126, receiver.lastControlValue(0, 7));
            eq("post-reset note remains active", 1, receiver.activeNotes());
            participant.sync(program.timing.rawTickToMicros(6));
            eq("post-reset note ends", 0, receiver.activeNotes());
        } finally {
            participant.close();
        }
    }

    private static void auditLiveMixTiming() {
        List<TrackEvent> events = new ArrayList<TrackEvent>();
        events.add(system(0, 0, 0xE2, 10));
        events.add(note(1, 0, 8, 5));
        events.add(system(2, 2, 0xE2, 50));
        events.add(system(3, 2, 0xE3, 16));
        NativeProgram program = compile(events, 8);
        PlaybackContent content = new PlaybackContent(new MidiProjector().project(program), null, program);
        RecordingReceiver receiver = new RecordingReceiver();
        try (MidiPlaybackParticipant participant = MidiPlaybackParticipant.open(
                content, TransportTimeline.from(content, 0), receiver::sendBatch)) {
            // 125 BPM: the 4 ms ramp spans 16 MIDI ticks, at offsets 0, 5, 10 and 16.
            long start = program.timing.rawTickToMicros(2);
            participant.sync(start - 1);
            eq("volume before ramp", 20, receiver.lastControlValue(0, 7));
            long[] offsets = {0L, 1250L, 2500L, 4000L};
            for (int i = 0; i < offsets.length; i++) {
                long now = start + offsets[i];
                participant.sync(now);
                eq("live volume step", 40 + 20 * i, receiver.lastControlValue(0, 7));
                eq("live pan step", 56 - 8 * i, receiver.lastControlValue(0, 10));
                if (i + 1 < offsets.length) {
                    eqLong("next mix deadline", offsets[i + 1] - offsets[i], participant.microsUntilNextEvent(now));
                }
            }
            participant.seek(start + 2000L);
            participant.resume();
            eq("seek restores intermediate volume", 60, receiver.lastControlValue(0, 7));
            participant.sync(start + 2500L);
            eq("seek continues pan ramp", 40, receiver.lastControlValue(0, 10));
        }
    }

    private static void auditMixTempoChange() {
        List<TrackEvent> events = new ArrayList<TrackEvent>();
        events.add(new SystemEvent(0, 0, 0, 0, 0xCE, 125, "tempo", -1, 960));
        events.add(system(1, 0, 0xE2, 10));
        events.add(note(2, 0, 20, 5));
        events.add(system(3, 4, 0xE2, 50));
        events.add(new SystemEvent(0, 4, 0, 8, 0xCE, 250, "tempo", -1, 960));
        NativeProgram program = compile(events, 20);
        PlaybackContent content = new PlaybackContent(new MidiProjector().project(program), null, program);
        RecordingReceiver receiver = new RecordingReceiver();
        try (MidiPlaybackParticipant participant = MidiPlaybackParticipant.open(
                content, TransportTimeline.from(content, 0), receiver::sendBatch)) {
            // The tempo doubles at 4000 us, halfway through the 16-tick ramp.
            participant.sync(3250L);
            eq("volume before tempo change", 60, receiver.lastControlValue(0, 7));
            eqLong("third step crosses tempo change", 1000L, participant.microsUntilNextEvent(3250L));
            participant.sync(4250L);
            eq("volume after tempo change", 80, receiver.lastControlValue(0, 7));
            participant.sync(5000L);
            eq("volume finishes at new tempo", 100, receiver.lastControlValue(0, 7));
        }
    }

    private static void auditMixPlaybackParity() throws Exception {
        // Move the next volume command and tempo change across the full 4 ms ramp.
        for (int tempo : new int[] {50, 120, 125, 137, 250}) {
            for (int tick = 4; tick <= 12; tick++) {
                List<TrackEvent> events = new ArrayList<>();
                events.add(new SystemEvent(0, 0, 0, 0, 0xCE, 125, "tempo", -1, 960));
                events.add(system(1, 0, 0xE2, 10));
                events.add(note(2, 0, 20, 5));
                events.add(system(3, 4, 0xE2, 50));
                events.add(system(4, 4, 0xE3, 16));
                events.add(new SystemEvent(0, 5, 0, tick, 0xCE, tempo, "tempo", -1, 960));
                events.add(system(6, tick, 0xE6, 8));
                events.add(system(7, tick + 1, 0xE3, 48));
                checkPlaybackParity("tempo=" + tempo + " tick=" + tick, compile(events, 20));
            }
        }
    }

    private static void checkPlaybackParity(String label, NativeProgram program) throws Exception {
        MidiPlan plan = new MidiProjector().project(program);
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        MidiSystem.write(new MidiSequenceEncoder().encode(plan), 1, bytes);
        StandardMidiFile exported = StandardMidiFile.read(new ByteArrayInputStream(bytes.toByteArray()));
        PlaybackContent content = new PlaybackContent(plan, null, program);
        RecordingReceiver receiver = new RecordingReceiver();
        try (MidiPlaybackParticipant participant = MidiPlaybackParticipant.open(
                content, TransportTimeline.from(content, 0), receiver::sendBatch)) {
            long now = 0L;
            int index = 0;
            for (TimedMidiEvent event : exported.events) {
                if (index == receiver.messages.size()) {
                    long delay = participant.microsUntilNextEvent(now);
                    if (delay == Long.MAX_VALUE) fail(label, "missing live event " + index);
                    now += delay;
                    participant.sync(now);
                }
                // The first segment is exact. The second is shorter than a quarter note:
                // SMF uses integer microseconds per quarter and rounds the timestamp.
                if (Math.abs(now - event.micros) > 2L) {
                    fail(label, "event " + index + " at " + now + " us, exported at " + event.micros);
                }
                eqBytes(label + " event " + index, event.copyMessage().getMessage(),
                        receiver.messages.get(index).getMessage());
                index++;
            }
            eq(label + " live event count", index, receiver.messages.size());
            eqLong(label + " next deadline", Long.MAX_VALUE, participant.microsUntilNextEvent(now));
        }
    }

    private static void auditLoopMixTiming() {
        List<TrackEvent> events = new ArrayList<TrackEvent>();
        events.add(new SystemEvent(0, 0, 0, 0, 0xCE, 125, "tempo", -1, 960));
        events.add(system(1, 0, 0xE2, 10));
        events.add(note(2, 1, 60, 5));
        events.add(system(3, 2, 0xDD, 0));
        events.add(system(4, 5, 0xE6, 40));
        events.add(system(5, 6, 0xDD, 1));
        NativeProgram program = compile(events, 6);
        PlaybackContent content = new PlaybackContent(new MidiProjector().project(program), null, program);
        RecordingReceiver receiver = new RecordingReceiver();
        try (MidiPlaybackParticipant participant = MidiPlaybackParticipant.open(
                content, TransportTimeline.from(content, 0), receiver::sendBatch)) {
            // The intro note is still held after the precompiled passes run out.
            for (int pass = 0; pass < 4; pass++) {
                long start = program.timing.rawTickToMicros(5 + pass * 4);
                participant.sync(start);
                // Only two MIDI ticks remain before the loop boundary, so there are three steps.
                eq("loop volume starts from previous level", 25 + 16 * pass, receiver.lastControlValue(0, 7));
                participant.sync(start + 250L);
                eq("loop volume middle step", 31 + 16 * pass, receiver.lastControlValue(0, 7));
                participant.sync(start + 500L);
                eq("loop volume reaches target", 36 + 16 * pass, receiver.lastControlValue(0, 7));
            }
        }
    }

    private static void auditNativeInfiniteDirectRepeat() throws Exception {
        List<TrackEvent> events = new ArrayList<TrackEvent>();
        events.add(system(0, 0, 0xE2, 10));
        events.add(note(1, 5, 5, 2));
        events.add(system(2, 10, 0xDD, 0x00));
        events.add(system(3, 12, 0xE6, 0x21)); // Level increases by one on each pass.
        events.add(note(4, 15, 5, 5));
        events.add(system(5, 20, 0xDD, 0x01));
        NativeProgram program = compile(events, 20);
        MidiPlan midi = new MidiProjector().project(program);
        int introMidiNote = midiNoteAt(midi, 5);
        int loopMidiNote = midiNoteAt(midi, 15);
        TransportTimeline timeline = TransportTimeline.from(
                new PlaybackContent(midi, null, program), 0);

        eqLong("native parser cycle starts at proof pass",
                20L, program.loop.infiniteRegion.parserCycleStartRawTick);
        eqLong("native parser cycle ends at proof pass",
                30L, program.loop.infiniteRegion.parserCycleEndRawTick);

        RecordingReceiver receiver = new RecordingReceiver();
        MidiPlaybackParticipant participant = MidiPlaybackParticipant.open(
                new PlaybackContent(midi, null, program), timeline, receiver::sendBatch);
        long loopNotePhase = program.timing.rawTickToMicros(15)
                - program.timing.rawTickToMicros(10);

        participant.sync(timeline.loopStartMicros);
        eq("intro note release occurs once at native loop entry",
                1, receiver.count(ShortMessage.NOTE_OFF, introMidiNote));

        participant.sync(timeline.loopStartMicros + loopNotePhase);
        eq("first native loop note-on", 1, receiver.count(ShortMessage.NOTE_ON, loopMidiNote));
        eq("first native pass carries level", 22, receiver.lastControlValue(0, 7));
        participant.sync(timeline.loopEndMicros);
        eq("first native loop note-off at exact boundary", 1,
                receiver.count(ShortMessage.NOTE_OFF, loopMidiNote));

        participant.sync(timeline.loopEndMicros + loopNotePhase);
        eq("second native loop note-on is directly scheduled", 2,
                receiver.count(ShortMessage.NOTE_ON, loopMidiNote));
        eq("second native pass carries level", 24, receiver.lastControlValue(0, 7));
        eq("intro carry-over release is not replayed", 1,
                receiver.count(ShortMessage.NOTE_OFF, introMidiNote));
        eq("native boundary injects no all-notes-off", 0,
                receiver.countControl(123));

        participant.sync(timeline.loopEndMicros + timeline.loopBodyMicros);
        eq("second native loop note-off at exact boundary", 2,
                receiver.count(ShortMessage.NOTE_OFF, loopMidiNote));
        participant.sync(timeline.loopEndMicros + timeline.loopBodyMicros + loopNotePhase);
        eq("third native loop starts without seek/chase state", 3,
                receiver.count(ShortMessage.NOTE_ON, loopMidiNote));
        eq("live cycle executes relative control instead of replaying a template", 26,
                receiver.lastControlValue(0, 7));
        participant.seek(timeline.loopStartMicros + loopNotePhase);
        participant.resume();
        participant.sync(timeline.loopStartMicros + loopNotePhase);
        eq("native seek restores first traversal level", 22, receiver.lastControlValue(0, 7));
        participant.sync(timeline.loopEndMicros + loopNotePhase);
        eq("native seek restarts continuing loop state", 24, receiver.lastControlValue(0, 7));
        participant.close();
    }

    private static void auditPauseResumeRestoresHeldNotes() throws Exception {
        List<TrackEvent> events = new ArrayList<TrackEvent>();
        events.add(note(0, 1, 1, 20));
        NativeProgram program = compile(events, 30);
        MidiPlan midi = new MidiProjector().project(program);
        int midiNote = midi.notes.get(0).midiNote;
        TransportTimeline timeline = TransportTimeline.from(
                new PlaybackContent(midi, null, program), 0);
        RecordingReceiver receiver = new RecordingReceiver();
        MidiPlaybackParticipant participant = MidiPlaybackParticipant.open(
                new PlaybackContent(midi, null, program), timeline, receiver::sendBatch);

        participant.sync(program.timing.rawTickToMicros(1));
        eq("held note starts", 1, receiver.count(ShortMessage.NOTE_ON, midiNote));
        participant.pause();
        participant.resume();
        eq("held note is restored after resume", 2,
                receiver.count(ShortMessage.NOTE_ON, midiNote));
        participant.close();
    }

    private static void auditMidiSeek() {
        List<TrackEvent> events = new ArrayList<TrackEvent>();
        events.add(system(0, 2, 0xE2, 10));
        events.add(note(1, 4, 12, 2));
        events.add(system(2, 10, 0xE2, 20));
        events.add(note(3, 10, 5, 5));
        NativeProgram program = compile(events, 18);
        MidiPlan midi = new MidiProjector().project(program);
        RecordingReceiver receiver = new RecordingReceiver();
        TransportTimeline timeline = TransportTimeline.from(new PlaybackContent(midi, null, program), 0);
        MidiPlaybackParticipant participant = MidiPlaybackParticipant.open(new PlaybackContent(midi, null, program), timeline, receiver::sendBatch);
        long first = program.timing.rawTickToMicros(4);
        long target = program.timing.rawTickToMicros(10);
        int oldNote = midiNoteAt(midi, 4);
        int targetNote = midiNoteAt(midi, 10);
        try {
            participant.sync(first);
            receiver.messages.clear();
            participant.seek(target);
            eq("seek releases the sounding note", 1, receiver.count(ShortMessage.NOTE_OFF, oldNote));
            eq("seek leaves the target note pending", 0, receiver.count(ShortMessage.NOTE_ON, targetNote));

            participant.resume();
            eq("seek restores pre-target level", 20, receiver.lastControlValue(0, 7));
            eq("seek does not retrigger a skipped note", 0, receiver.count(ShortMessage.NOTE_ON, oldNote));
            participant.sync(target);
            eq("target volume starts its ramp", 25, receiver.lastControlValue(0, 7));
            eq("target note executes on playback", 1, receiver.count(ShortMessage.NOTE_ON, targetNote));
            participant.sync(target + 4000L);
            eq("target volume finishes its ramp", 40, receiver.lastControlValue(0, 7));

            participant.seek(first);
            participant.resume();
            eq("backward seek restores earlier level", 20, receiver.lastControlValue(0, 7));
            participant.sync(first);
            eq("backward seek plays the earlier note", 1, receiver.count(ShortMessage.NOTE_ON, oldNote));
        } finally {
            participant.close();
        }
    }

    private static void auditPcmSeek() {
        List<TrackEvent> events = new ArrayList<TrackEvent>();
        events.add(audio(0, 0, 240, 0x4D));
        NativeProgram program = compile(events, 20);
        AudioPlaybackSource source = new AudioRenderer().preparePlayback(program);
        long passMicros = source.getLinearDurationMicros();
        AudioPcmTimeline pcm = source.forTransport(-1, passMicros);
        long target = 5000L;
        long targetFrame = target * pcm.getSampleRate() / 1000000L;
        byte[] continuous = pcm.renderFrames(targetFrame, 32);
        eqBool("continuous PCM has the earlier sample tail", true, hasNonZero(continuous));
        eqBytes("seek suppresses the earlier sample tail", new byte[continuous.length],
                pcm.renderFrames(targetFrame, 32, target));

        long nextPass = passMicros * pcm.getSampleRate() / 1000000L;
        byte[] next = pcm.renderFrames(nextPass, 32, target);
        eqBool("PCM can start in a later pass", true, hasNonZero(next));
        eqBytes("a sample at the exact seek target starts normally", next,
                pcm.renderFrames(nextPass, 32, passMicros));
    }

    private static void auditLateNativeLoopRebuildsCurrentState() throws Exception {
        List<TrackEvent> events = new ArrayList<TrackEvent>();
        events.add(system(0, 10, 0xDD, 0x00));
        events.add(note(1, 12, 1, 3));
        events.add(system(2, 20, 0xDD, 0x01));
        NativeProgram program = compile(events, 20);
        MidiPlan midi = new MidiProjector().project(program);
        TransportTimeline timeline = TransportTimeline.from(
                new PlaybackContent(midi, null, program), 0);
        RecordingReceiver receiver = new RecordingReceiver();
        MidiPlaybackParticipant participant = MidiPlaybackParticipant.open(
                new PlaybackContent(midi, null, program), timeline, receiver::sendBatch);

        participant.sync(60000000L);
        if (receiver.messages.size() > 256) {
            fail("late native recovery output",
                    "historical native-loop events were burst to the receiver: "
                            + receiver.messages.size());
        }
        participant.close();
    }

    private static final class RecordingReceiver {
        final List<ShortMessage> messages = new ArrayList<ShortMessage>();

        void sendBatch(List<MidiMessage> batch) {
            for (MidiMessage message : batch) {
                messages.add((ShortMessage) message.clone());
            }
        }

        int activeNotes() {
            int[] active = new int[16];
            for (ShortMessage message : messages) {
                int channel = message.getChannel();
                if (message.getCommand() == ShortMessage.NOTE_ON) active[channel]++;
                else if (message.getCommand() == ShortMessage.NOTE_OFF) {
                    if (--active[channel] < 0) fail("receiver note state", "note-off precedes note-on");
                } else if (message.getCommand() == ShortMessage.CONTROL_CHANGE && message.getData1() == 120) {
                    eq("receiver releases notes before all-off", 0, active[channel]);
                }
            }
            int count = 0;
            for (int channel : active) count += channel;
            return count;
        }

        int count(int command, int note) {
            int count = 0;
            for (ShortMessage message : messages) {
                if (message.getCommand() == command && message.getData1() == note) count++;
            }
            return count;
        }

        int countControl(int controller) {
            int count = 0;
            for (ShortMessage message : messages) {
                if (message.getCommand() == ShortMessage.CONTROL_CHANGE
                        && message.getData1() == controller) count++;
            }
            return count;
        }

        int lastControlValue(int channel, int controller) {
            for (int i = messages.size() - 1; i >= 0; i--) {
                ShortMessage message = messages.get(i);
                if (message.getCommand() == ShortMessage.CONTROL_CHANGE
                        && message.getChannel() == channel && message.getData1() == controller) {
                    return message.getData2();
                }
            }
            fail("controller output", "missing channel=" + channel + " controller=" + controller);
            return -1;
        }
    }

    private static NativeProgram finiteLoopProgram() {
        List<TrackEvent> events = new ArrayList<TrackEvent>();
        events.add(system(0, 10, 0xDD, 0x00));
        events.add(system(1, 20, 0xDD, 0x09));
        return compile(events, 20);
    }

    private static NativeProgram infiniteLoopProgram(boolean withAudio) {
        List<TrackEvent> events = new ArrayList<TrackEvent>();
        events.add(system(0, 10, 0xDD, 0x00));
        if (withAudio) events.add(audio(1, 10, 50, 0x4D));
        events.add(system(withAudio ? 2 : 1, 20, 0xDD, 0x01));
        return compile(events, 20);
    }

    private static NativeProgram plainProgram() {
        List<TrackEvent> events = new ArrayList<TrackEvent>();
        events.add(system(0, 10, 0xE2, 0x20));
        return compile(events, 20);
    }

    private static NativeProgram compile(List<TrackEvent> events, int totalRawTicks) {
        int systemCount = 0;
        int machineCount = 0;
        for (TrackEvent event : events) {
            if (event instanceof SystemEvent) systemCount++;
            if (event instanceof MachineDependentEvent) machineCount++;
        }
        DecodedTrack decoded = new DecodedTrack(
                0, 0, totalRawTicks, 0, 0, systemCount, machineCount,
                events, Collections.<String>emptyList());
        MldDocument document = new MldDocument(
                "melo", 0, 0, 0, 0, 1, 0, 0,
                Collections.<Long>emptyList(), Collections.emptyList(), Collections.emptyList());
        return new NativeCompiler().compile(document, Collections.singletonList(decoded));
    }

    private static SystemEvent system(int eventIndex, int rawTick, int command, int value) {
        int part = command >= 0xE0 && command <= 0xEF ? (value >> 6) & 3 : -1;
        return new SystemEvent(
                0, eventIndex, 0, rawTick, command, value,
                TrackDecoder.commandName(command), part, -1);
    }

    private static NoteEvent note(int eventIndex, int rawTick, int gate, int pitch) {
        return new NoteEvent(0, eventIndex, 0, rawTick, 0x05, 0, pitch, gate, 48, 0, 0);
    }

    private static int midiNoteAt(MidiPlan plan, int rawStartTick) {
        for (MidiPlan.CompiledNote note : plan.notes) {
            if (note.rawStartTick == rawStartTick) return note.midiNote;
        }
        fail("MIDI note fixture", "missing compiled note at raw tick " + rawStartTick);
        return -1;
    }

    private static MachineDependentEvent audio(
            int eventIndex, int rawTick, int encodedBytes, int formatByte) {
        byte[] payload = new byte[9 + encodedBytes];
        payload[0] = 0x71;
        payload[1] = (byte) 0x84;
        payload[2] = 0x00;
        payload[3] = (byte) formatByte;
        payload[4] = 0x00;
        payload[5] = 0x00;
        payload[6] = 0x00;
        payload[7] = 0x00;
        payload[8] = (byte) encodedBytes;
        for (int i = 0; i < encodedBytes; i++) {
            payload[9 + i] = (byte) (i * 13 + 7);
        }
        return new MachineDependentEvent(0, eventIndex, 0, rawTick, 0xFF, payload);
    }



    private static boolean hasNonZero(byte[] bytes) {
        for (byte value : bytes) {
            if (value != 0) return true;
        }
        return false;
    }

    private static byte[] pcmBytes(short[] source, int startFrame, int frameCount) {
        byte[] bytes = new byte[frameCount * 4];
        for (int i = 0; i < frameCount; i++) {
            int sourceIndex = (startFrame + i) * 2;
            short left = sourceIndex < source.length ? source[sourceIndex] : 0;
            short right = sourceIndex + 1 < source.length ? source[sourceIndex + 1] : 0;
            int offset = i * 4;
            bytes[offset] = (byte) (left & 0xFF);
            bytes[offset + 1] = (byte) ((left >>> 8) & 0xFF);
            bytes[offset + 2] = (byte) (right & 0xFF);
            bytes[offset + 3] = (byte) ((right >>> 8) & 0xFF);
        }
        return bytes;
    }

    private static void eq(String label, int expected, int actual) {
        if (expected != actual) fail(label, "expected " + expected + ", got " + actual);
    }

    private static void eqLong(String label, long expected, long actual) {
        if (expected != actual) fail(label, "expected " + expected + ", got " + actual);
    }

    private static void eqBool(String label, boolean expected, boolean actual) {
        if (expected != actual) fail(label, "expected " + expected + ", got " + actual);
    }

    private static void eqBytes(String label, byte[] expected, byte[] actual) {
        if (expected.length != actual.length) {
            fail(label, "length mismatch " + expected.length + " vs " + actual.length);
        }
        for (int i = 0; i < expected.length; i++) {
            if (expected[i] != actual[i]) {
                fail(label, "byte " + i + " differs");
            }
        }
    }

    private static void fail(String label, String detail) {
        throw new AssertionError(label + ": " + detail);
    }
}
