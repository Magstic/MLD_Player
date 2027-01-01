package audio;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import mld.semantic.MachineSynthCommand;
import mld.semantic.MelodyProgram;
import mld.semantic.NativeProgram;
import mld.semantic.RohmCommand;
import mld.semantic.TimingModel;

/** Note and control events in native synth dispatch order. */
final class SynthEvent {
    static final int BLOCK_FRAMES = 128;
    private static final long BLOCK_MICROS = BLOCK_FRAMES * 1000000L / AudioPlaybackSource.NATIVE_SAMPLE_RATE;

    final int tick;
    final int order;
    final long micros;
    final long frame;
    final MachineSynthCommand machine;
    final MelodyProgram.NoteAction note;
    final MelodyProgram.NativeControl control;
    final TimingModel timing;

    private SynthEvent(long micros, int tick, int order, MachineSynthCommand machine,
            MelodyProgram.NoteAction note, MelodyProgram.NativeControl control,
            TimingModel timing, boolean ft) {
        this.tick = tick;
        this.order = order;
        this.micros = micros;
        frame = ft ? blockFrameAt(micros) : normalFrameAt(micros);
        this.machine = machine;
        this.note = note;
        this.control = control;
        this.timing = timing;
    }

    static List<SynthEvent> timeline(NativeProgram program, boolean ft,
            long startMicros, int lastRawTick) {
        List<SynthEvent> events = new ArrayList<SynthEvent>();
        for (MachineSynthCommand command : program.melody.machineSynthCommands) {
            boolean relevant = ft ? command.ftEffect != MachineSynthCommand.FtEffect.NONE
                    : command.rohm != null && command.rohm.type != RohmCommand.Type.UNVERIFIED;
            if (relevant && command.rawTick <= lastRawTick) {
                events.add(new SynthEvent(microsAt(program, startMicros, command.rawTick),
                        command.rawTick, command.order, command, null, null, program.timing, ft));
            }
        }
        for (MelodyProgram.NoteAction note : program.melody.noteActions) {
            if (note.rawTick <= lastRawTick) events.add(new SynthEvent(microsAt(program, startMicros, note.rawTick),
                    note.rawTick, note.order, null, note, null, program.timing, ft));
        }
        for (MelodyProgram.NativeControl control : program.melody.controls) {
            if (control.rawTick <= lastRawTick) events.add(new SynthEvent(microsAt(program, startMicros, control.rawTick),
                    control.rawTick, control.order, null, null, control, program.timing, ft));
        }
        events.sort(Comparator.comparingInt((SynthEvent event) -> event.tick).thenComparingInt(event -> event.order));
        return events;
    }

    private static long microsAt(NativeProgram program, long startMicros, int rawTick) {
        return AudioPlaybackSource.safeAdd(startMicros, AudioPlaybackSource.playbackMicrosAt(program, rawTick));
    }

    // The normal backend dispatches through the end of the next DSP block before rendering it.
    private static long normalFrameAt(long micros) {
        return Math.max(0L, micros - 1L) / BLOCK_MICROS * BLOCK_FRAMES;
    }

    static long blockFrameAt(long micros) {
        return micros / BLOCK_MICROS * BLOCK_FRAMES;
    }

    int channel() {
        return note != null ? note.logicalChannel : control.logicalChannel;
    }
}
