package midi;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import mld.semantic.MelodyProgram;
import mld.semantic.NativeProgram;

/**
 * Stateful host projection of native melody actions.
 */
final class MidiProjectionState {
    private static final int DEFAULT_LEVEL = 63;
    private static final int DEFAULT_PAN = 32;
    private static final int DEFAULT_PITCH_COARSE = 32;
    private static final int DEFAULT_PITCH_FINE = 32;
    private static final int DEFAULT_PITCH_RANGE = 2;
    private static final int DEFAULT_MODULATION = 0;
    private MidiTimingMapper timing;
    private final List<String> warnings;
    private final List<MidiPlan.CompiledNote> notes = new ArrayList<MidiPlan.CompiledNote>();
    private final List<MidiPlan.MappedControlEvent> controls = new ArrayList<MidiPlan.MappedControlEvent>();
    private final MidiLaneMapper.LaneTracker laneTracker = new MidiLaneMapper.LaneTracker();
    private final boolean[] pitchRangeDirty = new boolean[64];
    private final MidiControlEmitter emitter = new MidiControlEmitter(controls);

    MidiProjectionState(MidiTimingMapper t, List<String> w) {
        timing = t;
        warnings = w;
        emitInitialMidiDefaults(0, 0L);
    }

    void setTiming(MidiTimingMapper timing) {
        if (timing == null) throw new IllegalArgumentException("MIDI timing mapper is required.");
        this.timing = timing;
    }

    void discardProjectedOutput() {
        notes.clear();
        controls.clear();
    }

    List<MidiPlan.MappedControlEvent> drainProjectedControls() {
        List<MidiPlan.MappedControlEvent> result =
                new ArrayList<MidiPlan.MappedControlEvent>(controls);
        notes.clear();
        controls.clear();
        return result;
    }

    Result project(NativeProgram program) {
        MelodyProgram melody = program.melody;
        // Classify all percussion channels before emitting the first patch.
        for (MelodyProgram.NoteAction note : melody.noteActions) {
            if (note.noteOn) laneTracker.observeNote(note.logicalChannel, note.channel.percussion);
        }
        long total = timing.rawToMidiTick(program.linearEndRawTick);
        for (MelodyProgram.GateSchedule gate : melody.gateSchedules) {
            if (!isHostChannel(gate.logicalChannel)) {
                warnHostChannel(gate.logicalChannel, "note");
                continue;
            }
            total = Math.max(total, timing.rawToMidiTick(gate.rawEndTick));
        }
        for (MelodyProgram.NativeNote note : melody.notes) total = Math.max(total, processNote(note));
        emitControlsAndPatches(melody);
        return new Result(notes, controls, laneTracker, total);
    }

    // Both lists are already in execution order, including events at the same tick.
    private void emitControlsAndPatches(MelodyProgram melody) {
        int index = 0;
        for (MelodyProgram.NoteAction note : melody.noteActions) {
            if (!note.noteOn) continue;
            while (index < melody.controls.size() && melody.controls.get(index).order < note.order) {
                processControl(melody.controls.get(index++));
            }
            emitter.setSourceOrder(note.order);
            emitPatch(note.channel, note.logicalChannel, note.sourceTrack, -1,
                    "note_patch_sync", note.rawTick, timing.rawToMidiTick(note.rawTick));
        }
        while (index < melody.controls.size()) processControl(melody.controls.get(index++));
    }

    private long processNote(MelodyProgram.NativeNote note) {
        int channel = note.logicalChannel;
        if (!isHostChannel(channel)) {
            warnHostChannel(channel, "note");
            return -1;
        }
        int base = note.channel.percussion ? 35 : 45;
        int midiNote = clamp(0, 127, base + note.pitchOffset);
        long start = timing.rawToMidiTick(note.rawStartTick);
        long end = timing.rawToMidiTick(note.rawEndTick);
        notes.add(new MidiPlan.CompiledNote(note.sourceTrack, note.sourceVoice, channel,
                channel, channel + 1, midiNote, note.velocity, note.rawStartTick, note.rawEndTick,
                start, end, note.order, note.endOrder));
        return end;
    }

    private void processControl(MelodyProgram.NativeControl c) {
        emitter.setSourceOrder(c.order);
        long t = timing.rawToMidiTick(c.rawTick);
        switch (c.sourceCommand) {
        case 0xFF:
            emitter.emitSustain(c.sourceTrack, c.sourceCommand, c.sourceName, c.rawTick,
                    c.logicalChannel, t, c.value);
            return;

        case 0xB0:
        case 0xBD:
            emitter.emitMasterVolume(c.sourceTrack, c.sourceCommand, c.sourceName, c.rawTick, t, c.masterVolume);
            return;

        case 0xB1:
            emitter.emitMasterPan(c.sourceTrack, c.sourceCommand, c.sourceName, c.rawTick, t, c.value);
            return;

        case 0xBE:
            emitter.emitAllSoundOff(c.sourceTrack, c.sourceCommand, c.sourceName, c.rawTick, t);
            return;

        case 0xBF:
            emitter.emitAllSoundOff(c.sourceTrack, c.sourceCommand, c.sourceName, c.rawTick, t);
            Arrays.fill(pitchRangeDirty, false);
            emitter.resetCaches();
            emitInitialMidiDefaults(c.rawTick, t);
            return;

        case 0xBA:
        case 0xE0:
        case 0xE1:
            patch(c, t);
            return;

        case 0xE2:
        case 0xE6:
            volume(c, t);
            return;

        case 0xE3:
            pan(c, t);
            return;

        case 0xE4:
        case 0xE8:
            pitchApply(c, t);
            return;

        case 0xE7:
            pitchRangeCache(c);
            return;

        case 0xE9:
            prepare(c);
            return;

        case 0xEA:
            modulation(c, t);
            return;

        default:
            return;

        }
    }

    private void patch(MelodyProgram.NativeControl c, long t) {
        int l = prepare(c);
        if (l < 0 || (c.sourceCommand == 0xBA && c.channel.mode != 1)) return;
        emitPatch(c.channel, l, c.sourceTrack, c.sourceCommand, c.sourceName, c.rawTick, t);
    }

    private void volume(MelodyProgram.NativeControl c, long t) {
        int l = prepare(c);
        if (l < 0 || !isHostChannel(l)) return;
        emitter.emitVolume(c.sourceTrack, c.sourceCommand, c.sourceName, c.rawTick, l, t, computeMidiVolume(c.channel));
    }

    private void pan(MelodyProgram.NativeControl c, long t) {
        int l = prepare(c);
        if (l < 0 || !isHostChannel(l)) return;
        emitter.emitPan(c.sourceTrack, c.sourceCommand, c.sourceName, c.rawTick, l, t, computeMidiPan(c.channel));
    }

    private void pitchApply(MelodyProgram.NativeControl c, long t) {
        int l = prepare(c);
        if (l < 0 || !isHostChannel(l)) return;
        if (pitchRangeDirty[l]) {
            emitter.emitPitchRange(c.sourceTrack, c.sourceCommand, c.sourceName, c.rawTick, l, t, c.channel.pitchRange);
            pitchRangeDirty[l] = false;
        }
        emitter.emitPitchBend(c.sourceTrack, c.sourceCommand, c.sourceName, c.rawTick, l, t, computePitchBend(c.channel));
    }

    private void pitchRangeCache(MelodyProgram.NativeControl c) {
        int l = prepare(c);
        if (l >= 0) pitchRangeDirty[l] = true;
    }

    private void modulation(MelodyProgram.NativeControl c, long t) {
        int l = prepare(c);
        if (l >= 0 && isHostChannel(l)) emitter.emitModulation(c.sourceTrack, c.sourceCommand, c.sourceName, c.rawTick, l, t, c.channel.modulation * 2);
    }

    private int prepare(MelodyProgram.NativeControl c) {
        int l = c.logicalChannel;
        if (!isProjectionChannel(l) || c.channel == null) return -1;
        if (!isHostChannel(l)) warnHostChannel(l, "control " + c.sourceName);
        return l;
    }

    private void emitPatch(MelodyProgram.ChannelSnapshot channel,
            int l, int st, int sc, String sn, int raw, long t) {
        if (!isHostChannel(l) || channel == null) return;
        if (channel.mode != 0 && channel.mode != 1) return;
        emitter.emitPatch(st, sc, sn, raw, l, t,
                MidiPatchMapper.translate(channel, laneTracker.isAuthoritativeSpecial(l)));
    }

    private void emitInitialMidiDefaults(int raw, long t) {
        MelodyProgram.ChannelSnapshot d = defaultSnapshot();
        for (int ch = 0; ch < 16; ch++) {
            emitter.emitVolume(-1, -1, "default_level", raw, ch, t, computeMidiVolume(d));
            emitter.emitPan(-1, -1, "default_pan", raw, ch, t, computeMidiPan(d));
            emitter.emitPitchRange(-1, -1, "default_pitch_range", raw, ch, t, d.pitchRange);
            emitter.emitPitchBend(-1, -1, "default_pitch", raw, ch, t, computePitchBend(d));
            emitter.emitModulation(-1, -1, "default_modulation", raw, ch, t, d.modulation * 2);
        }
    }

    private void warnHostChannel(int l, String context) {
        if (warnings == null) return;
        String w = "Logical channel " + l
                + " is outside the host MIDI bridge\'s 16-channel surface"
                + (context == null || context.isEmpty() ? "" : " for " + context)
                + ".";
        if (!warnings.contains(w)) warnings.add(w);
    }

    private static int computeMidiVolume(MelodyProgram.ChannelSnapshot c) {
        return clamp(0, 127, c.level * 2);
    }

    private static int computeMidiPan(MelodyProgram.ChannelSnapshot c) {
        return clamp(0, 127, c.pan * 2);
    }

    private static int computePitchBend(MelodyProgram.ChannelSnapshot c) {
        return clamp(0, 16383, (8 * (c.pitchFine + 32 * c.pitchCoarse)) - 256);
    }

    private static boolean isProjectionChannel(int c) {
        return c >= 0 && c < 64;
    }

    private static boolean isHostChannel(int c) {
        return c >= 0 && c < 16;
    }

    private static int clamp(int a, int b, int v) {
        return Math.max(a, Math.min(b, v));
    }

    private static MelodyProgram.ChannelSnapshot defaultSnapshot() {
        return new MelodyProgram.ChannelSnapshot(
                0,
                false,
                0,
                0,
                DEFAULT_LEVEL,
                DEFAULT_PAN,
                DEFAULT_PITCH_COARSE,
                DEFAULT_PITCH_FINE,
                DEFAULT_PITCH_RANGE,
                DEFAULT_MODULATION,
                false,
                125,
                0,
                0);
    }

    static final class Result {
        final List<MidiPlan.CompiledNote> notes;
        final List<MidiPlan.MappedControlEvent> controls;
        final MidiLaneMapper.LaneTracker laneTracker;
        final long totalMidiTicks;

        Result(List<MidiPlan.CompiledNote> notes, List<MidiPlan.MappedControlEvent> controls,
                MidiLaneMapper.LaneTracker laneTracker, long totalMidiTicks) {
            this.notes = notes;
            this.controls = controls;
            this.laneTracker = laneTracker;
            this.totalMidiTicks = totalMidiTicks;
        }
    }
}
