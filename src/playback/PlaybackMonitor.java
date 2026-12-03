package playback;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public interface PlaybackMonitor {
    PlaybackMonitor NONE = new PlaybackMonitor() {
        @Override
        public void onPlaybackPrepared(Descriptor descriptor) {
        }

        @Override
        public void onPlaybackProgress(Progress progress) {
        }

        @Override
        public boolean isStopRequested() {
            return false;
        }
    };

    void onPlaybackPrepared(Descriptor descriptor);

    void onPlaybackProgress(Progress progress);

    default void onPlaybackFinished(Progress progress, boolean completedNaturally) {
    }

    boolean isStopRequested();

    default boolean isPauseRequested() {
        return false;
    }

    /** Returns the next requested slider position, or NaN when there is no request. */
    default double pollSeekFraction() {
        return Double.NaN;
    }

    final class Descriptor {
        public final String mode;
        public final String loopDescription;
        public final String backend;
        public final String output;
        public final List<Double> loopMarkers;

        public Descriptor(String mode, String loopDescription, String backend, String output, List<Double> loopMarkers) {
            this.mode = mode;
            this.loopDescription = loopDescription;
            this.backend = backend;
            this.output = output;
            this.loopMarkers = Collections.unmodifiableList(new ArrayList<Double>(loopMarkers));
        }
    }

    final class Progress {
        public final long position;
        public final long total;
        public final double fraction;
        public final String label;

        Progress(long position, long total, double fraction, String label) {
            this.position = position;
            this.total = total;
            this.fraction = fraction;
            this.label = label;
        }
    }
}
