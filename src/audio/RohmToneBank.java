package audio;

import java.util.BitSet;
import java.util.HashMap;
import java.util.Map;

import mld.semantic.MachineSynthCommand.PatchRegistration;
import mld.semantic.MelodyProgram;
import mld.semantic.RohmCommand;

/** Custom waveforms and instrument assignments for one pass through the song. */
final class RohmToneBank {
    private final RohmPresetBank factory;
    private final Map<Integer, Memory> vendors = new HashMap<Integer, Memory>();
    private final Slot[] direct = new Slot[16];
    private final Slot[] bindings = new Slot[256];

    RohmToneBank(RohmPresetBank factory) {
        this.factory = factory;
    }

    void apply(RohmCommand command) {
        Memory memory = vendors.computeIfAbsent(command.vendor, vendor -> new Memory());
        int index = command.index;
        switch (command.type) {
            case GROUP:
                memory.base = index * 8;
                break;
            case WAVE:
                command.copyDataTo(memory.samples, index);
                memory.written.set(index, index + command.dataLength());
                for (Slot slot : memory.slots) slot.region = null;
                break;
            case DESCRIPTOR:
                int wave = memory.base + index;
                command.copyDataTo(memory.descriptors[wave], 0);
                for (Slot slot : memory.slots) {
                    if ((slot.row[1] & 255) == 0xC0 + wave) slot.region = null;
                }
                break;
            case TONE:
                Slot tone = memory.slots[memory.base + index];
                command.copyDataTo(tone.row, 0);
                tone.region = null;
                direct[tone.index] = tone;
                break;
            case BIND:
                PatchRegistration patch = command.target;
                int target = RohmPresetBank.toneIndex(patch.kind, patch.program, patch.note);
                if (target < 0) return;
                Slot slot = memory.slots[index];
                // Reassigning a slot releases its old target on the next lookup.
                slot.target = target;
                bindings[target] = slot;
                break;
        }
    }

    Tone select(MelodyProgram.NoteAction note) {
        if (note.logicalChannel < 0 || note.logicalChannel >= 16) return null;
        int kind = note.appliedPatch.kind;
        int program = note.appliedPatch.value;
        int key = note.nativeKey;
        int target = RohmPresetBank.toneIndex(kind, program, key);
        Slot slot = target < 0 ? null : bindings[target];
        boolean detached = slot != null && slot.target != target;
        if (detached) slot = null;
        // Bank 54 selects an uploaded tone directly, even without a 93 record.
        if (slot == null && kind == 17 && target >= 0) slot = direct[program];
        if (slot != null && slot.row[0] != 0) {
            if (slot.region == null) slot.region = slot.load(factory);
            return slot.region == null ? null : new Tone(key, kind == 120, slot.region, null);
        }
        // A lone 93 still uses the plugin's replacement. A detached slot restores the original tone.
        if (note.normalReplacementKey >= 0 && !detached) {
            kind = note.logicalChannel == 9 ? 120 : 121;
            program = 0;
            key = note.normalReplacementKey;
        } else if (kind == 16) {
            // Bank 54 in percussion mode keeps the program and uses the channel's default family.
            kind = note.logicalChannel == 9 ? 120 : 121;
        }
        NormalSynthVoice.Region first = factory.lookup(kind, program, key, 0);
        return first == null ? null : new Tone(key, kind == 120, first, factory.lookup(kind, program, key, 1));
    }

    static final class Tone {
        final int key;
        final boolean drum;
        final NormalSynthVoice.Region first;
        final NormalSynthVoice.Region second;

        Tone(int key, boolean drum, NormalSynthVoice.Region first, NormalSynthVoice.Region second) {
            this.key = key;
            this.drum = drum;
            this.first = first;
            this.second = second;
        }
    }

    private static final class Memory {
        final byte[] samples = new byte[8192];
        final BitSet written = new BitSet(samples.length);
        final byte[][] descriptors = new byte[16][10];
        final Slot[] slots = new Slot[16];
        int base;

        Memory() {
            for (int i = 0; i < slots.length; i++) slots[i] = new Slot(this, i);
        }
    }

    private static final class Slot {
        final Memory memory;
        final int index;
        final byte[] row = new byte[32];
        int target = -1;
        NormalSynthVoice.Region region;

        Slot(Memory memory, int index) {
            this.memory = memory;
            this.index = index;
        }

        NormalSynthVoice.Region load(RohmPresetBank factory) {
            // The LFO, envelope, delay and gain tables contain 128 entries each.
            if ((row[7] | row[8] | row[9] | row[10] | row[11] | row[12] | row[18] | row[19] | row[20]
                    | row[25] | row[26] | row[27] | row[29] | row[30]) < 0) return null;
            int wave = row[1] & 255;
            // Several tones can share one waveform.
            if (wave <= 0xA8) return factory.factoryWave(row);
            if (wave < 0xC0 || wave > 0xCF) return null;
            byte[] descriptor = memory.descriptors[wave - 0xC0];

            // Each word is big-endian, with the low pitch word first.
            int offset = (word(descriptor, 0) - 0x8000) * 4;
            int start = word(descriptor, 2);
            int end = word(descriptor, 4);
            int rate = word(descriptor, 6) | (word(descriptor, 8) << 16);
            if (offset < 0 || start > end || end == 0 || rate == 0
                    || offset + end >= memory.samples.length
                    || memory.written.nextClearBit(offset) <= offset + end) return null;
            if (end - start > 1 && end - start <= 6) {
                int i = start;
                while (i < end && memory.samples[offset + i] == 0) i++;
                if (i == end) end = start + 1;
            }
            return new NormalSynthVoice.Region(row, memory.samples, offset, start, end, rate);
        }

        private static int word(byte[] descriptor, int offset) {
            return ((descriptor[offset] & 255) << 8) | (descriptor[offset + 1] & 255);
        }
    }
}
