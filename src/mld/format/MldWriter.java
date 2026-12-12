package mld.format;

import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CodingErrorAction;
import java.util.Collections;
import java.util.List;

/** Serializes MLD headers, resources and track chunks. */
public final class MldWriter {
    public byte[] writeMelody(String version, String title, boolean noteAttributes, int extendedStatus,
            List<byte[]> tracks) throws IOException {
        return writeContainer(version, title, 1, noteAttributes, extendedStatus, null, tracks);
    }

    public byte[] writeSampleTrack(String version, String title, boolean compact, byte[] track) throws IOException {
        return writeContainer(version, title, compact ? 1 : 2, true, 0, null,
                Collections.singletonList(track));
    }

    public byte[] writeSample(String version, String title, int selector, int rate, int bits, int channels,
            byte[] codes, byte[] track) throws IOException {
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        DataOutputStream resource = new DataOutputStream(bytes);
        resource.writeShort(11);
        resource.writeByte(selector);
        resource.writeByte(3);
        writeInfo(resource, "adpm", new byte[] {(byte)(rate / 1000), (byte)bits,
                (byte)(channels | (channels - 1) << 3)});
        resource.write(codes);
        return writeContainer(version, title, 2, false, 1, bytes.toByteArray(), Collections.singletonList(track));
    }

    private byte[] writeContainer(String version, String title, int majorType,
            boolean noteAttributes, int extendedStatus, byte[] resource, List<byte[]> tracks) throws IOException {
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        DataOutputStream output = new DataOutputStream(bytes);

        ByteArrayOutputStream infoBytes = new ByteArrayOutputStream();
        DataOutputStream info = new DataOutputStream(infoBytes);
        writeInfo(info, "sorc", new byte[] {0});
        if (title != null && !title.isEmpty()) writeTitle(info, title);
        info.writeBytes("vers");
        info.writeShort(4);
        info.writeBytes(version);
        if (noteAttributes) writeInfo(info, "note", new byte[] {0, 1});
        if (extendedStatus >= 0) {
            writeInfo(info, "exst", new byte[] {0, (byte)extendedStatus});
        }
        if (resource != null) writeInfo(info, "ainf", new byte[] {1});

        long size = 5L + infoBytes.size() + (resource == null ? 0L : 8L + resource.length);
        for (byte[] track : tracks) {
            size += 8L + track.length;
        }
        if (size > Integer.MAX_VALUE - 8L) {
            throw new IOException("MLD is too large.");
        }
        output.writeBytes("melo");
        output.writeInt((int) size);
        output.writeShort(3 + infoBytes.size());
        output.writeByte(majorType);
        output.writeByte(1);
        output.writeByte(tracks.size());
        infoBytes.writeTo(output);
        if (resource != null) {
            output.writeBytes("adat");
            output.writeInt(resource.length);
            output.write(resource);
        }
        for (byte[] track : tracks) {
            output.writeBytes("trac");
            output.writeInt(track.length);
            output.write(track);
        }
        return bytes.toByteArray();
    }

    private static void writeTitle(DataOutputStream output, String title) throws IOException {
        ByteBuffer bytes = ByteBuffer.allocate(64);
        Charset.forName("MS932").newEncoder()
                .onMalformedInput(CodingErrorAction.REPLACE)
                .onUnmappableCharacter(CodingErrorAction.REPLACE)
                .encode(CharBuffer.wrap(title), bytes, true);
        output.writeBytes("titl");
        output.writeShort(bytes.position());
        output.write(bytes.array(), 0, bytes.position());
    }

    private static void writeInfo(DataOutputStream output, String id, byte[] payload) throws IOException {
        output.writeBytes(id);
        output.writeShort(payload.length);
        output.write(payload);
    }
}
