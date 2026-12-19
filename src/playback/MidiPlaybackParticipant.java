package playback;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.function.Consumer;

import javax.sound.midi.InvalidMidiDataException;
import javax.sound.midi.MidiEvent;
import javax.sound.midi.MidiMessage;
import javax.sound.midi.Sequence;
import javax.sound.midi.ShortMessage;
import javax.sound.midi.Track;

import midi.MidiLiveProjector;
import midi.TimedMidiEvent;
import mld.semantic.NativeLoopRuntime;

/** Direct host-MIDI scheduler driven by the shared monotonic transport clock. */
final class MidiPlaybackParticipant implements AutoCloseable {
    private static final long LATE_RECOVERY_MICROS = 250000L;
    private static final int MAX_IMMEDIATE_MESSAGES = 256;
    private static final int[] PITCH_RANGE_CONTROLS = {101, 100, 6, 38};

    private final Consumer<List<MidiMessage>> sendBatch;
    private final TransportTimeline timeline;
    private final List<TimedMidiEvent> initialEvents;
    private final PlaybackContent content;
    private NativeLoopRuntime nativeRuntime;
    private MidiLiveProjector liveProjector;
    private final int[][] activeNotes = new int[16][128];
    private final int[][] noteVelocities = new int[16][128];
    private final int[][] controllers = filled(16, 128, -1);
    private final int[] programs = filled(16, -1);
    private final int[] channelPressure = filled(16, -1);
    private final int[] pitchBend = filled(16, -1);

    private List<TimedMidiEvent> events;
    private int eventIndex;
    private long linearPass;
    private boolean closed;

    private MidiPlaybackParticipant(PlaybackContent content, TransportTimeline timeline,
            Consumer<List<MidiMessage>> sendBatch) {
        this.sendBatch = sendBatch;
        this.timeline = timeline;
        this.content = content;
        initialEvents = initialEvents(content);
        events = initialEvents;
        if (timeline.nativeLoop) resetNativeRuntime();
    }

    static MidiPlaybackParticipant open(
            PlaybackContent content,
            TransportTimeline timeline,
            Consumer<List<MidiMessage>> sendBatch) {
        if (content == null || !content.hasMidi() || timeline == null || sendBatch == null) {
            throw new IllegalArgumentException(
                    "MIDI playback requires events, transport, and output.");
        }
        if (timeline.nativeLoop && content.program.nativeLoop == null) {
            throw new IllegalArgumentException("Native infinite transport requires a continuing semantic loop plan.");
        }
        return new MidiPlaybackParticipant(content, timeline, sendBatch);
    }

    void sync(long transportMicros) {
        if (closed) return;
        long now = Math.max(0L, transportMicros);
        Scheduled first = nextScheduled();
        if (first != null && now - first.transportMicros > LATE_RECOVERY_MICROS) {
            fastForward(now);
            return;
        }

        List<MidiMessage> due = new ArrayList<MidiMessage>();
        int messageCount = 0;
        while (true) {
            Scheduled scheduled = nextScheduled();
            if (scheduled == null || scheduled.transportMicros > now) break;
            if (scheduled.event.hasMessage()) {
                MidiMessage message = scheduled.event.copyMessage();
                due.add(message);
                trackState(message);
                messageCount++;
            }
            eventIndex++;
            if (messageCount > MAX_IMMEDIATE_MESSAGES) {
                if (content.standardMidi == null) {
                    sendOutputReset();
                    fastForwardRemainder(now);
                    sendStateSnapshot();
                    return;
                }
                dispatch(due);
                due.clear();
                messageCount = 0;
            }
            if (timeline.nativeLoop && eventIndex == events.size() && !due.isEmpty()) {
                // Projecting the next cycle can take longer than the current MIDI deadline.
                dispatch(due);
                due.clear();
            }
        }
        dispatch(due);
    }

    long microsUntilNextEvent(long transportMicros) {
        Scheduled scheduled = nextScheduled();
        if (scheduled == null) return Long.MAX_VALUE;
        return Math.max(0L, scheduled.transportMicros - Math.max(0L, transportMicros));
    }

    void pause() {
        if (!closed) sendOutputReset();
    }

    void resume() {
        if (!closed) sendStateSnapshot();
    }

    void seek(long targetMicros) {
        if (closed) return;
        releaseActiveNotes();
        sendOutputReset();
        for (int channel = 0; channel < 16; channel++) {
            Arrays.fill(controllers[channel], -1);
            if (programs[channel] >= 0) programs[channel] = 0;
        }
        Arrays.fill(channelPressure, -1);
        Arrays.fill(pitchBend, -1);

        events = initialEvents;
        eventIndex = 0;
        linearPass = 0L;
        if (timeline.nativeLoop) {
            resetNativeRuntime();
            timeline.resetNativeCycle();
        }
        while (true) {
            Scheduled scheduled = nextScheduled();
            if (scheduled == null || scheduled.transportMicros >= targetMicros) return;
            TimedMidiEvent event = scheduled.event;
            if (event.command >= 0 && event.command != ShortMessage.NOTE_ON
                    && event.command != ShortMessage.NOTE_OFF) {
                trackState(event.copyMessage());
            }
            eventIndex++;
        }
    }

    private void resetNativeRuntime() {
        nativeRuntime = content.program.nativeLoop.openRuntime();
        liveProjector = new MidiLiveProjector(content.midi, content.program, content::isRenderedByPcm,
                content.audio == null ? cycle -> order -> false : content.audio.liveSynthNotes());
    }

    private Scheduled nextScheduled() {
        if (eventIndex == events.size()) {
            if (timeline.nativeLoop) {
                loadNextNativeCycle();
            } else {
                if (events.isEmpty()) return null;
                if (!timeline.infinite && linearPass + 1 >= timeline.totalPasses) return null;
                linearPass++;
            }
            eventIndex = 0;
        }

        TimedMidiEvent event = events.get(eventIndex);
        long base = safeMultiply(linearPass, timeline.baseDurationMicros);
        return new Scheduled(safeAdd(base, event.micros), event);
    }

    private void loadNextNativeCycle() {
        NativeLoopRuntime.Cycle cycle = nativeRuntime.nextCycle();
        timeline.observeNativeCycle(cycle);
        events = liveProjector.project(cycle);
        if (events.isEmpty()) {
            // Wait for the silent cycle to end before projecting another.
            events = Collections.singletonList(TimedMidiEvent.silenceUntil(cycle.transportEndMicros));
        }
    }

    private void fastForward(long now) {
        sendOutputReset();
        fastForwardRemainder(now);
        sendStateSnapshot();
    }

    private void fastForwardRemainder(long now) {
        while (true) {
            Scheduled scheduled = nextScheduled();
            if (scheduled == null || scheduled.transportMicros > now) return;
            if (scheduled.event.hasMessage()) trackState(scheduled.event.copyMessage());
            eventIndex++;
        }
    }

    private void trackState(MidiMessage event) {
        if (!(event instanceof ShortMessage)) return;
        ShortMessage message = (ShortMessage) event;
        int command = message.getCommand();
        int channel = message.getChannel();
        if (command == ShortMessage.NOTE_ON) {
            int note = message.getData1();
            if (message.getData2() > 0) {
                if (activeNotes[channel][note] < Integer.MAX_VALUE) activeNotes[channel][note]++;
                noteVelocities[channel][note] = message.getData2();
            } else if (activeNotes[channel][note] > 0) {
                activeNotes[channel][note]--;
            }
        } else if (command == ShortMessage.NOTE_OFF) {
            int note = message.getData1();
            if (activeNotes[channel][note] > 0) activeNotes[channel][note]--;
        } else if (command == ShortMessage.CONTROL_CHANGE) {
            int controller = message.getData1();
            if (controller == 120 || controller == 123) {
                Arrays.fill(activeNotes[channel], 0);
            } else {
                controllers[channel][controller] = message.getData2();
            }
        } else if (command == ShortMessage.PROGRAM_CHANGE) {
            programs[channel] = message.getData1();
        } else if (command == ShortMessage.CHANNEL_PRESSURE) {
            channelPressure[channel] = message.getData1();
        } else if (command == ShortMessage.PITCH_BEND) {
            pitchBend[channel] = message.getData1() | (message.getData2() << 7);
        }
    }

    private void sendOutputReset() {
        List<MidiMessage> messages = new ArrayList<MidiMessage>(32);
        for (int channel = 0; channel < 16; channel++) {
            messages.add(shortMessage(ShortMessage.CONTROL_CHANGE, channel, 120, 0));
            messages.add(shortMessage(ShortMessage.CONTROL_CHANGE, channel, 64, 0));
        }
        dispatch(messages);
    }

    private void sendStateSnapshot() {
        List<MidiMessage> messages = new ArrayList<MidiMessage>();
        for (int channel = 0; channel < 16; channel++) {
            for (int controller = 0; controller < 128; controller++) {
                if (controller == 6 || controller == 38 || controller == 100
                        || controller == 101 || controller == 120 || controller == 123) continue;
                addControllerSnapshot(messages, channel, controller);
            }
            if (programs[channel] >= 0) {
                messages.add(shortMessage(ShortMessage.PROGRAM_CHANGE, channel, programs[channel], 0));
            }
            if (channelPressure[channel] >= 0) {
                messages.add(shortMessage(
                        ShortMessage.CHANNEL_PRESSURE, channel, channelPressure[channel], 0));
            }
            for (int controller : PITCH_RANGE_CONTROLS) {
                addControllerSnapshot(messages, channel, controller);
            }
            if (pitchBend[channel] >= 0) {
                messages.add(shortMessage(
                        ShortMessage.PITCH_BEND,
                        channel,
                        pitchBend[channel] & 0x7F,
                        (pitchBend[channel] >>> 7) & 0x7F));
            }
            for (int note = 0; note < 128; note++) {
                if (activeNotes[channel][note] <= 0) continue;
                messages.add(shortMessage(
                        ShortMessage.NOTE_ON,
                        channel,
                        note,
                        Math.max(1, noteVelocities[channel][note])));
            }
        }
        dispatch(messages);
    }

    private void addControllerSnapshot(List<MidiMessage> messages, int channel, int controller) {
        int value = controllers[channel][controller];
        if (value >= 0) messages.add(shortMessage(ShortMessage.CONTROL_CHANGE, channel, controller, value));
    }

    private void releaseActiveNotes() {
        List<MidiMessage> messages = new ArrayList<MidiMessage>();
        for (int channel = 0; channel < 16; channel++) {
            for (int note = 0; note < 128; note++) {
                if (activeNotes[channel][note] > 0) {
                    messages.add(shortMessage(ShortMessage.NOTE_OFF, channel, note, 0));
                    activeNotes[channel][note] = 0;
                }
            }
            messages.add(shortMessage(ShortMessage.CONTROL_CHANGE, channel, 64, 0));
        }
        dispatch(messages);
    }

    private void dispatch(List<MidiMessage> messages) {
        if (!messages.isEmpty()) sendBatch.accept(messages);
    }

    private static ShortMessage shortMessage(
            int command, int channel, int data1, int data2) {
        ShortMessage message = new ShortMessage();
        try {
            message.setMessage(command, channel, data1, data2);
            return message;
        } catch (InvalidMidiDataException e) {
            throw new IllegalStateException("Invalid projected MIDI event.", e);
        }
    }

    @Override
    public void close() {
        if (closed) return;
        releaseActiveNotes();
        closed = true;
    }

    // Sample by note count so rests and long intros do not dominate. Keep
    // controls and releases across gaps, but skip their time and new attacks.
    static Sequence levelPreview(PlaybackContent content) throws InvalidMidiDataException {
        Sequence preview = new Sequence(Sequence.PPQ, 5000);
        Track track = preview.createTrack();
        List<TimedMidiEvent> events = initialEvents(content);
        long[] attacks = events.stream().filter(TimedMidiEvent::isAttack).mapToLong(e -> e.micros).toArray();
        if (attacks.length == 0) return preview;
        final int slices = 6;
        final long length = 1200000L;
        boolean shortScore = attacks[attacks.length - 1] < slices * length;
        int slice = 0;
        long end = shortScore ? slices * length : 0L;
        long skipped = 0L;
        for (TimedMidiEvent event : events) {
            while (!shortScore && slice < slices) {
                long start = attacks[(2 * slice + 1) * attacks.length / (2 * slices)];
                if (start > event.micros) break;
                skipped += Math.max(0L, start - end);
                end = start + length;
                slice++;
            }
            if (event.micros >= end && event.isAttack()) continue;
            MidiMessage message = event.copyMessage();
            if (message instanceof ShortMessage) {
                // At 5000 PPQ and the SMF default tempo, each tick is 100 us.
                track.add(new MidiEvent(message, (Math.min(event.micros, end) - skipped) / 100L));
            }
        }
        return preview;
    }

    private static List<TimedMidiEvent> initialEvents(PlaybackContent content) {
        if (content.standardMidi != null) return content.standardMidi.events;
        return MidiLiveProjector.initialEvents(content.midi, content.program, content::isRenderedByPcm);
    }

    private static int[] filled(int count, int value) {
        int[] values = new int[count];
        Arrays.fill(values, value);
        return values;
    }

    private static int[][] filled(int rows, int columns, int value) {
        int[][] values = new int[rows][columns];
        for (int row = 0; row < rows; row++) Arrays.fill(values[row], value);
        return values;
    }

    private static long safeMultiply(long left, long right) {
        if (left == 0L || right == 0L) return 0L;
        if (left > Long.MAX_VALUE / right) return Long.MAX_VALUE;
        return left * right;
    }

    private static long safeAdd(long left, long right) {
        if (right > 0L && left > Long.MAX_VALUE - right) return Long.MAX_VALUE;
        return left + right;
    }

    private static final class Scheduled {
        final long transportMicros;
        final TimedMidiEvent event;

        Scheduled(long transportMicros, TimedMidiEvent event) {
            this.transportMicros = transportMicros;
            this.event = event;
        }
    }
}
