package main;

import java.awt.EventQueue;
import java.io.IOException;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutionException;

import javax.swing.JOptionPane;
import javax.swing.SwingWorker;

import export.ExportService;
import playback.MasterVolume;
import playback.MidiOutput;
import playback.MidiOutputCatalog;
import playback.PlaybackContent;
import playback.PlaybackMonitor;
import playback.PlaybackSession;

/**
 * 接收畫面操作並安排開檔、搜尋和播放。耗時工作在背景進行，
 * 完成後再更新畫面，讓視窗等待期間仍能回應操作。
 */
final class SwingPlayerController implements SwingPlayerView.Listener {
    private static final boolean DEBUG_LOG = Boolean.getBoolean("mld.gui.debug");

    private final String[] startupArgs;
    private final TrackWorkflow workflow = new TrackWorkflow();
    private final EmbeddedTrackScanner embeddedTrackScanner = new EmbeddedTrackScanner();
    private final PlaylistState playlist = new PlaylistState();
    private final MasterVolume masterVolume = new MasterVolume(127);
    // 曲目正在預讀時若被選中播放，沿用同一次讀取，避免重複載入。
    private final Map<PlaylistState.Entry, SwingWorker<ApplicationTrack, Void>> inFlightLoads =
            new HashMap<PlaylistState.Entry, SwingWorker<ApplicationTrack, Void>>();
    private final SwingPlayerView view;
    private volatile MidiOutput midiOutput;
    private volatile boolean loading;
    private volatile boolean discoveringInputs;
    private volatile boolean sessionActive;
    private volatile boolean paused;
    private volatile boolean draggingProgress;
    private volatile boolean stopRequested;
    private volatile SeekRequest seekRequest;
    private volatile ApplicationTrack currentTrack;
    private volatile PlaylistState.Entry currentEntry;
    private volatile PlaylistState.Entry pendingPlaybackEntry;
    // 記錄等待載入後播放的曲目，避免一般預讀完成時自動播放。
    private PlaylistState.Entry foregroundLoadEntry;
    private String playlistSearchQuery = "";

    SwingPlayerController(String[] startupArgs) {
        this.startupArgs = startupArgs == null ? new String[0] : startupArgs.clone();
        List<MidiOutput> outputs = MidiOutputCatalog.availableOutputs();
        view = new SwingPlayerView(this, masterVolume.getValue(), outputs);
        midiOutput = view.midiOutput();
        view.setLoopMode(playlist.loopMode());
    }

    void show() {
        view.show();
        if (startupArgs.length > 0 && startupArgs[0] != null && !startupArgs[0].trim().isEmpty()) {
            scanAndAddInputs(
                    Collections.singletonList(Paths.get(startupArgs[0]).toAbsolutePath().normalize()),
                    true);
        }
    }

    @Override
    public void onPlayRequested() {
        if (loading) {
            return;
        }
        if (sessionActive) {
            if (currentEntry == null) return;
            paused = !paused;
            view.setPaused(paused);
            return;
        }
        PlaylistState.Entry selectedEntry = view.selectedPlaylistEntry();
        if (selectedEntry != null && (currentEntry == null || selectedEntry != currentEntry)) {
            openPlaylistEntry(selectedEntry);
            return;
        }
        if (currentTrack == null || !currentTrack.isPlayable()) {
            if (!discoveringInputs) {
                chooseAndOpenTracks(true);
            }
        } else {
            startPlayback(currentTrack);
        }
    }

    @Override
    public void onSeekDragStarted() {
        draggingProgress = sessionActive && !stopRequested;
    }

    @Override
    public void onSeekRequested(double fraction) {
        if (sessionActive && !stopRequested) {
            seekRequest = new SeekRequest(fraction);
        }
        draggingProgress = false;
    }

    @Override
    public void onLoopModeToggleRequested() {
        view.setLoopMode(playlist.toggleLoopMode());
        restartCurrentPlayback();
    }

    @Override
    public void onMidiOutputSelected(MidiOutput output) {
        if (output == null || output == midiOutput) {
            return;
        }
        midiOutput = output;
        restartCurrentPlayback();
    }

    @Override
    public void onMasterVolumeChanged(int value) {
        masterVolume.setValue(value);
    }

    @Override
    public void onPlaylistEntryActivated(PlaylistState.Entry entry) {
        openPlaylistEntry(entry);
    }

    @Override
    public void onPlaylistDeleteRequested(List<PlaylistState.Entry> selected) {
        if (!playlist.removeAll(selected)) return;
        if (selected.contains(pendingPlaybackEntry)) pendingPlaybackEntry = null;

        boolean removedCurrent = selected.contains(currentEntry);
        if (removedCurrent) {
            currentEntry = null;
            currentTrack = null;
            if (sessionActive) stopRequested = true;
        }
        boolean removedLoading = selected.contains(foregroundLoadEntry);
        if (removedLoading) {
            foregroundLoadEntry = null;
            loading = false;
            view.setLoading(false);
        }

        // 先解除待載入的曲目，再取消工作，避免完成回呼啟動已移除的曲目。
        for (PlaylistState.Entry entry : selected) {
            SwingWorker<ApplicationTrack, Void> worker = inFlightLoads.remove(entry);
            if (worker != null) worker.cancel(false);
        }
        if ((removedCurrent || removedLoading) && !loading) {
            view.showTrack(currentTrack == null ? null : currentEntry);
        }
        refreshPlaylistView();
    }

    @Override
    public void onPlaylistExportRequested(List<PlaylistState.Entry> entries) {
        Path directory = view.chooseExportDirectory();
        if (directory == null) return;
        Map<Path, String> files = new LinkedHashMap<Path, String>();
        for (PlaylistState.Entry entry : entries) files.put(entry.inputPath, entry.exportTitle());
        new SwingWorker<ExportService.BatchArtifacts, Void>() {
            @Override
            protected ExportService.BatchArtifacts doInBackground() throws IOException {
                return new ExportService().copyOriginals(files, directory, "Save");
            }

            @Override
            protected void done() {
                try {
                    ExportService.BatchArtifacts result = get();
                    String summary = "Exported " + result.exportedCount + " of " + files.size() + " files\n"
                            + result.outputDir;
                    if (result.failures.isEmpty()) {
                        view.showInformation(summary, "Export complete");
                    } else {
                        view.showDetails("Export result", summary + "\n\n" + String.join("\n", result.failures),
                                JOptionPane.WARNING_MESSAGE);
                    }
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    view.showError("Export interrupted.", "Export failed");
                } catch (ExecutionException e) {
                    view.showError(e.getCause().getMessage(), "Export failed");
                }
            }
        }.execute();
    }

    @Override
    public void onPlaylistSearchChanged(String query) {
        playlistSearchQuery = query == null ? "" : query.trim();
        refreshPlaylistView();
    }

    @Override
    public void onFilesDropped(List<Path> files) {
        scanAndAddInputs(files, false);
    }

    @Override
    public void onWindowClosing() {
        stopRequested = true;
    }

    private void restartCurrentPlayback() {
        if (sessionActive && currentEntry != null) {
            pendingPlaybackEntry = currentEntry;
            paused = false;
            view.setPaused(false);
            stopRequested = true;
        }
    }

    private void openPlaylistEntry(PlaylistState.Entry entry) {
        if (entry == null) {
            return;
        }
        view.followPlaybackEntry(entry);
        if (sessionActive) {
            if (entry == currentEntry) {
                return;
            }
            // 等目前曲目停止後再換曲，避免同時發聲。
            pendingPlaybackEntry = entry;
            paused = false;
            view.setPaused(false);
            stopRequested = true;
            return;
        }
        loadTrack(entry);
    }

    private PlaylistState.Entry ensurePlaylistEntry(PlaylistState.Entry discovered) {
        PlaylistState.Entry entry = playlist.ensure(discovered);
        if (entry != discovered) return entry;
        refreshPlaylistView();
        requestLoad(entry);
        if (playlist.size() == 1) {
            view.selectPlaylistEntry(entry);
        }
        return entry;
    }

    @Override
    public void onAddFilesRequested() {
        if (!discoveringInputs) {
            chooseAndOpenTracks(playlist.isEmpty());
        }
    }

    private void chooseAndOpenTracks(boolean autoPlayFirst) {
        List<Path> selected = view.chooseOpenPaths();
        if (!selected.isEmpty()) {
            scanAndAddInputs(selected, autoPlayFirst);
        }
    }

    private void scanAndAddInputs(final List<Path> selected, final boolean autoPlayFirst) {
        if (selected == null || selected.isEmpty() || discoveringInputs) {
            return;
        }
        discoveringInputs = true;
        SwingWorker<List<PlaylistState.Entry>, Void> worker = new SwingWorker<List<PlaylistState.Entry>, Void>() {
            @Override
            protected List<PlaylistState.Entry> doInBackground() throws Exception {
                return discoverInputs(selected);
            }

            @Override
            protected void done() {
                discoveringInputs = false;
                try {
                    List<PlaylistState.Entry> files = get();
                    if (files.isEmpty()) {
                        view.showInformation("No MLD or MIDI tracks were found.", "Nothing to open");
                        return;
                    }
                    addFilesToPlaylist(files, autoPlayFirst);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                } catch (Exception e) {
                    Throwable cause = e.getCause() == null ? e : e.getCause();
                    debugException("Input discovery failed", cause);
                    view.showError(
                            cause.getMessage() == null ? "Unable to scan the selected input." : cause.getMessage(),
                            "Open failed");
                }
            }
        };
        worker.execute();
    }

    private List<PlaylistState.Entry> discoverInputs(List<Path> selected) throws IOException {
        List<PlaylistState.Entry> resolved = new ArrayList<PlaylistState.Entry>();
        for (Path input : selected) {
            if (input == null) {
                continue;
            }
            Path normalized = input.toAbsolutePath().normalize();
            if (Files.isDirectory(normalized)) {
                List<Path> children = new ArrayList<Path>();
                try (DirectoryStream<Path> stream = Files.newDirectoryStream(normalized)) {
                    for (Path child : stream) {
                        if (Files.isRegularFile(child)) {
                            children.add(child.toAbsolutePath().normalize());
                        }
                    }
                }
                Collections.sort(children);
                for (Path child : children) {
                    discoverFile(child, resolved);
                }
            } else if (Files.isRegularFile(normalized)) {
                discoverFile(normalized, resolved);
            }
        }
        return resolved;
    }

    // 從遊戲資料或壓縮檔取出的曲目先存成暫存檔，再用一般曲目的流程載入。
    private void discoverFile(Path input, List<PlaylistState.Entry> resolved) throws IOException {
        if (PlaylistState.accepts(input)) {
            resolved.add(new PlaylistState.Entry(input, input, null));
            return;
        }
        final List<EmbeddedTrackScanner.FoundTrack> found;
        try {
            found = embeddedTrackScanner.scan(input);
        } catch (IOException e) {
            debugException("Skipping unscannable container: " + input, e);
            return;
        }
        for (EmbeddedTrackScanner.FoundTrack track : found) {
            resolved.add(new PlaylistState.Entry(embeddedTrackScanner.stageForPlayback(track), input, track.fallbackTitle));
        }
    }

    private void addFilesToPlaylist(List<PlaylistState.Entry> files, boolean autoPlayFirst) {
        PlaylistState.Entry firstEntry = null;
        for (PlaylistState.Entry file : files) {
            PlaylistState.Entry entry = ensurePlaylistEntry(file);
            if (firstEntry == null) {
                firstEntry = entry;
            }
        }
        if (firstEntry == null) {
            return;
        }
        view.selectPlaylistEntry(firstEntry);
        if (autoPlayFirst) {
            openPlaylistEntry(firstEntry);
        }
    }

    private void requestLoad(final PlaylistState.Entry entry) {
        if (entry == null || entry.loadedTrack != null || inFlightLoads.containsKey(entry)) {
            return;
        }
        entry.metadataLoading = true;
        entry.loadFailure = null;
        view.repaintPlaylist();
        SwingWorker<ApplicationTrack, Void> worker = new SwingWorker<ApplicationTrack, Void>() {
            @Override
            protected ApplicationTrack doInBackground() throws Exception {
                return workflow.load(entry.inputPath);
            }

            @Override
            protected void done() {
                if (inFlightLoads.remove(entry) != this) return;
                entry.metadataLoading = false;
                ApplicationTrack track = null;
                try {
                    track = get();
                    applyLoadedTrackToEntry(entry, track);
                } catch (Exception e) {
                    entry.loadFailure = e instanceof java.util.concurrent.ExecutionException ? e.getCause() : e;
                    entry.durationText = "--:--";
                }
                // 只有使用者要求播放的曲目會在讀取完成後啟動，其他曲目只更新清單。
                if (entry == foregroundLoadEntry) {
                    foregroundLoadEntry = null;
                    loading = false;
                    view.setLoading(false);
                    if (track != null) {
                        currentTrack = track;
                        applyTrack(entry);
                        startPlayback(track);
                    } else {
                        debugException("Load failed", entry.loadFailure);
                        showLoadFailure(entry);
                    }
                }
                view.repaintPlaylist();
            }
        };
        inFlightLoads.put(entry, worker);
        worker.execute();
    }

    private void applyLoadedTrackToEntry(PlaylistState.Entry entry, ApplicationTrack track) {
        if (entry == null || track == null) {
            return;
        }
        entry.loadedTrack = track;
        entry.durationText = SwingPlayerView.formatTime(track.durationMillis / 1000);
        entry.loadFailure = null;
        refreshPlaylistView();
    }

    private void loadTrack(PlaylistState.Entry entry) {
        foregroundLoadEntry = entry;
        if (entry.loadedTrack != null) {
            foregroundLoadEntry = null;
            loading = false;
            view.setLoading(false);
            currentTrack = entry.loadedTrack;
            applyTrack(entry);
            startPlayback(entry.loadedTrack);
            return;
        }
        loading = true;
        entry.metadataLoading = true;
        view.setLoading(true);
        view.repaintPlaylist();
        requestLoad(entry);
    }

    private void applyTrack(PlaylistState.Entry entry) {
        currentEntry = entry;
        refreshPlaylistView();
        view.showTrack(entry);
    }

    private void showLoadFailure(PlaylistState.Entry entry) {
        currentTrack = null;
        entry.durationText = "--:--";
        refreshPlaylistView();
        view.showLoadFailure();
        view.repaintPlaylist();
    }

    private void startPlayback(final ApplicationTrack track) {
        if (track == null || loading || sessionActive || !track.isPlayable()) {
            return;
        }
        debugLog("Starting playback for: " + track.displayTitle());
        sessionActive = true;
        paused = false;
        draggingProgress = false;
        stopRequested = false;
        seekRequest = null;
        view.setPlaybackPreparing();
        view.repaintPlaylist();

        Thread worker = new Thread(() -> {
            debugLog("Playback thread started");
            boolean completed = false;
            String failureMessage = null;
            try {
                PlaybackMonitor monitor = new PlaybackMonitor() {
                    private SeekRequest consumedSeek;

                    @Override
                    public void onPlaybackPrepared(Descriptor descriptor) {
                        EventQueue.invokeLater(() -> {
                            if (currentTrack == track && !stopRequested) {
                                view.setLoopMarkers(descriptor.loopMarkers);
                                view.setPlaybackStarted();
                            }
                        });
                    }

                    @Override
                    public void onPlaybackProgress(final Progress progress) {
                        SeekRequest appliedSeek = consumedSeek;
                        EventQueue.invokeLater(() -> {
                            // 忽略拖曳前或跳轉前的舊進度，避免滑塊被拉回先前位置。
                            if (currentTrack == track && !draggingProgress && appliedSeek == seekRequest) {
                                view.setPlaybackProgress(progress.fraction, progress.total);
                            }
                        });
                    }

                    @Override
                    public double pollSeekFraction() {
                        SeekRequest request = seekRequest;
                        if (consumedSeek == request || request == null) return Double.NaN;
                        consumedSeek = request;
                        return request.fraction;
                    }

                    @Override
                    public boolean isStopRequested() {
                        return stopRequested;
                    }

                    @Override
                    public boolean isPauseRequested() {
                        return paused || draggingProgress;
                    }
                };
                // 單曲循環由播放端處理，清單循環則在結束後安排下一首。
                int loopCount = playlist.loopMode() == PlaylistState.LoopMode.PLAYLIST ? 0 : -1;
                PlaybackContent content = workflow.preparePlayback(track);
                completed = new PlaybackSession().play(
                        content,
                        loopCount,
                        monitor,
                        midiOutput,
                        masterVolume);
            } catch (Exception e) {
                failureMessage = e.getMessage();
                if (failureMessage == null || failureMessage.trim().isEmpty()) {
                    failureMessage = e.getClass().getSimpleName();
                }
                debugException("Playback failed: " + failureMessage, e);
            } finally {
                final boolean completedNaturally = completed;
                final String finalFailureMessage = failureMessage;
                EventQueue.invokeLater(() -> onPlaybackFinished(completedNaturally, finalFailureMessage));
            }
        }, "mld-player-swing-playback");
        worker.setDaemon(true);
        worker.start();
    }

    private static final class SeekRequest {
        final double fraction;

        SeekRequest(double fraction) {
            this.fraction = fraction;
        }
    }

    private void onPlaybackFinished(boolean completedNaturally, String failureMessage) {
        sessionActive = false;
        paused = false;
        draggingProgress = false;
        stopRequested = false;
        view.setPlaybackStopped();
        PlaylistState.Entry queuedEntry = pendingPlaybackEntry;
        pendingPlaybackEntry = null;
        if (currentEntry == null) {
            if (queuedEntry != null) openPlaylistEntry(queuedEntry);
            return;
        }
        if (failureMessage != null) {
            view.setProgressValue(0);
            view.showPlaybackFailure();
            if (queuedEntry != null) {
                openPlaylistEntry(queuedEntry);
            }
            return;
        }
        if (queuedEntry != null) {
            view.setProgressValue(0);
            openPlaylistEntry(queuedEntry);
            return;
        }
        if (completedNaturally
                && playlist.loopMode() == PlaylistState.LoopMode.PLAYLIST
                && !playlist.isEmpty()) {
            view.setProgressValue(0);
            playNextPlaylistTrack();
            return;
        }
        view.setProgressValue(completedNaturally ? 1000 : 0);
        view.repaintPlaylist();
    }

    private void playNextPlaylistTrack() {
        int nextIndex = playlist.nextIndex(currentEntry, playlist.indexOf(view.selectedPlaylistEntry()));
        PlaylistState.Entry entry = playlist.get(nextIndex);
        if (entry != null) {
            openPlaylistEntry(entry);
        }
    }


    private void refreshPlaylistView() {
        List<PlaylistState.Entry> visible = new ArrayList<PlaylistState.Entry>();
        List<PlaylistState.Entry> allEntries = playlist.entries();
        for (PlaylistState.Entry entry : allEntries) {
            if (matchesPlaylistFilter(entry, playlistSearchQuery)) {
                visible.add(entry);
            }
        }
        view.setPlaylistEntries(visible);
        if (view.selectedPlaylistEntry() == null) {
            if (currentEntry != null && visible.contains(currentEntry)) {
                view.selectPlaylistEntry(currentEntry);
            } else if (!visible.isEmpty() && allEntries.size() == 1) {
                view.selectPlaylistEntry(visible.get(0));
            }
        }
        view.setActiveEntry(currentEntry);
        view.updatePlaylistChrome(visible.size(), allEntries.size());
        view.repaintPlaylist();
    }

    static boolean matchesPlaylistFilter(PlaylistState.Entry entry, String query) {
        if (entry == null) {
            return false;
        }
        if (query == null || query.trim().isEmpty()) {
            return true;
        }
        String needle = query.trim().toLowerCase(Locale.ROOT);
        StringBuilder haystack = new StringBuilder();
        haystack.append(entry.displayTitle()).append(' ');
        if (entry.inputPath != null && entry.inputPath.getFileName() != null) {
            haystack.append(entry.inputPath.getFileName().toString()).append(' ');
        }
        if (entry.loadedTrack != null) {
            haystack.append(entry.loadedTrack.displayCopyright()).append(' ');
        }
        return haystack.toString().toLowerCase(Locale.ROOT).contains(needle);
    }

    private static void debugLog(String message) {
        if (DEBUG_LOG) {
            System.err.println("[MLD Player GUI] " + message);
        }
    }

    private static void debugException(String message, Throwable error) {
        if (!DEBUG_LOG) {
            return;
        }
        System.err.println("[MLD Player GUI] " + message);
        if (error != null) {
            error.printStackTrace(System.err);
        }
    }
}
