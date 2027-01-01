package audio;

import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.zip.InflaterInputStream;

/** Each zlib stream starts with a four-byte format identifier followed by big-endian data. */
final class SynthData extends DataInputStream {
    SynthData(String name) throws IOException {
        super(new BufferedInputStream(resource(name)));
    }

    private static InputStream resource(String name) throws IOException {
        InputStream input = SynthData.class.getResourceAsStream(name);
        if (input == null) throw new IOException("Missing audio resource: " + name);
        return new InflaterInputStream(new BufferedInputStream(input));
    }

    void requireHeader(String expected) throws IOException {
        byte[] header = new byte[4];
        readFully(header);
        if (!expected.equals(new String(header, StandardCharsets.US_ASCII))) {
            throw new IOException("Expected audio data format " + expected);
        }
    }

    int[] readShorts(int length) throws IOException {
        int[] values = new int[length];
        for (int i = 0; i < length; i++) values[i] = readShort();
        return values;
    }

    int[] readUnsignedShorts(int length) throws IOException {
        int[] values = new int[length];
        for (int i = 0; i < length; i++) values[i] = readUnsignedShort();
        return values;
    }

    int[] readSignedBytes(int length) throws IOException {
        int[] values = new int[length];
        for (int i = 0; i < length; i++) values[i] = readByte();
        return values;
    }

    byte[][] readWaveforms() throws IOException {
        byte[][] waves = new byte[readUnsignedShort()][];
        for (int i = 0; i < waves.length; i++) {
            byte[] wave = new byte[readUnsignedShort()];
            readFully(wave);
            waves[i] = wave;
        }
        return waves;
    }

    int readIndex(int count) throws IOException {
        int index = readUnsignedShort();
        if (index >= count) throw new IOException("Invalid factory data index " + index);
        return index;
    }

    void requireEnd() throws IOException {
        if (read() != -1) throw new IOException("Unexpected trailing audio data");
    }
}
