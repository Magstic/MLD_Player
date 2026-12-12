package midi;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

import javax.sound.midi.InvalidMidiDataException;
import javax.sound.midi.MetaMessage;
import javax.sound.midi.MidiEvent;
import javax.sound.midi.MidiMessage;
import javax.sound.midi.MidiSystem;
import javax.sound.midi.Sequence;
import javax.sound.midi.ShortMessage;
import javax.sound.midi.SysexMessage;
import javax.sound.midi.Track;

/** Standard MIDI file framing, Java Sound input and timed playback events. */
public final class StandardMidiFile {
    private static final int HEADER = 0x4D546864;
    private static final int TRACK = 0x4D54726B;
    private static final Charset WINDOWS_JAPANESE = Charset.forName("MS932");
    private static final Charset SIMPLIFIED_CHINESE = Charset.forName("GB2312");

    public final int type;
    public final int trackCount;
    public final String title;
    public final String copyright;
    public final boolean ppq;
    public final long durationMicros;
    public final List<Event> events;

    private StandardMidiFile(int type, Sequence sequence) throws FormatException {
        Track[] tracks = sequence.getTracks();
        this.type = type;
        trackCount = tracks.length;
        title = title(sequence);
        String credit = "";
        for (Track track : tracks) {
            credit = trackText(track, 0x02);
            if (!credit.isEmpty()) break;
        }
        copyright = credit;

        float division = sequence.getDivisionType();
        int resolution = sequence.getResolution();
        if (resolution <= 0) throw new FormatException("Invalid MIDI timing resolution.");
        ppq = division == Sequence.PPQ;
        double microsPerTick = ppq ? 500000.0 / resolution : smpteMicrosPerTick(division, resolution);

        List<Event> timed = new ArrayList<Event>();
        double micros = 0.0;
        long previousTick = 0;
        for (MidiEvent event : orderedEvents(sequence)) {
            micros += (event.getTick() - previousTick) * microsPerTick;
            previousTick = event.getTick();
            MidiMessage message = event.getMessage();
            if (message instanceof MetaMessage) {
                int tempo = tempo((MetaMessage) message);
                if (ppq && tempo > 0) microsPerTick = (double) tempo / resolution;
            } else if (message instanceof SysexMessage
                    || (message instanceof ShortMessage && message.getStatus() < 0xF0)) {
                timed.add(new Event(Math.round(micros), message));
            }
        }
        durationMicros = Math.round(micros);
        events = Collections.unmodifiableList(timed);
    }

    public static StandardMidiFile read(InputStream input) throws IOException {
        final int type;
        try {
            type = MidiSystem.getMidiFileFormat(input).getType();
        } catch (InvalidMidiDataException e) {
            throw new FormatException(e);
        }
        if (type != 0 && type != 1) throw new FormatException("Unsupported MIDI file type: " + type);
        return new StandardMidiFile(type, readSequence(input));
    }

    public static Sequence readSequence(InputStream input) throws IOException {
        try {
            return MidiSystem.getSequence(input);
        } catch (InvalidMidiDataException e) {
            throw new FormatException(e);
        }
    }

    public static String title(Sequence sequence) {
        Track[] tracks = sequence.getTracks();
        return tracks.length == 0 ? "" : trackText(tracks[0], 0x03);
    }

    public static List<MidiEvent> orderedEvents(Sequence sequence) {
        List<MidiEvent> events = new ArrayList<MidiEvent>();
        for (Track track : sequence.getTracks()) {
            for (int index = 0; index < track.size(); index++) {
                events.add(track.get(index));
            }
        }
        events.sort(Comparator.comparingLong(MidiEvent::getTick));
        return events;
    }

    /** Returns the span of the declared MIDI chunks within a larger file, or zero. */
    public static int embeddedLength(ByteBuffer source, int offset) {
        int limit = source.limit();
        if (offset < 0 || offset > limit - 14 || source.getInt(offset) != HEADER) return 0;
        int headerSize = source.getInt(offset + 4);
        if (headerSize < 6 || headerSize > limit - offset - 8) return 0;
        int type = source.getShort(offset + 8) & 0xFFFF;
        int trackCount = source.getShort(offset + 10) & 0xFFFF;
        if (trackCount == 0 || type > 1 || (type == 0 && trackCount != 1)) return 0;

        int end = offset + 8 + headerSize;
        int tracks = 0;
        while (tracks < trackCount) {
            if (end > limit - 8) return 0;
            int id = source.getInt(end);
            if (id == HEADER) return 0;
            int size = source.getInt(end + 4);
            if (size < 0 || size > limit - end - 8) return 0;
            end += 8 + size;
            if (id == TRACK) tracks++;
        }
        return end - offset;
    }

    private static double smpteMicrosPerTick(float division, int resolution) {
        double frames = division == Sequence.SMPTE_30DROP ? 30000.0 / 1001.0 : division;
        return 1000000.0 / (frames * resolution);
    }

    private static int tempo(MetaMessage message) {
        if (message.getType() != 0x51) return 0;
        byte[] data = message.getData();
        return data.length != 3 ? 0 : ((data[0] & 0xFF) << 16) | ((data[1] & 0xFF) << 8) | (data[2] & 0xFF);
    }

    private static String trackText(Track track, int type) {
        for (int index = 0; index < track.size(); index++) {
            MidiMessage message = track.get(index).getMessage();
            if (!(message instanceof MetaMessage) || ((MetaMessage) message).getType() != type) continue;
            String text = decodeText(((MetaMessage) message).getData());
            int nul = text.indexOf('\0');
            text = (nul < 0 ? text : text.substring(0, nul)).trim();
            if (!text.isEmpty()) return text;
        }
        return "";
    }

    private static String decodeText(byte[] data) {
        String utf8 = tryDecode(data, StandardCharsets.UTF_8);
        if (utf8 != null) return utf8;

        String japanese = tryDecode(data, WINDOWS_JAPANESE);
        // GB2312 can appear as only halfwidth katakana and private-use characters in MS932.
        if (japanese != null && japanese.codePoints().anyMatch(cp -> cp > 0x7F
                && (cp < 0xFF61 || cp > 0xFF9F) && Character.getType(cp) != Character.PRIVATE_USE)) {
            return japanese;
        }

        String chinese = tryDecode(data, SIMPLIFIED_CHINESE);
        if (chinese != null && chinese.codePoints().anyMatch(Character::isIdeographic)) return chinese;
        return japanese == null ? "" : japanese;
    }

    private static String tryDecode(byte[] data, Charset charset) {
        try {
            return charset.newDecoder().decode(ByteBuffer.wrap(data)).toString();
        } catch (CharacterCodingException invalidText) {
            return null;
        }
    }

    public static final class Event {
        public final long micros;
        private final MidiMessage message;

        private Event(long micros, MidiMessage message) {
            this.micros = micros;
            this.message = (MidiMessage) message.clone();
        }

        public MidiMessage copyMessage() {
            return (MidiMessage) message.clone();
        }
    }

    public static final class FormatException extends IOException {
        private static final long serialVersionUID = 1L;

        private FormatException(String message) {
            super(message);
        }

        private FormatException(InvalidMidiDataException cause) {
            super("Invalid MIDI file: " + cause.getMessage(), cause);
        }
    }
}
