package mld.format;

import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.List;

/** Serializes an ordinary melody container from encoded track payloads. */
public final class MldWriter {
    public byte[] writeMelody(String version, boolean noteAttributes, List<byte[]> tracks) throws IOException {
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        DataOutputStream output = new DataOutputStream(bytes);

        ByteArrayOutputStream infoBytes = new ByteArrayOutputStream();
        DataOutputStream info = new DataOutputStream(infoBytes);
        writeInfo(info, "sorc", new byte[] {0});
        info.writeBytes("vers");
        info.writeShort(4);
        info.writeBytes(version);
        if (noteAttributes) {
            writeInfo(info, "note", new byte[] {0, 1});
            writeInfo(info, "exst", new byte[] {0, 0});
        }

        long size = 5L + infoBytes.size();
        for (byte[] track : tracks) {
            size += 8L + track.length;
        }
        if (size > Integer.MAX_VALUE - 8L) {
            throw new IOException("MLD is too large.");
        }
        output.writeBytes("melo");
        output.writeInt((int) size);
        output.writeShort(3 + infoBytes.size());
        output.writeByte(noteAttributes ? 2 : 1);
        output.writeByte(1);
        output.writeByte(tracks.size());
        infoBytes.writeTo(output);
        for (byte[] track : tracks) {
            output.writeBytes("trac");
            output.writeInt(track.length);
            output.write(track);
        }
        return bytes.toByteArray();
    }

    private static void writeInfo(DataOutputStream output, String id, byte[] payload) throws IOException {
        output.writeBytes(id);
        output.writeShort(payload.length);
        output.write(payload);
    }
}
