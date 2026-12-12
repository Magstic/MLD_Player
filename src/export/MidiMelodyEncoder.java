package export;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Set;

import javax.sound.midi.InvalidMidiDataException;
import javax.sound.midi.MetaMessage;
import javax.sound.midi.MidiEvent;
import javax.sound.midi.MidiMessage;
import javax.sound.midi.Sequence;
import javax.sound.midi.ShortMessage;
import javax.sound.midi.SysexMessage;

import midi.StandardMidiFile;
import mld.format.MldWriter;

/** Arranges an SMF melody and writes the selected handset's track commands. */
final class MidiMelodyEncoder {
    private static final int DRUM_CHANNEL = 9;
    private static final int MAX_GATE = 255;
    private static final int PITCH_BEND = 0x100;
    private static final int MODULATION = 0x101;
    private static final String OMITTED_CONTROL = "Some MIDI controls were omitted.";
    private static final String OMITTED_PITCH = "Some melody notes were omitted because they are outside the handset's range.";
    private static final int[] MFI1_PROGRAMS = {0, 9, 16, 24, 13, 74};
    private static final int[] MFI1_PATCH_BY_GM_FAMILY = {0, 1, 2, 3, 3, 2, 2, 4, 5, 5, 5, 2, 1, 2, 4, 0};
    private static final Comparator<Event> EVENT_ORDER = Comparator.comparingInt((Event event) -> event.tick)
            .thenComparingInt(event -> event.order);

    private final MelodyMldTarget target;
    private final int timebase;
    private final int tempoCommand;
    private final Channel[] channels = new Channel[16];
    private final List<List<Event>> tracks = new ArrayList<List<Event>>();
    private final List<Note> notes = new ArrayList<Note>();
    private final Set<String> warnings = new LinkedHashSet<String>();
    private int resolution;
    private int tempo = 120;
    private int order;

    MidiMelodyEncoder(MelodyMldTarget target) {
        this.target = target;
        this.timebase = target.timebase();
        this.tempoCommand = timebase == 120 ? 0xCB : 0xC3;
    }

    byte[] encode(Sequence midi, String fallbackTitle) throws IOException, InvalidMidiDataException {
        if (midi.getDivisionType() != Sequence.PPQ) {
            throw new InvalidMidiDataException("SMPTE MIDI timing is unsupported.");
        }
        if (midi.getTickLength() * (double) timebase / midi.getResolution() >= Integer.MAX_VALUE - 255) {
            throw new InvalidMidiDataException("The MIDI timeline is too long.");
        }
        resolution = midi.getResolution();
        List<MidiEvent> events = StandardMidiFile.orderedEvents(midi);
        setupTracks(events);
        system(0, 0, tempoCommand, tempo);
        if (!target.legacy()) initializeModern();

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
                exclusive((SysexMessage) message, event.getTick());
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
        notes.sort(Comparator.comparingInt((Note note) -> note.tick)
                .thenComparingInt(note -> -note.velocity)
                .thenComparingInt(note -> -note.key)
                .thenComparingInt(note -> note.order));
        List<Event> arranged = target.legacy() ? arrangeLegacy() : arrangeModern();
        if (arranged.isEmpty()) {
            throw new InvalidMidiDataException("No notes fit the selected handset.");
        }
        for (Event note : arranged) end = Math.max(end, note.end);
        for (List<Event> track : tracks) {
            track.sort(EVENT_ORDER);
        }
        String title = StandardMidiFile.title(midi);
        return encodeWithinLimit(title.isEmpty() ? fallbackTitle : title, end, arranged.get(0).tick);
    }

    Set<String> warnings() {
        return warnings;
    }

    private void setupTracks(List<MidiEvent> events) {
        boolean[] sounding = new boolean[16];
        for (MidiEvent event : events) {
            if (event.getMessage() instanceof ShortMessage) {
                ShortMessage message = (ShortMessage) event.getMessage();
                if (message.getCommand() == ShortMessage.NOTE_ON && message.getData2() > 0) {
                    boolean drums = message.getChannel() == DRUM_CHANNEL;
                    if (outsideHandsetRange(message.getData1(), drums)) {
                        warnings.add(drums ? "Some percussion keys were omitted." : OMITTED_PITCH);
                    } else {
                        sounding[message.getChannel()] = true;
                    }
                }
            }
        }
        boolean reserveEffects = target.reservesEffectsLane();
        int effectsReplacement = -1;
        if (reserveEffects && sounding[10]) {
            for (int lane = 0; lane < 16; lane++) {
                if (lane != DRUM_CHANNEL && !sounding[lane]) {
                    effectsReplacement = lane;
                    break;
                }
            }
            if (effectsReplacement == -1) warnings.add("A MIDI channel was omitted to reserve the effects channel.");
        }
        for (int index = 0; index < sounding.length; index++) {
            if (!sounding[index]) continue;
            int lane = reserveEffects && index == 10 ? effectsReplacement : index;
            if (lane >= 0) {
                channels[index] = new Channel(lane, index == DRUM_CHANNEL);
            }
        }
        for (int index = 0; index < (target.legacy() ? 1 : 4); index++) {
            tracks.add(new ArrayList<Event>());
        }
    }

    private void initializeModern() {
        boolean yamahaMfi4 = target == MelodyMldTarget.N901 || target == MelodyMldTarget.N902;
        boolean necYamaha = target == MelodyMldTarget.N504 || target == MelodyMldTarget.N505 || yamahaMfi4;
        if (necYamaha) {
            int[] parts = new int[20];
            parts[0] = 0x11;
            parts[1] = 1;
            parts[2] = 0xF2;
            parts[3] = 7;
            parts[4 + DRUM_CHANNEL] = 0x30;
            machine(0, 0, parts);
        } else if (target == MelodyMldTarget.SO505) {
            int[] parts = new int[19];
            parts[0] = 0x31;
            parts[1] = 0x10;
            parts[2] = 8;
            parts[3 + DRUM_CHANNEL] = 0x30;
            machine(0, 0, parts);
        }
        if (target.sound != MelodyMldTarget.Sound.MA2 && channels[DRUM_CHANNEL] != null) {
            system(0, 0, 0xBA, (DRUM_CHANNEL << 3) | 1);
        }
        if (target.reservesEffectsLane()) {
            system(0, 0, 0xBA, (10 << 3) | 1);
        }
        if (necYamaha) {
            machine(0, 0, 0x11, 1, 0xF3, 3, yamahaMfi4 ? 8 : 0);
            machine(0, 0, 0x11, 1, 0xF3, 1, 0);
            if (!yamahaMfi4) machine(0, 0, 0x11, 1, 0xF3, 4, 0);
            machine(0, 0, 0x11, target == MelodyMldTarget.N902 ? 2 : 1, 0xF3, 0x0A, 1);
        } else if (target == MelodyMldTarget.SO504 || target == MelodyMldTarget.SO505) {
            machine(0, 0, 0x31, 0x10, 1, 0);
            machine(0, 0, 0x31, 0x10, 0x11, 0);
            machine(0, 0, 0x31, 0x10, 2, 0);
            machine(0, 0, 0x11, 1, 0xF3, 0x0A, 1);
        }
    }

    private List<Event> arrangeLegacy() {
        boolean fm = target.sound == MelodyMldTarget.Sound.MA1;
        List<List<Note>> parts = new ArrayList<List<Note>>();
        for (int lane = 0; lane < channels.length; lane++) parts.add(new ArrayList<Note>());
        boolean hiHat = false;
        for (Note note : notes) {
            if (note.channel.drums) {
                hiHat |= note.key == 42;
            } else {
                parts.get(note.channel.lane).add(note);
            }
        }
        LegacyLane[] sourceLanes = new LegacyLane[channels.length];
        for (List<Note> part : parts) {
            if (part.isEmpty()) continue;
            Note first = part.get(0);
            int register = fm ? bestRegister(part) : 0;
            sourceLanes[first.channel.lane] = new LegacyLane(first.channel, first.program, register);
            if (fm && part.removeIf(note -> !inLegacyRegister(note.key, register))) {
                warnings.add(OMITTED_PITCH);
            }
        }
        parts.removeIf(List::isEmpty);
        parts.sort(Comparator.comparingInt((List<Note> part) -> -part.size()));
        LegacyLane[] lanes = new LegacyLane[target.voices];
        int next = 0;
        for (List<Note> part : parts) {
            if (next == lanes.length) break;
            lanes[next++] = sourceLanes[part.get(0).channel.lane];
        }
        for (int index = 0; index < parts.size() && next < lanes.length; index++) {
            LegacyLane startingLane = lanes[index];
            int peak = peakVoices(parts.get(index), lanes.length);
            for (int count = 1; count < peak && next < lanes.length; count++) {
                lanes[next++] = new LegacyLane(startingLane.channel, startingLane.program, startingLane.register);
            }
        }
        boolean noiseLane = fm && hiHat && next < lanes.length;
        if (noiseLane) lanes[3] = new LegacyLane(channels[DRUM_CHANNEL], 0, 0);
        initializeLegacy(lanes, fm);
        List<Event> arranged = new ArrayList<Event>();
        for (Note note : notes) {
            if (note.channel.drums && (!noiseLane || note.key != 42)) {
                warnings.add("Some percussion keys were omitted.");
                continue;
            }
            if (fm && !note.channel.drums && !inLegacyRegister(note.key, sourceLanes[note.channel.lane].register)) {
                continue;
            }
            int laneIndex = -1;
            for (int index = 0; index < lanes.length; index++) {
                LegacyLane lane = lanes[index];
                if (lane != null && lane.channel == note.channel && lane.end <= note.tick) {
                    laneIndex = index;
                    break;
                }
            }
            if (laneIndex < 0) {
                warnings.add("Some notes were omitted to fit the handset's available voices.");
                continue;
            }
            LegacyLane lane = lanes[laneIndex];
            if (!note.channel.drums && note.program != lane.program) {
                warnings.add("The handset uses one instrument per voice for the whole score.");
            }
            int key = note.key;
            if (note.channel.drums) {
                key = 60;
            } else if (fm) {
                key += 12 - 12 * lane.register;
            }
            if (note.velocity < 126) warnings.add("The handset uses fixed note velocity.");
            lane.end = note.end;
            arranged.add(emitNote(note, laneIndex, key));
        }
        return arranged;
    }

    private void initializeLegacy(LegacyLane[] lanes, boolean fm) {
        byte[] tones = new byte[41];
        tones[0] = 1;
        order = 0;
        for (int index = 0; index < lanes.length; index++) {
            LegacyLane lane = lanes[index];
            int program = lane == null ? 0 : lane.program;
            boolean noise = lane != null && lane.channel.drums;
            if (fm) {
                system(0, 0, 0xE1, (index << 6) | (noise ? 3 : 2 + (program >> 6)));
                system(0, 0, 0xE0, (index << 6) | (program & 63));
                byte[] voice = noise ? new byte[] {0x20, (byte) 0xFB, (byte) 0x84, 0x47, 0x32, 0x3B,
                        (byte) 0x84, 0, 1} : LegacyFmTones.voice(program,
                        lane == null ? LegacyFmTones.defaultRegister(program) : lane.register);
                tones[1 + index * 10] = (byte) ((index << 5) | 1);
                System.arraycopy(voice, 0, tones, 2 + index * 10, voice.length);
            } else if (lane != null) {
                system(0, 0, 0xE0, (index << 6) | legacyPreset(program));
            }
            if (lane != null) {
                writeControls(lane.channel, index);
                order = 0;
            }
        }
        if (fm) machine(0, 0, 0xF0, tones);
    }

    private static int peakVoices(List<Note> part, int limit) {
        int[] ends = new int[limit];
        int peak = 0;
        for (Note note : part) {
            int lane = 0;
            while (lane < limit && ends[lane] > note.tick) lane++;
            if (lane == limit) return limit;
            ends[lane] = note.end;
            peak = Math.max(peak, lane + 1);
        }
        return peak;
    }

    private static int bestRegister(List<Note> part) {
        int program = part.get(0).program;
        int best = LegacyFmTones.defaultRegister(program);
        int bestCount = -1;
        for (int register : LegacyFmTones.availableRegisters(program)) {
            int count = 0;
            for (Note note : part) {
                if (inLegacyRegister(note.key, register)) count++;
            }
            if (count > bestCount) {
                best = register;
                bestCount = count;
            }
        }
        return best;
    }

    private static boolean inLegacyRegister(int key, int register) {
        return key >= 37 + 12 * register && key <= 72 + 12 * register;
    }

    private List<Event> arrangeModern() {
        List<Event> arranged = new ArrayList<Event>();
        List<Note> accepted = new ArrayList<Note>();
        List<Note> active = new ArrayList<Note>();
        int[] peaks = new int[channels.length];
        int reservedVoices = 0;
        Set<Integer> drumKeys = new LinkedHashSet<Integer>();
        Set<Integer> patches = new HashSet<Integer>();
        boolean fixedAllocation = target.sound == MelodyMldTarget.Sound.MA2;
        for (Note note : notes) {
            boolean pcm = isPcmDrum(note);
            Note retrigger = null;
            int voices = 1;
            int partVoices = 1;
            active.removeIf(sounding -> sounding.end <= note.tick);
            for (Note sounding : active) {
                if (sounding.channel == note.channel) {
                    if (sounding.key == note.key) {
                        retrigger = sounding;
                        continue;
                    }
                    partVoices++;
                }
                if (pcm == isPcmDrum(sounding)) voices++;
            }
            if (retrigger != null && retrigger.tick == note.tick) continue;
            int lane = note.channel.lane;
            int extra = note.channel.drums ? (drumKeys.contains(note.key) ? 0 : 1)
                    : Math.max(0, partVoices - peaks[lane]);
            if (voices > (pcm ? target.pcmVoices() : target.voices)
                    || (fixedAllocation && reservedVoices + extra > target.voices)) {
                warnings.add("Some notes were omitted to fit the handset's available voices.");
                continue;
            }
            int patch = note.channel.drums ? note.key + 128 : note.program;
            if (fixedAllocation && patches.size() == 16 && !patches.contains(patch)) {
                warnings.add("Some notes were omitted to fit the handset's 16 instruments and drum sounds.");
                continue;
            }
            if (fixedAllocation) {
                patches.add(patch);
                reservedVoices += extra;
                if (note.channel.drums) drumKeys.add(note.key);
                else peaks[lane] = Math.max(peaks[lane], partVoices);
            }
            if (retrigger != null) {
                retrigger.end = note.tick;
                active.remove(retrigger);
            }
            active.add(note);
            accepted.add(note);
        }

        int[] drumLanes = new int[128];
        if (fixedAllocation) {
            Arrays.fill(drumLanes, -1);
            initializeMa2(drumKeys, drumLanes, peaks);
        } else {
            Arrays.fill(drumLanes, DRUM_CHANNEL);
            for (Channel channel : channels) {
                if (channel != null) writeControls(channel, channel.lane);
            }
        }

        // Allocate by importance, then restore the MIDI event order for patch changes.
        accepted.sort(Comparator.comparingInt((Note note) -> note.tick).thenComparingInt(note -> note.order));
        for (Note note : accepted) {
            Channel channel = note.channel;
            int lane = channel.drums ? drumLanes[note.key] : channel.lane;
            if (!channel.drums && channel.writtenProgram != note.program) {
                order = note.order;
                control(lane, note.tick, 0xE1, 2 + (note.program >> 6));
                control(lane, note.tick, 0xE0, note.program & 63);
                channel.writtenProgram = note.program;
            }
            int writtenKey = note.key;
            if (fixedAllocation && channel.drums && writtenKey < 35) writtenKey += 35;
            arranged.add(emitNote(note, lane, writtenKey));
        }
        return arranged;
    }

    private void initializeMa2(Set<Integer> drumKeys, int[] drumLanes, int[] peaks) {
        // These handsets give each used drum sound its own lane at the start of the score.
        int lane = 0;
        for (int key : drumKeys) {
            order = 0;
            drumLanes[key] = lane;
            system(0, 0, 0xBA, (lane << 3) | 1);
            control(lane, 0, 0xE1, key < 35 ? 3 : 2);
            control(lane, 0, 0xE0, 0);
            writeControls(channels[DRUM_CHANNEL], lane++);
        }
        if (lane <= DRUM_CHANNEL) {
            order = 0;
            system(0, 0, 0xBA, DRUM_CHANNEL << 3);
        }
        for (Channel channel : channels) {
            if (channel != null && !channel.drums && peaks[channel.lane] != 0) {
                channel.lane = lane++;
                writeControls(channel, channel.lane);
            }
        }
    }

    private boolean isPcmDrum(Note note) {
        if (target.pcmVoices() == 0 || !note.channel.drums) return false;
        int key = note.key;
        return (key >= 40 && key <= 52) || key == 31 || key == 33 || key == 35 || key == 36
                || key == 38 || key == 55 || key == 57 || key == 59;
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

    private void exclusive(SysexMessage message, long tick) {
        byte[] data = message.getData();
        if (!target.legacy() && tick == 0 && data.length == 7 && data[0] == 0x7F
                && data[2] == 4 && data[3] == 1 && (data[6] & 255) == 0xF7) {
            system(0, 0, 0xB0, data[5] & 127);
        } else {
            warnings.add("Some system exclusive data was omitted.");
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
                    startNote(channel, tick, key, value);
                    break;
                }
                releaseKey(channel, tick, key);
                break;
            case ShortMessage.NOTE_OFF:
                releaseKey(channel, tick, key);
                break;
            case ShortMessage.PROGRAM_CHANGE:
                if (channel.drums && key != 0) warnings.add("Percussion uses the handset's standard kit.");
                else channel.program = key;
                break;
            case ShortMessage.CONTROL_CHANGE:
                controller(channel, tick, key, value);
                break;
            case ShortMessage.PITCH_BEND:
                pitchBend(channel, tick, key, value);
                break;
            case ShortMessage.CHANNEL_PRESSURE:
            case ShortMessage.POLY_PRESSURE:
                warnings.add("Aftertouch was omitted.");
                break;
            default:
                break;
        }
    }

    private void startNote(Channel channel, int tick, int key, int velocity) {
        if (outsideHandsetRange(key, channel.drums)) return;
        Note previous = channel.notes[key];
        int pendingReleases = 1;
        if (previous != null) {
            // Keep matching the releases for earlier MIDI attacks after the MFi note retriggers.
            pendingReleases += previous.pendingReleases;
            if (previous.tick == tick) {
                previous.pendingReleases = pendingReleases;
                return;
            }
            finishNote(channel, key, tick);
        }
        channel.notes[key] = new Note(channel, tick, order, key, velocity, pendingReleases);
    }

    private boolean outsideHandsetRange(int key, boolean drums) {
        return (!target.legacy() || !drums) && (key < target.lowestKey(drums) || key > target.highestKey(drums));
    }

    private void releaseKey(Channel channel, int tick, int key) {
        Note note = channel.notes[key];
        if (note == null || note.pendingReleases == 0) {
            return;
        }
        note.pendingReleases--;
        if (note.pendingReleases == 0 && !channel.sustain) {
            finishNote(channel, key, tick);
        }
    }

    private boolean releaseAll(Channel channel, int tick, boolean releasedOnly) {
        boolean unfinished = false;
        for (int key = 0; key < channel.notes.length; key++) {
            Note note = channel.notes[key];
            if (note != null && (!releasedOnly || note.pendingReleases == 0)) {
                unfinished |= note.pendingReleases != 0;
                finishNote(channel, key, tick);
            }
        }
        return unfinished;
    }

    private void finishNote(Channel channel, int key, int end) {
        Note note = channel.notes[key];
        channel.notes[key] = null;
        note.end = Math.max(note.tick + 1, end);
        notes.add(note);
    }

    private Event emitNote(Note note, int lane, int key) {
        int pitch = key - (note.channel.drums && !target.legacy() ? 35 : 45);
        int octave = 0;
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
        int status = ((lane & 3) << 6) | pitch;
        int attribute = (Math.max(1, note.velocity / 2) << 2) | octave;
        byte[] data = target.legacy() ? new byte[] {(byte) status, 0}
                : new byte[] {(byte) status, 0, (byte) attribute};
        Event event = new Event(note.tick, note.order, data, note.end);
        tracks.get(lane / 4).add(event);
        return event;
    }

    private int legacyPreset(int program) {
        for (int preset = 0; preset < MFI1_PROGRAMS.length; preset++) {
            if (MFI1_PROGRAMS[preset] == program) return preset;
        }
        warnings.add("Some GM instruments were matched to the handset's presets.");
        return MFI1_PATCH_BY_GM_FAMILY[program / 8];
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
                if (target.bend == MelodyMldTarget.Bend.STANDARD || target.sound == MelodyMldTarget.Sound.MA2) {
                    channel.controls.add(new Control(tick, order, MODULATION, value));
                } else {
                    warnings.add("The handset's profile omits modulation.");
                }
                break;
            case 10:
                if (!target.legacy()) {
                    channel.controls.add(new Control(tick, order, 0xE3, value >> 1));
                } else {
                    warnings.add("The handset's profile omits pan.");
                }
                break;
            case 7:
            case 11:
                if (controller == 7) {
                    channel.volume = value;
                } else {
                    channel.expression = value;
                }
                int level = (63 * channel.volume * channel.expression + 8064) / 16129;
                channel.controls.add(new Control(tick, order, 0xE2, level));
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
                if (channel.sustain) {
                    for (Note note : channel.notes) {
                        if (note != null) {
                            note.pendingReleases = 0;
                        }
                    }
                } else {
                    releaseAll(channel, tick, false);
                }
                break;
            case 100:
                channel.rpnLsb = value;
                break;
            case 101:
                channel.rpnMsb = value;
                break;
            case 6:
                if (target.bend == MelodyMldTarget.Bend.STANDARD && channel.rpnMsb == 0 && channel.rpnLsb == 0) {
                    channel.controls.add(new Control(tick, order, 0xE7, Math.min(24, value)));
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

    private void pitchBend(Channel channel, int tick, int low, int high) {
        if (target.bend == MelodyMldTarget.Bend.NONE) {
            warnings.add("The handset's profile omits pitch bend.");
        } else {
            channel.controls.add(new Control(tick, order, PITCH_BEND, (high << 7) | low));
        }
    }

    private void writeControls(Channel channel, int lane) {
        for (Control control : channel.controls) {
            order = control.order;
            if (control.command == PITCH_BEND) {
                writePitchBend(lane, control.tick, control.value);
            } else if (control.command == MODULATION) {
                writeModulation(lane, control.tick, control.value);
            } else {
                control(lane, control.tick, control.command, control.value);
            }
        }
    }

    private void writeModulation(int lane, int tick, int value) {
        int track = lane / 4;
        int voice = lane & 3;
        switch (target.bend) {
            case NEC:
                machine(track, tick, 0x11, 0xF1, (voice << 6) | 1, value);
                break;
            case FUJITSU:
                machine(track, tick, 0x21, 2, (voice << 5) | 2, value);
                break;
            case R692:
                machine(track, tick, 0x51, 2, voice, value);
                break;
            default:
                control(lane, tick, 0xEA, value >> 1);
                break;
        }
    }

    private void writePitchBend(int lane, int tick, int bend) {
        int voice = lane & 3;
        int track = lane / 4;
        int low = bend & 127;
        int high = bend >> 7;
        switch (target.bend) {
            case NEC:
                machine(track, tick, 0x11, 0xF1, (voice << 6) | 2, low, high);
                break;
            case FUJITSU:
                machine(track, tick, 0x21, 2, (voice << 5) | 3, high);
                machine(track, tick, 0x21, 2, (voice << 5) | 4, low);
                break;
            case R692:
                machine(track, tick, 0x51, 3, voice, high);
                machine(track, tick, 0x51, 4, voice, low);
                break;
            case SONY:
                machine(track, tick, 0x31, 0xE0 + voice, low);
                machine(track, tick, 0x31, 0xE8 + voice, high);
                break;
            default:
                int packed = Math.min(2079, (bend + 260) / 8);
                int coarse = Math.min(63, packed / 32);
                control(lane, tick, 0xE9, packed - coarse * 32);
                control(lane, tick, 0xE4, coarse);
                break;
        }
    }

    private void control(int lane, int tick, int command, int value) {
        system(lane / 4, tick, command, ((lane & 3) << 6) | value);
    }

    private void system(int track, int tick, int command, int value) {
        tracks.get(track).add(new Event(tick, order, new byte[] {(byte) 0xFF, (byte) command, (byte) value}));
    }

    private void machine(int track, int tick, int... payload) {
        byte[] bytes = new byte[payload.length];
        for (int index = 0; index < bytes.length; index++) bytes[index] = (byte) payload[index];
        machine(track, tick, 0xFF, bytes);
    }

    private void machine(int track, int tick, int command, byte[] payload) {
        byte[] data = new byte[4 + payload.length];
        data[0] = (byte) 0xFF;
        data[1] = (byte) command;
        data[2] = (byte) (payload.length >> 8);
        data[3] = (byte) payload.length;
        System.arraycopy(payload, 0, data, 4, payload.length);
        tracks.get(track).add(new Event(tick, order, data));
    }

    private byte[] encodeWithinLimit(String title, int end, int firstNote) throws IOException {
        byte[] result = encodeContainer(title, end);
        if (result != null) return result;

        warnings.add("The score was shortened to fit the handset's file size.");
        int low = firstNote + 1;
        int high = end - 1;
        while (low <= high) {
            int cutoff = low + (high - low) / 2;
            byte[] candidate = encodeContainer(title, cutoff);
            if (candidate == null) {
                high = cutoff - 1;
            } else {
                result = candidate;
                low = cutoff + 1;
            }
        }
        if (result == null) throw new IOException("The first note falls beyond the handset's file limit.");
        return result;
    }

    private byte[] encodeContainer(String title, int end) throws IOException {
        List<byte[]> encodedTracks = new ArrayList<byte[]>(tracks.size());
        int remaining = target.maxBytes;
        for (int index = 0; index < tracks.size(); index++) {
            byte[] encoded = encodeTrack(tracks.get(index), end, remaining, index == 0);
            if (encoded == null) return null;
            remaining -= encoded.length;
            encodedTracks.add(encoded);
        }
        byte[] result = new MldWriter().writeMelody(target.version.version, title, !target.legacy(),
                target.extendedStatus(), encodedTracks);
        return result.length <= target.maxBytes ? result : null;
    }

    private static byte[] encodeTrack(List<Event> events, int end, int limit, boolean timingTrack) {
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PriorityQueue<Event> continuations = new PriorityQueue<Event>(EVENT_ORDER);
        int index = 0;
        int tick = 0;
        int lastRelease = 0;
        while (index < events.size() || !continuations.isEmpty()) {
            Event next = index < events.size() ? events.get(index) : null;
            Event event;
            if (!continuations.isEmpty() && (next == null || EVENT_ORDER.compare(continuations.peek(), next) < 0)) {
                event = continuations.remove();
            } else {
                event = next;
                index++;
            }
            if (event.tick >= end) break;
            if (output.size() + deltaBytes(event.tick - tick) + event.data.length + 4 > limit) return null;
            writeDelta(output, event.tick - tick);
            if (event.end < 0) {
                output.write(event.data, 0, event.data.length);
            } else {
                int release = Math.min(event.end, end);
                lastRelease = Math.max(lastRelease, release);
                int length = release - event.tick;
                output.write(event.data[0]);
                output.write(Math.min(length, MAX_GATE));
                if (event.data.length == 3) output.write(event.data[2]);
                if (length > MAX_GATE) {
                    // Refresh the gate one tick before it expires.
                    continuations.add(new Event(event.tick + MAX_GATE - 1, event.order, event.data, event.end));
                }
            }
            tick = event.tick;
        }
        // Track zero carries the score's duration. Other tracks can end after their own notes and controls.
        int remaining = (timingTrack ? end : Math.max(tick, lastRelease)) - tick;
        if (output.size() + deltaBytes(remaining) + 3 > limit) return null;
        writeDelta(output, remaining);
        output.write(0xFF);
        output.write(0xDF);
        output.write(0);
        return output.toByteArray();
    }

    private static int deltaBytes(int delta) {
        return 1 + 4 * (Math.max(0, delta - 1) / 255);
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
        final int end;

        Event(int tick, int order, byte[] data) {
            this(tick, order, data, -1);
        }

        Event(int tick, int order, byte[] data, int end) {
            this.tick = tick;
            this.order = order;
            this.data = data;
            this.end = end;
        }
    }

    private static final class Channel {
        int lane;
        final boolean drums;
        final Note[] notes = new Note[128];
        final List<Control> controls = new ArrayList<Control>();
        int program;
        int writtenProgram = -1;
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

    private static final class Control {
        final int tick;
        final int order;
        final int command;
        final int value;

        Control(int tick, int order, int command, int value) {
            this.tick = tick;
            this.order = order;
            this.command = command;
            this.value = value;
        }
    }

    private static final class Note {
        final Channel channel;
        final int tick;
        final int order;
        final int key;
        final int velocity;
        final int program;
        int end;
        int pendingReleases;

        Note(Channel channel, int tick, int order, int key, int velocity, int pendingReleases) {
            this.channel = channel;
            this.tick = tick;
            this.order = order;
            this.key = key;
            this.velocity = velocity;
            this.program = channel.program;
            this.pendingReleases = pendingReleases;
        }
    }

    private static final class LegacyLane {
        final Channel channel;
        final int program;
        final int register;
        int end;

        LegacyLane(Channel channel, int program, int register) {
            this.channel = channel;
            this.program = program;
            this.register = register;
        }
    }
}
