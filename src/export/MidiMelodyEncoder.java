package export;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

import javax.sound.midi.InvalidMidiDataException;
import javax.sound.midi.MetaMessage;
import javax.sound.midi.MidiEvent;
import javax.sound.midi.MidiMessage;
import javax.sound.midi.Sequence;
import javax.sound.midi.ShortMessage;
import javax.sound.midi.SysexMessage;
import javax.sound.midi.Track;

import mld.format.MldWriter;

/** Encodes an SMF melody using the ordinary MFi track commands. */
final class MidiMelodyEncoder {
    private static final int DRUM_CHANNEL = 9;
    private static final int MAX_GATE = 255;
    private static final String OMITTED_CONTROL = "Some MIDI controls were omitted.";
    private static final int[] MFI1_PROGRAMS = {0, 9, 16, 24, 13, 74};
    private static final int[] MFI1_PATCH_BY_GM_FAMILY = {0, 1, 2, 3, 3, 2, 2, 4, 5, 5, 5, 2, 1, 2, 4, 0};

    private final MfiVersion version;
    private final int timebase;
    private final int tempoCommand;
    private final Channel[] channels = new Channel[16];
    private final List<List<Event>> tracks = new ArrayList<List<Event>>();
    private final Set<String> warnings = new LinkedHashSet<String>();
    private int resolution;
    private int tempo = 120;
    private int order;

    MidiMelodyEncoder(MfiVersion version) {
        this.version = version;
        this.timebase = version.isVersion3() ? 480 : 48;
        this.tempoCommand = version.isVersion3() ? 0xCD : 0xC3;
    }

    byte[] encode(Sequence midi) throws IOException, InvalidMidiDataException {
        if (midi.getDivisionType() != Sequence.PPQ) {
            throw new InvalidMidiDataException("SMPTE MIDI timing is unsupported.");
        }
        if (midi.getTickLength() * (double) timebase / midi.getResolution() >= Integer.MAX_VALUE - 255) {
            throw new InvalidMidiDataException("The MIDI timeline is too long.");
        }
        resolution = midi.getResolution();
        List<MidiEvent> events = collectEvents(midi);
        setupTracks(events);
        system(0, 0, tempoCommand, tempo);
        if (channels[DRUM_CHANNEL] != null) {
            system(0, 0, 0xBA, (channels[DRUM_CHANNEL].lane << 3) | 1);
        }

        for (MidiEvent event : events) {
            order++;
            MidiMessage message = event.getMessage();
            if (message instanceof ShortMessage) {
                ShortMessage channel = (ShortMessage) message;
                if (channels[channel.getChannel()] != null) {
                    channelEvent(channel, event.getTick());
                }
            } else if (message instanceof MetaMessage && ((MetaMessage) message).getType() == 0x51) {
                tempo((MetaMessage) message, tick(event.getTick()));
            } else if (message instanceof SysexMessage) {
                warnings.add("System exclusive data was omitted.");
            }
        }
        int end = tick(midi.getTickLength());
        for (Channel channel : channels) {
            if (channel != null) {
                if (releaseAll(channel, end, false)) {
                    warnings.add("Notes left active at the end were released.");
                }
            }
        }
        List<byte[]> payloads = new ArrayList<byte[]>(tracks.size());
        for (List<Event> track : tracks) {
            payloads.add(encodeTrack(track, end));
        }
        return new MldWriter().writeMelody(version.version, version != MfiVersion.MFI_1, payloads);
    }

    Set<String> warnings() {
        return warnings;
    }

    private static List<MidiEvent> collectEvents(Sequence midi) {
        List<MidiEvent> events = new ArrayList<MidiEvent>();
        for (Track track : midi.getTracks()) {
            for (int index = 0; index < track.size(); index++) {
                events.add(track.get(index));
            }
        }
        events.sort(Comparator.comparingLong(MidiEvent::getTick));
        return events;
    }

    private void setupTracks(List<MidiEvent> events) throws InvalidMidiDataException {
        boolean[] sounding = new boolean[16];
        for (MidiEvent event : events) {
            if (event.getMessage() instanceof ShortMessage) {
                ShortMessage message = (ShortMessage) event.getMessage();
                if (message.getCommand() == ShortMessage.NOTE_ON && message.getData2() > 0) {
                    sounding[message.getChannel()] = true;
                }
            }
        }
        int count = 0;
        int lastLane = -1;
        for (int index = 0; index < sounding.length; index++) {
            if (!sounding[index]) {
                continue;
            }
            boolean legacy = version == MfiVersion.MFI_1;
            if (legacy && (index == DRUM_CHANNEL || count == 4)) {
                throw new InvalidMidiDataException("MFi 1 supports up to four melodic channels in this converter.");
            }
            lastLane = legacy ? count : index;
            channels[index] = new Channel(lastLane, index == DRUM_CHANNEL);
            count++;
        }
        if (count == 0) {
            throw new InvalidMidiDataException("No melody notes.");
        }
        for (int index = 0; index <= lastLane / 4; index++) {
            tracks.add(new ArrayList<Event>());
        }
    }

    private int tick(long midiTick) {
        long scaled = midiTick * timebase;
        if (scaled % resolution != 0) {
            warnings.add("Timing was rounded to " + timebase + " ticks per quarter note.");
        }
        return (int) ((scaled + resolution / 2) / resolution);
    }

    private void tempo(MetaMessage message, int tick) throws InvalidMidiDataException {
        byte[] data = message.getData();
        if (data.length != 3) {
            throw new InvalidMidiDataException("Invalid MIDI tempo.");
        }
        int micros = ((data[0] & 255) << 16) | ((data[1] & 255) << 8) | (data[2] & 255);
        if (micros == 0) {
            throw new InvalidMidiDataException("Invalid MIDI tempo.");
        }
        int bpm = Math.max(20, Math.min(255, (60_000_000 + micros / 2) / micros));
        if (Math.abs(60_000_000.0 / bpm - micros) > 1.0) {
            warnings.add("Tempo was rounded to an integer between 20 and 255 BPM.");
        }
        if (bpm != tempo) {
            system(0, tick, tempoCommand, bpm);
            tempo = bpm;
        }
    }

    private void channelEvent(ShortMessage message, long sourceTick) throws InvalidMidiDataException {
        Channel channel = channels[message.getChannel()];
        int tick = tick(sourceTick);
        int key = message.getData1();
        int value = message.getData2();
        switch (message.getCommand()) {
            case ShortMessage.NOTE_ON:
                if (value > 0) {
                    startNote(channel, sourceTick, tick, key, value);
                    break;
                }
                releaseKey(channel, tick, key);
                break;
            case ShortMessage.NOTE_OFF:
                releaseKey(channel, tick, key);
                break;
            case ShortMessage.PROGRAM_CHANGE:
                program(channel, tick, key);
                break;
            case ShortMessage.CONTROL_CHANGE:
                controller(channel, tick, key, value);
                break;
            case ShortMessage.PITCH_BEND:
                if (version.isVersion3()) {
                    pitchBend(channel, tick, key | (value << 7));
                } else {
                    warnings.add("Pitch bend requires MFi 3.");
                }
                break;
            case ShortMessage.CHANNEL_PRESSURE:
            case ShortMessage.POLY_PRESSURE:
                warnings.add("Aftertouch was omitted.");
                break;
            default:
                break;
        }
    }

    private void startNote(Channel channel, long sourceTick, int tick, int key, int velocity)
            throws InvalidMidiDataException {
        Note previous = channel.notes[key];
        if (previous != null) {
            if (!previous.released) {
                if (previous.sourceTick == sourceTick && previous.velocity == velocity) {
                    return;
                }
                throw new InvalidMidiDataException("Overlapping note-ons for MIDI pitch " + key + ".");
            }
            finishNote(channel, key, tick);
        }
        int pitch = key - (channel.drums ? 35 : 45);
        int octave = 0;
        if (version != MfiVersion.MFI_1) {
            if (pitch > 62) {
                pitch -= 12;
                octave = 1;
            } else if (pitch < -12) {
                pitch += 24;
                octave = 2;
            } else if (pitch < 0) {
                pitch += 12;
                octave = 3;
            }
        } else if (velocity < 126) {
            warnings.add("MFi 1 uses a fixed note velocity.");
        }
        if (pitch < 0 || pitch > 62) {
            throw new InvalidMidiDataException("MIDI pitch " + key + " is outside the selected MFi range.");
        }
        int status = ((channel.lane & 3) << 6) | pitch;
        channel.notes[key] = new Note(sourceTick, velocity, tick, order, status,
                (Math.max(1, velocity / 2) << 2) | octave);
    }

    private void releaseKey(Channel channel, int tick, int key) {
        Note note = channel.notes[key];
        if (note == null || note.released) {
            return;
        }
        if (channel.sustain) {
            note.released = true;
        } else {
            finishNote(channel, key, tick);
        }
    }

    private boolean releaseAll(Channel channel, int tick, boolean releasedOnly) {
        boolean unfinished = false;
        for (int key = 0; key < channel.notes.length; key++) {
            Note note = channel.notes[key];
            if (note != null && (!releasedOnly || note.released)) {
                unfinished |= !note.released;
                finishNote(channel, key, tick);
            }
        }
        return unfinished;
    }

    private void finishNote(Channel channel, int key, int end) {
        Note note = channel.notes[key];
        channel.notes[key] = null;
        end = Math.max(note.tick + 1, end);
        int start = note.tick;
        while (true) {
            int gate = Math.min(end - start, MAX_GATE);
            byte[] data = version == MfiVersion.MFI_1
                    ? new byte[] {(byte) note.status, (byte) gate}
                    : new byte[] {(byte) note.status, (byte) gate, (byte) note.attribute};
            tracks.get(channel.lane / 4).add(new Event(start, note.order, data));
            if (end - start <= MAX_GATE) {
                break;
            }
            // A same-key event refreshes the gate if it arrives before expiry.
            start += MAX_GATE - 1;
        }
    }

    private void program(Channel channel, int tick, int program) {
        if (channel.drums) {
            if (program != 0) {
                warnings.add("Percussion uses the standard GM kit.");
            }
            return;
        }
        if (version != MfiVersion.MFI_1) {
            control(channel, tick, 0xE1, 2 + (program >> 6));
            control(channel, tick, 0xE0, program & 63);
            return;
        }
        for (int patch = 0; patch < MFI1_PROGRAMS.length; patch++) {
            if (MFI1_PROGRAMS[patch] == program) {
                control(channel, tick, 0xE0, patch);
                return;
            }
        }
        control(channel, tick, 0xE0, MFI1_PATCH_BY_GM_FAMILY[program / 8]);
        warnings.add("Some GM instruments were matched to an available MFi 1 instrument.");
    }

    private void controller(Channel channel, int tick, int controller, int value) {
        switch (controller) {
            case 0:
            case 32:
                if (value != 0) {
                    warnings.add("Bank variations were matched to the corresponding GM instruments.");
                }
                break;
            case 1:
            case 10:
                if (controller == 1 ? version.isVersion3() : version != MfiVersion.MFI_1) {
                    control(channel, tick, controller == 1 ? 0xEA : 0xE3, value >> 1);
                } else {
                    warnings.add(controller == 1 ? "Modulation requires MFi 3." : "Pan requires MFi 2 or later.");
                }
                break;
            case 7:
            case 11:
                if (controller == 7) {
                    channel.volume = value;
                } else {
                    channel.expression = value;
                }
                control(channel, tick, 0xE2, (63 * channel.volume * channel.expression + 8064) / 16129);
                break;
            case 64:
                channel.sustain = value >= 64;
                if (!channel.sustain) {
                    releaseAll(channel, tick, true);
                }
                break;
            case 120:
                releaseAll(channel, tick, false);
                break;
            case 123:
                for (int key = 0; key < channel.notes.length; key++) {
                    releaseKey(channel, tick, key);
                }
                break;
            case 100:
                channel.rpnLsb = value;
                break;
            case 101:
                channel.rpnMsb = value;
                break;
            case 6:
                if (version.isVersion3() && channel.rpnMsb == 0 && channel.rpnLsb == 0) {
                    control(channel, tick, 0xE7, Math.min(24, value));
                    if (value > 24) {
                        warnings.add("The pitch-bend range was limited to 24 semitones.");
                    }
                } else {
                    warnings.add(OMITTED_CONTROL);
                }
                break;
            default:
                warnings.add(OMITTED_CONTROL);
                break;
        }
    }

    private void pitchBend(Channel channel, int tick, int bend) {
        int packed = Math.min(2079, (bend + 260) / 8);
        int coarse = Math.min(63, packed / 32);
        control(channel, tick, 0xE9, packed - coarse * 32);
        control(channel, tick, 0xE4, coarse);
    }

    private void control(Channel channel, int tick, int command, int value) {
        system(channel.lane / 4, tick, command, ((channel.lane & 3) << 6) | value);
    }

    private void system(int track, int tick, int command, int value) {
        tracks.get(track).add(new Event(tick, order, new byte[] {(byte) 0xFF, (byte) command, (byte) value}));
    }

    private static byte[] encodeTrack(List<Event> events, int end) {
        events.sort(Comparator.comparingInt((Event event) -> event.tick).thenComparingInt(event -> event.order));
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        int tick = 0;
        for (Event event : events) {
            writeDelta(output, event.tick - tick);
            output.write(event.data, 0, event.data.length);
            tick = event.tick;
        }
        writeDelta(output, Math.max(0, end - tick));
        output.write(0xFF);
        output.write(0xDF);
        output.write(0);
        return output.toByteArray();
    }

    private static void writeDelta(ByteArrayOutputStream output, int delta) {
        while (delta > 255) {
            output.write(255);
            output.write(0xFF);
            output.write(0xDE);
            output.write(0);
            delta -= 255;
        }
        output.write(delta);
    }

    private static final class Event {
        final int tick;
        final int order;
        final byte[] data;

        Event(int tick, int order, byte[] data) {
            this.tick = tick;
            this.order = order;
            this.data = data;
        }
    }

    private static final class Channel {
        final int lane;
        final boolean drums;
        final Note[] notes = new Note[128];
        int volume = 127;
        int expression = 127;
        int rpnMsb = 127;
        int rpnLsb = 127;
        boolean sustain;

        Channel(int lane, boolean drums) {
            this.lane = lane;
            this.drums = drums;
        }
    }

    private static final class Note {
        final long sourceTick;
        final int velocity;
        final int tick;
        final int order;
        final int status;
        final int attribute;
        boolean released;

        Note(long sourceTick, int velocity, int tick, int order, int status, int attribute) {
            this.sourceTick = sourceTick;
            this.velocity = velocity;
            this.tick = tick;
            this.order = order;
            this.status = status;
            this.attribute = attribute;
        }
    }
}
