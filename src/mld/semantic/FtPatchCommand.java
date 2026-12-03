package mld.semantic;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Validated FT tone edits. A bulk edit is applied only when all its operands are valid. */
public final class FtPatchCommand {
    public enum Operation {
        RESET(0, 0), RESTORE_PRESET(1, 0), SELECT_SOURCE(0x10, 6), TUNE(0x11, 2),
        SELECT_SECOND(0x20, 1), OSCILLATOR_MIX(0x21, 1), LEVEL(0x30, 2),
        AMPLITUDE_ENVELOPE(0x40, 7), FILTER_ENVELOPE(0x50, 7), FILTER_MODE(0x51, 1),
        CUTOFF(0x52, 2), RESONANCE(0x53, 2), FILTER_DEPTH(0x54, 2), KEY_TRACK(0x55, 3),
        LFO_SHAPE(0x60, 1), LFO_RATE(0x61, 2), LFO_PITCH(0x62, 2),
        LFO_AMPLITUDE(0x63, 2), LFO_DELAY(0x64, 1);

        final int code;
        final int size;

        Operation(int code, int size) {
            this.code = code;
            this.size = size;
        }
    }

    public final int slot;
    public final List<Edit> edits;

    private FtPatchCommand(int slot, List<Edit> edits) {
        this.slot = slot;
        this.edits = Collections.unmodifiableList(edits);
    }

    public static final class Edit {
        public final Operation operation;
        private final int[] values;

        private Edit(Operation operation, int... values) {
            this.operation = operation;
            this.values = values;
        }

        public int value(int index) {
            return values[index];
        }
    }

    static FtPatchCommand decode(byte[] payload) {
        if (payload.length < 4 || payload[0] != 0x11 || (payload[1] & 255) >= 16) return null;
        int slot = payload[1] & 255;
        int opcode = payload[2] & 255;
        List<Edit> edits = new ArrayList<Edit>();
        if (opcode == 2) {
            int offset = 4;
            for (Operation operation : Operation.values()) {
                if (operation == Operation.RESET || operation == Operation.RESTORE_PRESET) continue;
                Edit edit = decode(operation, payload, offset);
                if (edit == null) return null;
                edits.add(edit);
                offset += operation.size;
            }
        } else {
            for (Operation operation : Operation.values()) {
                if (operation.code != opcode) continue;
                Edit edit = decode(operation, payload, 4);
                if (edit == null) return null;
                edits.add(edit);
                break;
            }
        }
        return edits.isEmpty() ? null : new FtPatchCommand(slot, edits);
    }

    private static Edit decode(Operation operation, byte[] payload, int offset) {
        if (payload.length - offset < operation.size) return null;
        int first = operation.size == 0 ? 0 : payload[offset] & 255;
        switch (operation) {
            case RESET:
            case RESTORE_PRESET:
                return new Edit(operation);
            case SELECT_SOURCE: {
                int id = payload[offset + 1];
                int mode = payload[offset + 2] & 255;
                int bank = payload[offset + 3] & 255;
                int program = payload[offset + 4] & 255;
                int key = payload[offset + 5];
                if (first > 3 || id < 0 || mode > 7 || bank > 63 || program > 63 || key < 0) return null;
                if ((first & 1) != 0) return new Edit(operation, 1, id);
                if (mode == 0 && key >= 21 && key <= 120) {
                    if (bank == 0 && program <= 5) return new Edit(operation, 0, 125, program, key, first >> 1);
                    if (bank == 2 || bank == 3) {
                        return new Edit(operation, 0, 121, program + ((bank & 1) << 6), key, first >> 1);
                    }
                }
                if (mode == 1 && key >= 35 && ((bank == 2 && key <= 81) || (bank == 52 && key <= 66))) {
                    return new Edit(operation, 0, bank == 2 ? 120 : 20, 0, key, first >> 1);
                }
                return null;
            }
            case TUNE: {
                int code = payload[offset + 1] & 255;
                return first >= 21 && first <= 120 && code >= 29 && code <= 128
                        ? new Edit(operation, first, code) : null;
            }
            case SELECT_SECOND:
                return first < 16 ? new Edit(operation, first) : null;
            case OSCILLATOR_MIX:
                return new Edit(operation, first);
            case FILTER_MODE:
                return first <= 2 ? new Edit(operation, first) : null;
            case LFO_SHAPE:
                return first <= 3 ? new Edit(operation, first) : null;
            case LFO_DELAY:
                return first <= 19 ? new Edit(operation, first) : null;
            case AMPLITUDE_ENVELOPE:
            case FILTER_ENVELOPE:
                if (first >= 64 || (payload[offset + 2] & 192) != 0 || (payload[offset + 4] & 192) != 0
                        || payload[offset + 6] < 0) return null;
                return new Edit(operation, parameter(payload, offset) >> 2, parameter(payload, offset + 2) >> 2,
                        parameter(payload, offset + 4) >> 2, Math.max(0, (payload[offset + 6] - 64) >> 1));
            case KEY_TRACK:
                return first >= 21 && first <= 120 && (payload[offset + 1] & 192) == 0
                        ? new Edit(operation, first, parameter(payload, offset + 1) >> 7) : null;
            case LEVEL:
                return first < 64 ? new Edit(operation, 2 * Math.max(0, parameter(payload, offset) >> 8)) : null;
            case LFO_RATE:
            case LFO_PITCH:
            case LFO_AMPLITUDE:
                return first < 64 ? new Edit(operation, parameter(payload, offset) >> 4) : null;
            default:
                return first < 64 ? new Edit(operation, parameter(payload, offset) >> 2) : null;
        }
    }

    private static int parameter(byte[] payload, int offset) {
        return ((payload[offset] << 8) | (payload[offset + 1] & 255)) - 0x2000;
    }
}
