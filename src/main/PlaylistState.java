package main;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

final class PlaylistState {
    private final List<Entry> entries = new ArrayList<Entry>();
    private LoopMode loopMode = LoopMode.SINGLE_TRACK;

    // 整理路徑後再比對，避免同一檔案因路徑寫法不同而重複加入。
    Entry ensure(Entry entry) {
        Entry existing = find(entry.inputPath);
        if (existing != null) {
            return existing;
        }
        entries.add(entry);
        return entry;
    }

    Entry find(Path inputPath) {
        if (inputPath == null) {
            return null;
        }
        Path normalized = inputPath.toAbsolutePath().normalize();
        for (Entry entry : entries) {
            if (entry.inputPath.equals(normalized)) {
                return entry;
            }
        }
        return null;
    }

    Entry get(int index) {
        return index >= 0 && index < entries.size() ? entries.get(index) : null;
    }

    List<Entry> entries() {
        return new ArrayList<Entry>(entries);
    }

    boolean removeAll(List<Entry> selected) {
        return entries.removeAll(selected);
    }

    int indexOf(Entry entry) {
        if (entry == null) {
            return -1;
        }
        for (int i = 0; i < entries.size(); i++) {
            if (entries.get(i) == entry) {
                return i;
            }
        }
        return -1;
    }

    int nextIndex(Entry current, int selectedIndex) {
        if (entries.isEmpty()) {
            return -1;
        }
        int currentIndex = indexOf(current);
        if (currentIndex < 0) {
            currentIndex = selectedIndex;
        }
        if (currentIndex < 0) {
            currentIndex = 0;
        }
        return entries.size() == 1 ? currentIndex : (currentIndex + 1) % entries.size();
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
        String fileName = path.getFileName().toString().toLowerCase();
        return fileName.endsWith(".mld") || fileName.endsWith(".mfi");
    }

    enum LoopMode {
        SINGLE_TRACK,
        PLAYLIST;

        LoopMode next() {
            return this == SINGLE_TRACK ? PLAYLIST : SINGLE_TRACK;
        }
    }

    /** 解析前先顯示來源名稱，解析後優先使用 MLD 內的曲名。 */
    static final class Entry {
        final Path inputPath;
        final Path sourcePath;
        private final String fallbackTitle;
        volatile ApplicationTrack loadedTrack;
        volatile String durationText;
        volatile boolean metadataLoading;
        volatile Throwable loadFailure;

        String contentTag() {
            if (MldApplicationWorkflow.isMalformedInput(loadFailure)) return "Broken";
            return loadedTrack == null ? "" : loadedTrack.contentTag;
        }

        Entry(Path inputPath, Path sourcePath, String fallbackTitle) {
            this.inputPath = inputPath;
            this.sourcePath = sourcePath;
            this.fallbackTitle = fallbackTitle;
            this.durationText = "--:--";
        }

        String displayTitle() {
            ApplicationTrack track = loadedTrack;
            if (track != null && !track.title.isEmpty()) return track.title;
            return fallbackTitle == null ? ApplicationTrack.fileStem(inputPath) : fallbackTitle;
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
