package mld.api;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

import javax.sound.midi.MidiEvent;
import javax.sound.midi.MidiSystem;
import javax.sound.midi.Sequence;
import javax.sound.midi.ShortMessage;
import javax.sound.midi.Track;

import mld.format.MldWriter;

/** Verifies instrument mapping through the public API and serialized MIDI output. */
public final class InstrumentMappingAudit {
    public static void main(String[] args) throws Exception {
        verifyPatchEvents();
        verifyMelodicBanks();
        verifyTransitions();
        verifyPercussion();
        System.out.println("InstrumentMappingAudit: PASS");
    }

    private static void verifyMelodicBanks() throws Exception {
        // Both low banks have six presets. Higher banks select one of two GM pages.
        int[] presets = {0, 9, 16, 24, 13, 74};
        for (int bank : new int[] {0, 1, 2, 3, 62, 63}) {
            ByteArrayOutputStream events = new ByteArrayOutputStream();
            List<String> expected = new ArrayList<>();
            for (int program = 0; program < 64; program++) {
                int patch;
                if (bank < 2) {
                    patch = program < presets.length ? presets[program] : 0;
                } else {
                    patch = (bank % 2 == 0) ? program : program + 64;
                }

                // Selecting the bank before or after the instrument must sound the same.
                command(events, 2, 0xE1, 0);
                command(events, 0, 0xE0, 0);
                command(events, 0, 0xE1, bank);
                command(events, 0, 0xE0, program);
                note(events);
                expected.add("0:45:" + patch);

                command(events, 2, 0xE1, 0);
                command(events, 0, 0xE0, 0);
                command(events, 0, 0xE0, program);
                command(events, 0, 0xE1, bank);
                note(events);
                expected.add("0:45:" + patch);
            }
            verifyNotes("bank " + bank, events, expected);
        }
    }

    private static void verifyTransitions() throws Exception {
        ByteArrayOutputStream events = new ByteArrayOutputStream();
        note(events); // No patch commands.
        command(events, 2, 0xE1, 3);
        note(events); // Bank alone must update the initial program.
        command(events, 2, 0xE0, 5);
        note(events);
        command(events, 2, 0xE1, 0);
        note(events); // E1 alone leaves the odd-bank page.
        command(events, 2, 0xE0, 6);
        note(events); // Low-bank out-of-table value.
        command(events, 2, 0xE0, 1);
        command(events, 0, 0xE0, 1);
        note(events);
        command(events, 2, 0xBF, 0);
        note(events);
        verifyNotes("transitions", events, Arrays.asList(
                "0:45:0", "0:45:64", "0:45:69", "0:45:74", "0:45:0", "0:45:9", "0:45:0"));

        events = new ByteArrayOutputStream();
        command(events, 0, 0xE1, 3);
        note(events);
        command(events, 2, 0xE1, 0);
        note(events);
        verifyNotes("bank-only", events, Arrays.asList("0:45:64", "0:45:0"));
    }

    private static void verifyPercussion() throws Exception {
        ByteArrayOutputStream events = new ByteArrayOutputStream();
        command(events, 0, 0xBA, 1);
        command(events, 0, 0xE1, 3);
        command(events, 0, 0xE0, 5);
        note(events);
        command(events, 2, 0xE1, 0);
        command(events, 0, 0xE0, 2);
        note(events);
        verifyNotes("drum", events, Arrays.asList("9:35:0", "9:35:0"));

        events = new ByteArrayOutputStream();
        command(events, 0, 0xE0, 5);
        note(events);
        command(events, 2, 0xBA, 1);
        note(events);
        command(events, 2, 0xBA, 0);
        note(events);
        verifyNotes("mode-roundtrip", events,
                Arrays.asList("9:45:0", "9:35:0", "9:45:0"));

        events = new ByteArrayOutputStream();
        command(events, 0, 0xBA, 1);
        command(events, 0, 0xE0, 5);
        command(events, 0, 0xBA, 0);
        note(events);
        verifyNotes("mode-without-drum-note", events, Arrays.asList("0:45:74"));

        events = new ByteArrayOutputStream();
        command(events, 0, 0xE5, 9);
        note(events);
        verifyNotes("default-channel9", events, Arrays.asList("9:35:0"));

        events = new ByteArrayOutputStream();
        command(events, 0, 0xBA, 1);
        note(events);
        command(events, 2, 0xE5, 1);
        command(events, 0, 0xBA, 9);
        command(events, 0, 0xE0, 5);
        note(events);
        verifyNotes("two-drums", events, Arrays.asList("9:35:0", "9:35:0"));
    }

    private static void verifyPatchEvents() throws Exception {
        ByteArrayOutputStream events = new ByteArrayOutputStream();
        command(events, 0, 0xE1, 3); // E1 before E0 immediately selects program 64.
        command(events, 1, 0xE0, 5); // Program 69.
        command(events, 1, 0xE1, 5); // Different native bank, same final program.
        command(events, 0, 0xE0, 5); // Repeated program.
        command(events, 1, 0xE1, 0); // Program 74.
        command(events, 1, 0xBA, 2);
        command(events, 1, 0xE0, 1); // Unsupported mode suppresses MIDI patch output.
        command(events, 1, 0xE1, 3);
        command(events, 1, 0xBA, 0);
        command(events, 1, 0xE0, 1); // Returning to mode 0 selects program 65.
        command(events, 1, 0xBF, 0);
        command(events, 1, 0xE0, 1); // Reset bank 0 selects program 9.
        command(events, 0, 0xE0, 0x41); // Same program on another logical channel.
        command(events, 1, 0xE0, 1);
        command(events, 1, 0xBF, 0);
        command(events, 1, 0xE0, 1); // Reset followed by the same program.
        note(events);
        command(events, 1, 0xDF, 0);
        verifyPatchEvents(events, Arrays.asList("0:0:64", "0:40:69", "0:80:69", "0:80:69",
                "0:120:74", "0:320:65", "0:400:9", "0:440:9", "0:520:9", "0:520:9", "1:400:9"));

        events = new ByteArrayOutputStream();
        for (int i = 0; i < 3; i++) {
            note(events);
            command(events, 2, 0xDE, 0);
        }
        verifyPatchEvents(events, Arrays.asList("0:0:0", "0:80:0", "0:160:0"));

        events = new ByteArrayOutputStream();
        command(events, 0, 0xBA, 1);
        command(events, 0, 0xE0, 5);
        command(events, 0, 0xE1, 2);
        note(events);
        command(events, 2, 0xE1, 4);
        note(events);
        command(events, 2, 0xDF, 0);
        verifyPatchEvents(events, Arrays.asList("9:0:0", "9:0:0", "9:0:0", "9:0:0", "9:80:0", "9:80:0"));
    }

    private static Sequence roundTrip(ByteArrayOutputStream events) throws Exception {
        byte[] mld = new MldWriter().writeMelody("0301", null, false, -1,
                Collections.singletonList(events.toByteArray()));
        Sequence projected = MldConverter.convert(mld).createMidiSequence();
        ByteArrayOutputStream midi = new ByteArrayOutputStream();
        MidiSystem.write(projected, 1, midi);
        return MidiSystem.getSequence(new ByteArrayInputStream(midi.toByteArray()));
    }

    private static void verifyPatchEvents(ByteArrayOutputStream events, List<String> expected) throws Exception {
        Sequence sequence = roundTrip(events);
        List<String> actual = new ArrayList<String>();
        for (Track track : sequence.getTracks()) {
            for (int i = 0; i < track.size(); i++) {
                MidiEvent event = track.get(i);
                if (!(event.getMessage() instanceof ShortMessage)) continue;
                ShortMessage message = (ShortMessage) event.getMessage();
                rejectBankSelect(message);
                if (message.getCommand() == ShortMessage.PROGRAM_CHANGE) {
                    actual.add(message.getChannel() + ":" + event.getTick() + ":" + message.getData1());
                }
            }
        }
        if (!expected.equals(actual)) {
            throw new AssertionError("Projected Program Change events: expected " + expected + ", got " + actual);
        }
    }

    private static void verifyNotes(String name, ByteArrayOutputStream trackData, List<String> expected)
            throws Exception {
        command(trackData, 2, 0xDF, 0);
        Sequence sequence = roundTrip(trackData);
        List<MidiEvent> events = new ArrayList<MidiEvent>();
        for (Track track : sequence.getTracks()) {
            for (int i = 0; i < track.size(); i++) events.add(track.get(i));
        }
        events.sort(Comparator.comparingLong(MidiEvent::getTick));
        int[] programs = new int[16];
        int index = 0;
        for (MidiEvent event : events) {
            if (!(event.getMessage() instanceof ShortMessage)) continue;
            ShortMessage message = (ShortMessage) event.getMessage();
            int ch = message.getChannel();
            if (message.getCommand() == ShortMessage.PROGRAM_CHANGE) programs[ch] = message.getData1();
            rejectBankSelect(message);
            if (message.getCommand() == ShortMessage.NOTE_ON && message.getData2() > 0) {
                String actual = ch + ":" + message.getData1() + ":" + programs[ch];
                if (index >= expected.size() || !expected.get(index).equals(actual)) {
                    throw new AssertionError(name + " unexpected note " + index + " = " + actual);
                }
                index++;
            }
        }
        if (index != expected.size()) {
            throw new AssertionError(name + " expected " + expected.size() + " notes, got " + index);
        }
    }

    private static void rejectBankSelect(ShortMessage message) {
        if (message.getCommand() == ShortMessage.CONTROL_CHANGE
                && (message.getData1() == 0 || message.getData1() == 32)) {
            throw new AssertionError("Unexpected MIDI bank select");
        }
    }

    private static void command(ByteArrayOutputStream out, int delta, int command, int value) {
        out.write(delta);
        out.write(0xFF);
        out.write(command);
        out.write(value);
    }

    private static void note(ByteArrayOutputStream out) {
        out.write(0);
        out.write(0);
        out.write(1);
    }
}
