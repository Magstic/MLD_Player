package playback;

/** The UI publishes one value. Device I/O stays on the playback thread. */
public final class MasterVolume {
    private volatile int value;

    public MasterVolume(int value) {
        this.value = clamp(value);
    }

    public int getValue() {
        return value;
    }

    public void setValue(int value) {
        this.value = clamp(value);
    }

    static int scaleChannelVolume(int channelVolume, int masterVolume) {
        int source = clamp(channelVolume);
        int master = clamp(masterVolume);
        return (source * master + 63) / 127;
    }

    static int clamp(int value) {
        return Math.max(0, Math.min(127, value));
    }
}
