package mld.format;

/** An indexed view of a top-level trac chunk. */
public final class TrackChunk {
    private final TopLevelChunk chunk;
    public final int index;
    public final int offset;

    public TrackChunk(int index, TopLevelChunk chunk) {
        this.index = index;
        this.chunk = chunk;
        this.offset = chunk.offset;
    }

    public byte[] copyPayload() {
        return chunk.copyPayload();
    }
}
