package mld.semantic;

import java.util.Arrays;

import mld.decode.MachineDescriptorMatcher;

/** ROHM records as written by SSW. Only 91 and 92 use group-relative offsets. */
public final class RohmCommand {
    public enum Type { WAVE, DESCRIPTOR, TONE, BIND, GROUP, UNVERIFIED }

    public final Type type;
    public final int vendor;
    public final int opcode;
    /** Byte offset for WAVE, group-relative index for DESCRIPTOR/TONE, absolute slot for BIND. */
    public final int index;
    public final MachineSynthCommand.PatchRegistration target;
    private final byte[] data;

    private RohmCommand(Type type, byte[] payload, int index, int start,
            MachineSynthCommand.PatchRegistration target) {
        this.type = type;
        vendor = payload[0] & 255;
        opcode = payload[1] & 255;
        this.index = index;
        this.target = target;
        data = Arrays.copyOfRange(payload, start, payload.length);
    }

    public int dataLength() {
        return data.length;
    }

    public void copyDataTo(byte[] destination, int offset) {
        System.arraycopy(data, 0, destination, offset, data.length);
    }

    static RohmCommand decode(byte[] p) {
        if (p.length < 2) return null;
        int opcode = p[1] & 255;
        if (!MachineDescriptorMatcher.isRohmRecord(p[0] & 255, opcode)) return null;
        if (opcode <= 0x94 && p.length >= 3) {
            RohmCommand command = decodeTone(p);
            if (command != null) return command;
        }
        return new RohmCommand(Type.UNVERIFIED, p, -1, 2, null);
    }

    private static RohmCommand decodeTone(byte[] p) {
        int index = p[2] & 255;
        switch (p[1] & 255) {
            case 0x90:
                if (p.length <= 6 || p.length - 6 != be16(p, 4)) return null;
                int offset = be16(p, 2);
                if ((offset & 3) != 0 || offset + p.length - 6 > 8192) return null;
                return new RohmCommand(Type.WAVE, p, offset, 6, null);
            case 0x91:
                if (p.length != 14 || p[3] != 10 || index % 10 != 0 || index >= 80) return null;
                return new RohmCommand(Type.DESCRIPTOR, p, index / 10, 4, null);
            case 0x92:
                if (p.length != 36 || p[3] != 32 || p[4] != -1 || index % 32 != 0) return null;
                return new RohmCommand(Type.TONE, p, index / 32, 4, null);
            case 0x93:
                if (p.length != 7 || index >= 16 || (p[3] & 255) > 1
                        || ((p[4] | p[5] | p[6]) & 0xC0) != 0) return null;
                MachineSynthCommand.PatchRegistration target = MachineSynthCommand.patch93(p, 3);
                return target == null ? null : new RohmCommand(Type.BIND, p, index, 7, target);
            case 0x94:
                if (p.length != 3 || index > 1) return null;
                return new RohmCommand(Type.GROUP, p, index, 3, null);
            default:
                return null;
        }
    }

    private static int be16(byte[] data, int offset) {
        return ((data[offset] & 255) << 8) | (data[offset + 1] & 255);
    }
}
