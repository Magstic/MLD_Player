package main;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

final class PlaylistState {
    // 同一條路徑只保留第一次加入的曲目。播放順序與加入順序一致，搜尋只改變顯示結果。
    private final Map<Path, Entry> entries = new LinkedHashMap<Path, Entry>();
    private LoopMode loopMode = LoopMode.SINGLE_TRACK;

    Entry ensure(Entry entry) {
        Entry existing = entries.putIfAbsent(entry.inputPath, entry);
        return existing == null ? entry : existing;
    }

    List<Entry> visibleEntries(String query) {
        if (query.isEmpty()) return new ArrayList<Entry>(entries.values());
        List<Entry> result = new ArrayList<Entry>();
        for (Entry entry : entries.values()) {
            if (entry.matches(query)) result.add(entry);
        }
        return result;
    }

    boolean removeAll(List<Entry> selected) {
        boolean removed = false;
        for (Entry entry : selected) {
            if (entries.remove(entry.inputPath, entry)) removed = true;
        }
        return removed;
    }

    Entry next(Entry current, Entry selected) {
        if (entries.isEmpty()) return null;
        Entry first = entries.values().iterator().next();
        Entry anchor = current != null ? current : selected;
        if (anchor == null) anchor = first;
        boolean found = false;
        for (Entry entry : entries.values()) {
            if (found) return entry;
            found = entry == anchor;
        }
        return first;
    }

    boolean isEmpty() {
        return entries.isEmpty();
    }

    int size() {
        return entries.size();
    }

    LoopMode loopMode() {
        return loopMode;
    }

    LoopMode toggleLoopMode() {
        loopMode = loopMode.next();
        return loopMode;
    }

    static boolean accepts(Path path) {
        if (path == null || path.getFileName() == null) {
            return false;
        }
        return ApplicationTrack.supportsFileName(path.getFileName().toString());
    }

    enum LoopMode {
        SINGLE_TRACK,
        PLAYLIST;

        LoopMode next() {
            return this == SINGLE_TRACK ? PLAYLIST : SINGLE_TRACK;
        }
    }

    /** 解析前先顯示來源名稱，解析後優先使用檔案內的曲名。 */
    static final class Entry {
        final Path inputPath;
        final Path sourcePath;
        private final String fallbackTitle;
        volatile ApplicationTrack loadedTrack;
        volatile String durationText;
        volatile boolean metadataLoading;
        volatile Throwable loadFailure;

        String contentTag() {
            if (TrackWorkflow.isMalformedInput(loadFailure)) return "Broken";
            return loadedTrack == null ? "" : loadedTrack.contentTag;
        }

        Entry(Path inputPath, Path sourcePath, String fallbackTitle) {
            this.inputPath = inputPath.toAbsolutePath().normalize();
            this.sourcePath = sourcePath;
            this.fallbackTitle = fallbackTitle;
            this.durationText = "--:--";
        }

        String displayTitle() {
            ApplicationTrack track = loadedTrack;
            if (track != null && !track.title.isEmpty()) return track.title;
            return fallbackTitle == null ? ApplicationTrack.fileStem(inputPath) : fallbackTitle;
        }

        boolean matches(String query) {
            if (query.isEmpty()) return true;
            StringBuilder text = new StringBuilder(displayTitle()).append(' ');
            if (inputPath.getFileName() != null) text.append(inputPath.getFileName()).append(' ');
            if (loadedTrack != null) text.append(loadedTrack.displayCopyright());
            return text.toString().toLowerCase(Locale.ROOT).contains(query);
        }

        String exportTitle() {
            return fallbackTitle == null ? null : displayTitle();
        }

        @Override
        public String toString() {
            return displayTitle();
        }
    }
}
