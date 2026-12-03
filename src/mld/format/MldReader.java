package mld.format;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public final class MldReader {
    private static final Charset ASCII = StandardCharsets.US_ASCII;
    private static final Charset SHIFT_JIS = Charset.forName("MS932");

    private static final Set<String> INFO_CHUNK_IDS = new HashSet<String>(Arrays.asList(
            "vers",
            "sorc",
            "prot",
            "auth",
            "titl",
            "copy",
            "code",
            "date",
            "note",
            "exst",
            "supt"));
    private static final ChunkSpec INFO = new ChunkSpec(2, "info");
    private static final ChunkSpec CUE = new ChunkSpec(2, "cue");
    private static final ChunkSpec HEADER_RESOURCE = new ChunkSpec(2, "resource");
    private static final ChunkSpec AUDIO_DATA = new ChunkSpec(4, "resource");
    private static final ChunkSpec TRACK = new ChunkSpec(4, "track");

    public MldDocument read(Path path) throws IOException {
        return read(Files.readAllBytes(path));
    }

    /** Returns the exact MLD container length at {@code offset} within a larger byte source. */
    public int containerLengthAt(ByteBuffer data, int offset) throws IOException {
        if (data == null) {
            throw new IllegalArgumentException("MLD byte source is required");
        }
        int limit = data.limit();
        if (offset < 0 || offset > limit - 13) {
            throw new MldFormatException("MLD frame is too small");
        }
        if (u8(data, offset) != 'm'
                || u8(data, offset + 1) != 'e'
                || u8(data, offset + 2) != 'l'
                || u8(data, offset + 3) != 'o') {
            throw new MldFormatException("Unsupported MLD magic");
        }
        long containerLength = readBe32(data, offset + 4) + 8L;
        if (containerLength < 13L) {
            throw new MldFormatException("Declared MLD size ends before fixed header");
        }
        if (containerLength > Integer.MAX_VALUE || containerLength > limit - offset) {
            throw new MldFormatException("Truncated MLD container");
        }
        return (int) containerLength;
    }

    public MldDocument read(byte[] data) throws IOException {
        if (data.length < 13) {
            throw new MldFormatException("MLD file too small");
        }

        ByteBuffer source = ByteBuffer.wrap(data);
        int logicalEnd = containerLengthAt(source, 0);
        String magic = "melo";
        long sizeField = logicalEnd - 8L;

        int headerLength = Short.toUnsignedInt(source.getShort(8));
        int majorType = data[10] & 0xFF;
        int minorType = data[11] & 0xFF;
        int trackCount = data[12] & 0xFF;

        int offset = 13;
        int noteExtraBytes = 0;
        int exstSize = 0;
        boolean noteSeen = false;
        boolean exstSeen = false;
        List<Long> cuePointOffsets = new ArrayList<Long>();
        List<TopLevelChunk> topLevelChunks = new ArrayList<TopLevelChunk>();
        List<TrackChunk> tracks = new ArrayList<TrackChunk>();

        while (offset < logicalEnd) {
            if (offset + 4 > logicalEnd) {
                throw new MldFormatException("Truncated top-level chunk id at 0x" + Integer.toHexString(offset));
            }

            String chunkId = new String(data, offset, 4, ASCII);
            ChunkSpec chunkSpec = specForTopLevelChunk(chunkId);
            if (chunkSpec == null) {
                throw new MldFormatException("Unsupported top-level chunk: " + chunkId + " at 0x" + Integer.toHexString(offset));
            }

            int payloadLength;
            int payloadStart;
            if (chunkSpec.lengthFieldBytes == 2) {
                if (offset + 6 > logicalEnd) {
                    throw new MldFormatException("Truncated top-level chunk header at 0x" + Integer.toHexString(offset));
                }
                payloadLength = Short.toUnsignedInt(source.getShort(offset + 4));
                payloadStart = offset + 6;
            } else {
                if (offset + 8 > logicalEnd) {
                    throw new MldFormatException("Truncated top-level chunk header at 0x" + Integer.toHexString(offset));
                }
                payloadLength = (int) readBe32(source, offset + 4);
                payloadStart = offset + 8;
            }

            int payloadEnd = payloadStart + payloadLength;
            ensureRange(logicalEnd, payloadStart, payloadEnd, "top-level chunk " + chunkId);

            String decodedText = decodeTextIfUseful(chunkId, data, payloadStart, payloadLength);
            TopLevelChunk topLevelChunk = new TopLevelChunk(
                    chunkId,
                    offset,
                    payloadLength,
                    chunkSpec.lengthFieldBytes,
                    chunkSpec.category,
                    data,
                    payloadStart,
                    decodedText);
            topLevelChunks.add(topLevelChunk);

            if ("note".equals(chunkId)) {
                if (!noteSeen) {
                    if (payloadLength != 2) {
                        throw new MldFormatException("Top-level note chunk must use a 2-byte payload");
                    }
                    noteExtraBytes = Short.toUnsignedInt(source.getShort(payloadStart));
                    noteSeen = true;
                }
            } else if ("exst".equals(chunkId)) {
                if (!exstSeen) {
                    if (payloadLength != 2) {
                        throw new MldFormatException("Top-level exst chunk must use a 2-byte payload");
                    }
                    exstSize = Short.toUnsignedInt(source.getShort(payloadStart));
                    exstSeen = true;
                }
            } else if ("cuep".equals(chunkId)) {
                cuePointOffsets = parseCuePointOffsets(source, payloadStart, payloadLength, trackCount);
            }

            if ("trac".equals(chunkId)) {
                tracks.add(new TrackChunk(tracks.size(), topLevelChunk));
            }

            offset = payloadEnd;
        }

        return new MldDocument(
                magic,
                sizeField,
                headerLength,
                majorType,
                minorType,
                trackCount,
                noteExtraBytes,
                exstSize,
                cuePointOffsets,
                topLevelChunks,
                tracks);
    }

    private static ChunkSpec specForTopLevelChunk(String chunkId) {
        if (INFO_CHUNK_IDS.contains(chunkId)) {
            return INFO;
        }
        switch (chunkId) {
            case "cuep": return CUE;
            case "thrd":
            case "ainf": return HEADER_RESOURCE;
            case "adat": return AUDIO_DATA;
            case "trac": return TRACK;
            default: return null;
        }
    }

    private static void ensureRange(int length, int start, int end, String label) throws IOException {
        if (start < 0 || end < start || end > length) {
            throw new MldFormatException("Invalid range for " + label);
        }
    }

    private static long readBe32(ByteBuffer data, int offset) {
        return ((long) u8(data, offset) << 24)
                | ((long) u8(data, offset + 1) << 16)
                | ((long) u8(data, offset + 2) << 8)
                | u8(data, offset + 3);
    }

    private static int u8(ByteBuffer data, int offset) {
        return data.get(offset) & 0xFF;
    }

    private static List<Long> parseCuePointOffsets(ByteBuffer source, int offset, int length, int trackCount)
            throws IOException {
        if (length != trackCount * 4) {
            throw new MldFormatException("Top-level cuep chunk must contain one 32-bit offset per declared track");
        }
        List<Long> offsets = new ArrayList<Long>();
        for (int i = 0; i < trackCount; i++) {
            offsets.add(Long.valueOf(readBe32(source, offset + i * 4)));
        }
        return offsets;
    }

    private static String decodeTextIfUseful(String chunkId, byte[] data, int offset, int length) {
        if ("titl".equals(chunkId)
                || "copy".equals(chunkId)
                || "date".equals(chunkId)
                || "vers".equals(chunkId)
                || "supt".equals(chunkId)
                || "auth".equals(chunkId)
                || "prot".equals(chunkId)) {
            return new String(data, offset, length, SHIFT_JIS);
        }
        return null;
    }

    private static final class ChunkSpec {
        final int lengthFieldBytes;
        final String category;

        ChunkSpec(int lengthFieldBytes, String category) {
            this.lengthFieldBytes = lengthFieldBytes;
            this.category = category;
        }
    }
}
