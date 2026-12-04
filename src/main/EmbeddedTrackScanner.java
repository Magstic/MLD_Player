package main;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import java.util.zip.GZIPInputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

import midi.StandardMidiFile;
import mld.format.MldReader;

/** Content-based MLD and MIDI discovery through binary containers and nested compression. */
final class EmbeddedTrackScanner {
    private static final int MAX_DEPTH = 12;
    private static final int MAX_DECODED_BLOB_BYTES = 128 * 1024 * 1024;
    private static final long MAX_TOTAL_DECODED_BYTES = 512L * 1024L * 1024L;
    private static final long MAX_TOTAL_TRACK_BYTES = 512L * 1024L * 1024L;
    private static final Charset LEGACY_ZIP_CHARSET = Charset.forName("windows-31j");
    private static final Pattern NUMBERED_MEMBER = Pattern.compile(".*\\.(?:sp|jar)_[0-9]+", Pattern.CASE_INSENSITIVE);

    private final MldReader reader = new MldReader();
    private Path playbackDirectory;
    private int playbackSequence;

    List<FoundTrack> scan(Path input) throws IOException {
        if (input == null) {
            throw new IllegalArgumentException("Input path is required.");
        }
        Path normalized = input.toAbsolutePath().normalize();
        long size = Files.size(normalized);
        if (size == 0L) {
            return new ArrayList<FoundTrack>();
        }
        if (size > Integer.MAX_VALUE) {
            throw new IOException("Container exceeds the 2 GiB scanner address space: " + normalized);
        }
        ScanState state = new ScanState();
        try (FileChannel channel = FileChannel.open(normalized, StandardOpenOption.READ)) {
            MappedByteBuffer mapped = channel.map(FileChannel.MapMode.READ_ONLY, 0L, size);
            scanBlob(mapped, normalized.getFileName().toString(), null, 0, state);
        }
        return state.results;
    }

    synchronized Path stageForPlayback(FoundTrack found) throws IOException {
        if (playbackDirectory == null) {
            playbackDirectory = Files.createTempDirectory("mld-player-embedded-");
            playbackDirectory.toFile().deleteOnExit();
        }
        String safeOrigin = found.origin.replaceAll("[^A-Za-z0-9._-]+", "_");
        if (safeOrigin.length() > 72) {
            safeOrigin = safeOrigin.substring(safeOrigin.length() - 72);
        }
        String name = String.format(Locale.ROOT, "%04d-%s%s", ++playbackSequence, safeOrigin, found.extension);
        Path output = playbackDirectory.resolve(name);
        output.toFile().deleteOnExit();
        Files.write(output, found.data, StandardOpenOption.CREATE_NEW);
        return output;
    }

    private void scanBlob(ByteBuffer source, String origin, String memberName, int depth, ScanState state)
            throws IOException {
        if (depth > MAX_DEPTH) {
            throw new ScanLimitException("Nested compression exceeds 12 layers");
        }
        int length = source.capacity();
        for (int offset = 0; offset <= length - 4; offset++) {
            int first = u8(source, offset);
            if (first == 'm' || first == 'M') {
                int span = tryTrack(source, offset, origin, memberName, state, first == 'M');
                if (span > 0) {
                    offset += span - 1;
                    continue;
                }
            }
            if (first == 'P' && isZipLocalHeader(source, offset)) {
                DecodedBlob decoded = tryZipMember(source, offset, origin, state);
                if (decoded != null) {
                    scanBlob(ByteBuffer.wrap(decoded.data), decoded.origin, decoded.memberName, depth + 1, state);
                    if (decoded.consumedHint > 1) {
                        offset += decoded.consumedHint - 1;
                    }
                    continue;
                }
            }
            if (first == 0x1F && isGzipHeader(source, offset)) {
                DecodedBlob decoded = tryGzip(source, offset, origin, state);
                if (decoded != null) {
                    scanBlob(ByteBuffer.wrap(decoded.data), decoded.origin, decoded.memberName, depth + 1, state);
                }
            }
        }
    }

    private int tryTrack(ByteBuffer source, int offset, String origin, String memberName, ScanState state, boolean midi)
            throws IOException {
        final int span;
        try {
            span = midi ? StandardMidiFile.embeddedLength(source, offset) : reader.containerLengthAt(source, offset);
        } catch (IOException invalidFrame) {
            return 0;
        }
        if (span == 0) return 0;
        if (state.totalTrackBytes + span > MAX_TOTAL_TRACK_BYTES) {
            throw new ScanLimitException("Discovered track data exceeds 512 MiB safety limit");
        }
        byte[] data = copy(source, offset, span);
        try {
            if (midi) StandardMidiFile.readSequence(new ByteArrayInputStream(data));
            else reader.read(data);
        } catch (IOException invalid) {
            return 0;
        }
        String title = fallbackTitle(offset == 0 ? memberName : null, state.results.size() + 1);
        state.results.add(new FoundTrack(data, origin + "@0x" + Integer.toHexString(offset), title,
                midi ? ".mid" : ".mld"));
        state.totalTrackBytes += span;
        return span;
    }

    private static String fallbackTitle(String memberName, int number) {
        if (memberName != null) {
            int slash = Math.max(memberName.lastIndexOf('/'), memberName.lastIndexOf('\\'));
            String leaf = memberName.substring(slash + 1);
            if (ApplicationTrack.supportsFileName(leaf)) {
                String stem = leaf.substring(0, leaf.lastIndexOf('.')).trim();
                if (!stem.isEmpty() && !NUMBERED_MEMBER.matcher(stem).matches()) return stem;
            }
        }
        return "Track " + number;
    }

    private DecodedBlob tryZipMember(ByteBuffer source, int offset, String origin, ScanState state)
            throws IOException {
        int flags = readLe16(source, offset + 6);
        int method = readLe16(source, offset + 8);
        int headerLength = 30 + readLe16(source, offset + 26) + readLe16(source, offset + 28);
        if ((flags & 1) != 0 || (method != 0 && method != 8) || offset + headerLength > source.capacity()) {
            return null;
        }
        // Preserve unflagged filename bytes. ZipInputStream still uses UTF-8 when the ZIP flag is set.
        try (ZipInputStream zip = new ZipInputStream(open(source, offset), StandardCharsets.ISO_8859_1)) {
            ZipEntry entry = zip.getNextEntry();
            if (entry == null || entry.isDirectory()) {
                return null;
            }
            byte[] decoded = readBounded(zip, state);
            if (decoded.length == 0) {
                return null;
            }
            String name = entry.getName();
            if ((flags & 0x0800) == 0) {
                name = decodeUnflaggedZipName(name);
            }
            if (name.isEmpty()) {
                name = "zip-member@0x" + Integer.toHexString(offset);
            }
            return new DecodedBlob(
                    decoded,
                    origin + "!" + name,
                    name,
                    zipConsumedHint(source, offset, flags, headerLength));
        } catch (ScanLimitException limit) {
            throw limit;
        } catch (IOException | IllegalArgumentException invalidZipCandidate) {
            return null;
        }
    }

    private static String decodeUnflaggedZipName(String name) {
        byte[] bytes = name.getBytes(StandardCharsets.ISO_8859_1);
        try {
            return StandardCharsets.UTF_8.newDecoder().decode(ByteBuffer.wrap(bytes)).toString();
        } catch (CharacterCodingException legacyName) {
            return new String(bytes, LEGACY_ZIP_CHARSET);
        }
    }

    private DecodedBlob tryGzip(ByteBuffer source, int offset, String origin, ScanState state)
            throws IOException {
        try (GZIPInputStream gzip = new GZIPInputStream(open(source, offset))) {
            byte[] decoded = readBounded(gzip, state);
            return decoded.length == 0
                    ? null
                    : new DecodedBlob(decoded, origin + "!gzip@0x" + Integer.toHexString(offset), null, 1);
        } catch (ScanLimitException limit) {
            throw limit;
        } catch (IOException invalidGzipCandidate) {
            return null;
        }
    }

    private static byte[] readBounded(InputStream in, ScanState state) throws IOException {
        ByteArrayOutputStream out = new ByteArrayOutputStream(8192);
        byte[] buffer = new byte[16384];
        int total = 0;
        for (int read; (read = in.read(buffer)) >= 0;) {
            if (read == 0) {
                continue;
            }
            total += read;
            if (total > MAX_DECODED_BLOB_BYTES) {
                throw new ScanLimitException("Decoded member exceeds 128 MiB safety limit");
            }
            if (state.totalDecodedBytes + total > MAX_TOTAL_DECODED_BYTES) {
                throw new ScanLimitException("Recursive decoded data exceeds 512 MiB safety limit");
            }
            out.write(buffer, 0, read);
        }
        state.totalDecodedBytes += total;
        return out.toByteArray();
    }

    private static int zipConsumedHint(ByteBuffer source, int offset, int flags, int headerLength) {
        if ((flags & 0x0008) != 0) {
            return 1;
        }
        long compressedSize = readLe32(source, offset + 18);
        long span = headerLength + compressedSize;
        return compressedSize != 0xFFFFFFFFL
                && span <= Integer.MAX_VALUE
                && span <= source.capacity() - offset
                ? (int) span
                : 1;
    }

    private static boolean isZipLocalHeader(ByteBuffer source, int offset) {
        if (offset + 30 > source.capacity()
                || u8(source, offset) != 'P'
                || u8(source, offset + 1) != 'K'
                || u8(source, offset + 2) != 0x03
                || u8(source, offset + 3) != 0x04) {
            return false;
        }
        int headerLength = 30 + readLe16(source, offset + 26) + readLe16(source, offset + 28);
        int method = readLe16(source, offset + 8);
        return readLe16(source, offset + 4) <= 63
                && (method == 0 || method == 8)
                && offset + (long) headerLength <= source.capacity();
    }

    private static boolean isGzipHeader(ByteBuffer source, int offset) {
        return offset + 10 <= source.capacity()
                && u8(source, offset) == 0x1F
                && u8(source, offset + 1) == 0x8B
                && u8(source, offset + 2) == 0x08
                && (u8(source, offset + 3) & 0xE0) == 0;
    }

    private static int u8(ByteBuffer source, int offset) {
        return source.get(offset) & 0xFF;
    }

    private static int readLe16(ByteBuffer source, int offset) {
        return u8(source, offset) | (u8(source, offset + 1) << 8);
    }

    private static long readLe32(ByteBuffer source, int offset) {
        return (long) u8(source, offset)
                | ((long) u8(source, offset + 1) << 8)
                | ((long) u8(source, offset + 2) << 16)
                | ((long) u8(source, offset + 3) << 24);
    }

    private static byte[] copy(ByteBuffer source, int offset, int length) {
        byte[] data = new byte[length];
        ByteBuffer view = source.asReadOnlyBuffer();
        view.position(offset);
        view.get(data);
        return data;
    }

    private static InputStream open(ByteBuffer source, int offset) {
        ByteBuffer view = source.asReadOnlyBuffer();
        view.position(offset);
        return new ByteBufferInputStream(view.slice());
    }

    static final class FoundTrack {
        private final byte[] data;
        private final String extension;
        final String origin;
        final String fallbackTitle;

        private FoundTrack(byte[] data, String origin, String fallbackTitle, String extension) {
            this.data = data;
            this.extension = extension;
            this.origin = origin;
            this.fallbackTitle = fallbackTitle;
        }

        byte[] copyData() {
            return data.clone();
        }
    }

    private static final class ScanState {
        final List<FoundTrack> results = new ArrayList<FoundTrack>();
        long totalDecodedBytes;
        long totalTrackBytes;
    }

    private static final class DecodedBlob {
        final byte[] data;
        final String origin;
        final String memberName;
        final int consumedHint;

        DecodedBlob(byte[] data, String origin, String memberName, int consumedHint) {
            this.data = data;
            this.origin = origin;
            this.memberName = memberName;
            this.consumedHint = consumedHint;
        }
    }

    private static final class ByteBufferInputStream extends InputStream {
        private final ByteBuffer data;

        ByteBufferInputStream(ByteBuffer data) {
            this.data = data;
        }

        @Override
        public int read() {
            return data.hasRemaining() ? data.get() & 0xFF : -1;
        }

        @Override
        public int read(byte[] buffer, int offset, int length) {
            if (!data.hasRemaining()) {
                return -1;
            }
            int count = Math.min(length, data.remaining());
            data.get(buffer, offset, count);
            return count;
        }
    }

    private static final class ScanLimitException extends IOException {
        private static final long serialVersionUID = 1L;

        ScanLimitException(String message) {
            super(message);
        }
    }
}
