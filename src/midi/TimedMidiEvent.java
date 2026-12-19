package midi;

import java.util.Comparator;

import javax.sound.midi.InvalidMidiDataException;
import javax.sound.midi.MidiMessage;
import javax.sound.midi.ShortMessage;
import javax.sound.midi.SysexMessage;

/** A message on the playback clock. SMF events keep their original file order. */
public final class TimedMidiEvent {
    static final Comparator<TimedMidiEvent> PROJECTION_ORDER =
            Comparator.comparingLong((TimedMidiEvent event) -> event.micros)
                    .thenComparingInt(event -> event.channel)
                    .thenComparingInt(event -> event.order)
                    .thenComparingInt(event -> event.phase);

    public final long micros;
    public final int command;
    final int channel;
    final int data1;
    final int data2;
    private final int phase;
    private final int order;
    private final SysexMessage sysex;

    TimedMidiEvent(long micros, SysexMessage message) {
        this.micros = micros;
        sysex = (SysexMessage) message.clone();
        command = -1;
        channel = 0;
        data1 = 0;
        data2 = 0;
        phase = 0;
        order = 0;
    }

    TimedMidiEvent(long micros, int channel, MidiPlan.MappedControlEvent control) {
        this(micros, channel, control.status, control.data1, control.data2, control.executionOrder());
    }

    TimedMidiEvent(long micros, int channel, int command, int data1, int data2, int order) {
        this.micros = Math.max(0L, micros);
        this.channel = channel;
        this.command = command;
        this.data1 = data1;
        this.data2 = data2;
        this.order = order;
        sysex = null;

        // Only break ties after the source execution order has been respected.
        if (command == ShortMessage.NOTE_OFF) {
            phase = 0;
        } else if (command == ShortMessage.NOTE_ON) {
            phase = 2;
        } else {
            phase = 1;
        }
    }

    public static TimedMidiEvent silenceUntil(long micros) {
        return new TimedMidiEvent(micros, 0, -1, 0, 0, 0);
    }

    public boolean hasMessage() {
        return command >= 0 || sysex != null;
    }

    public boolean isAttack() {
        return command == ShortMessage.NOTE_ON && data2 > 0;
    }

    public MidiMessage copyMessage() {
        if (sysex != null) return (MidiMessage) sysex.clone();
        try {
            return new ShortMessage(command, channel, data1, data2);
        } catch (InvalidMidiDataException e) {
            throw new IllegalStateException("Invalid projected MIDI event.", e);
        }
    }
}
