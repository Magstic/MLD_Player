package main;

import java.awt.BasicStroke;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Toolkit;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.event.KeyEvent;
import java.awt.Insets;
import java.awt.Point;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.StringSelection;
import java.awt.datatransfer.Transferable;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.File;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JDialog;
import javax.swing.KeyStroke;
import javax.swing.UIManager;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JMenuItem;
import javax.swing.JPopupMenu;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSlider;
import javax.swing.ListCellRenderer;
import javax.swing.ListSelectionModel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.TransferHandler;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.border.EmptyBorder;
import javax.swing.filechooser.FileNameExtensionFilter;

import playback.MidiOutput;

final class SwingPlayerView {
    interface Listener {
        void onPlayRequested();
        void onAddFilesRequested();
        void onSeekDragStarted();
        void onSeekRequested(double fraction);
        void onLoopModeToggleRequested();
        void onMidiOutputSelected(MidiOutput output);
        void onMasterVolumeChanged(int value);
        void onPlaylistEntryActivated(PlaylistState.Entry entry);
        void onPlaylistDeleteRequested(List<PlaylistState.Entry> entries);
        void onPlaylistSearchChanged(String query);
        void onPlaylistExportRequested(List<PlaylistState.Entry> entries);
        void onFilesDropped(List<Path> files);
        void onWindowClosing();
    }

    private static final Color SURFACE = UIManager.getColor("List.background");
    private static final Color INK = UIManager.getColor("List.foreground");
    private static final Color MUTED = SwingPlayerWidgets.mix(INK, SURFACE, 0.32f);

    private final Listener listener;
    private final int initialVolume;
    private JFrame frame;
    private SwingPlayerWidgets.PlayButton playButton;
    private JLabel titleLabel;
    private JLabel copyrightLabel;
    private JLabel positionLabel;
    private JLabel durationLabel;
    private long positionSeconds = -1;
    private long totalSeconds = -1;
    private SwingPlayerWidgets.ProgressBar progressBar;
    private final CardLayout timelineCards = new CardLayout();
    private final JPanel timelineControl = new JPanel(timelineCards);
    private final SwingPlayerWidgets.LoadingBar loadingBar = new SwingPlayerWidgets.LoadingBar();
    private JLabel playlistCountLabel;
    private SwingPlayerWidgets.LoopButton loopButton;
    private JList<PlaylistState.Entry> playlistList;
    private DefaultListModel<PlaylistState.Entry> playlistModel;
    private final PlaylistCellRenderer playlistRenderer = new PlaylistCellRenderer();
    private CardLayout playlistCardLayout;
    private JPanel playlistContentPanel;
    private SearchTextField playlistSearchField;
    private SoundSettingsDialog soundSettings;

    SwingPlayerView(
            Listener listener,
            int initialVolume,
            List<MidiOutput> outputs) {
        this.listener = listener;
        this.initialVolume = Math.max(0, Math.min(127, initialVolume));
        buildUi(outputs);
    }

    MidiOutput midiOutput() {
        return soundSettings.output();
    }

    void show() {
        frame.setVisible(true);
    }

    List<Path> chooseOpenPaths() {
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Open music files, game data, or folder");
        chooser.setFileSelectionMode(JFileChooser.FILES_AND_DIRECTORIES);
        chooser.setMultiSelectionEnabled(true);
        chooser.setFileFilter(new FileNameExtensionFilter(
                "MLD / MFi / MIDI / Game data", "mld", "mfi", "mid", "midi", "jar", "sp", "zip", "gz"));
        if (chooser.showOpenDialog(frame) != JFileChooser.APPROVE_OPTION) {
            return new ArrayList<Path>();
        }
        List<Path> paths = new ArrayList<Path>();
        File[] selectedFiles = chooser.getSelectedFiles();
        if (selectedFiles != null && selectedFiles.length > 0) {
            for (File file : selectedFiles) {
                if (file != null) {
                    paths.add(file.toPath().toAbsolutePath().normalize());
                }
            }
        } else if (chooser.getSelectedFile() != null) {
            paths.add(chooser.getSelectedFile().toPath().toAbsolutePath().normalize());
        }
        return paths;
    }

    void setPlaylistEntries(List<PlaylistState.Entry> entries) {
        // 背景解析常常只更新文字。保留原清單可讓 Shift 的選取起點不受影響。
        if (Collections.list(playlistModel.elements()).equals(entries)) return;
        Set<PlaylistState.Entry> selected = new HashSet<PlaylistState.Entry>(playlistList.getSelectedValuesList());
        playlistList.getSelectionModel().setValueIsAdjusting(true);
        try {
            playlistModel.clear();
            for (int index = 0; index < entries.size(); index++) {
                PlaylistState.Entry entry = entries.get(index);
                playlistModel.addElement(entry);
                if (selected.contains(entry)) playlistList.addSelectionInterval(index, index);
            }
        } finally {
            playlistList.getSelectionModel().setValueIsAdjusting(false);
        }
    }

    PlaylistState.Entry selectedPlaylistEntry() {
        int lead = playlistList.getLeadSelectionIndex();
        return playlistList.isSelectedIndex(lead) ? playlistModel.get(lead) : playlistList.getSelectedValue();
    }

    void followPlaybackEntry(PlaylistState.Entry entry) {
        if (playlistList.getSelectedIndices().length <= 1) selectPlaylistEntry(entry);
    }

    // 搜尋會改變列的位置，因此依曲目尋找並捲動到該列。
    void selectPlaylistEntry(PlaylistState.Entry entry) {
        if (entry == null) {
            playlistList.clearSelection();
            playlistList.repaint();
            return;
        }
        for (int i = 0; i < playlistModel.size(); i++) {
            if (playlistModel.get(i) == entry) {
                playlistList.setSelectedIndex(i);
                playlistList.ensureIndexIsVisible(i);
                playlistList.repaint();
                return;
            }
        }
        playlistList.clearSelection();
        playlistList.repaint();
    }

    void setActiveEntry(PlaylistState.Entry entry) {
        playlistRenderer.setActiveEntry(entry);
        playlistList.repaint();
    }

    void repaintPlaylist() {
        playlistList.repaint();
    }

    void setLoopMode(PlaylistState.LoopMode mode) {
        loopButton.setMode(mode);
    }

    void setLoading(boolean loading) {
        setTimelineLoading(loading);
        if (loading) {
            showTrackInfo("Loading…", "");
            showTime(0, 0);
        }
    }

    void setPlaybackPreparing() {
        progressBar.setPlaybackValue(0);
        showTime(0, totalSeconds);
        setTimelineLoading(true);
    }

    private void setTimelineLoading(boolean loading) {
        if (loading) progressBar.setSeekEnabled(false);
        loadingBar.setIndeterminate(loading);
        timelineCards.show(timelineControl, loading ? "loading" : "position");
        playButton.setEnabled(!loading);
    }

    void showTrack(PlaylistState.Entry entry) {
        ApplicationTrack track = entry == null ? null : entry.loadedTrack;
        // 清除上一首的迴圈標記，待新曲目準備完成後再顯示。
        setLoopMarkers(java.util.Collections.emptyList());
        showTrackInfo(track == null ? "No track loaded" : entry.displayTitle(), track == null ? "" : track.copyright);
        showTime(0, track == null ? 0 : track.durationMillis / 1000);
        progressBar.setPlaybackValue(0);
    }

    void showLoadFailure() {
        setLoopMarkers(java.util.Collections.emptyList());
        showTrackInfo("Failed to load", "");
        showTime(0, 0);
        progressBar.setPlaybackValue(0);
    }

    void setPlaybackStarted() {
        setTimelineLoading(false);
        progressBar.setPlaybackValue(0);
        progressBar.setSeekEnabled(true);
        playButton.setPlaying(true);
        playButton.setPaused(false);
    }

    void setPaused(boolean paused) {
        playButton.setPaused(paused);
    }

    void setPlaybackProgress(double fraction, long totalMicros) {
        progressBar.setPlaybackValue((int) Math.round(fraction * 1000.0));
        showTime((long) (fraction * totalMicros / 1_000_000), totalMicros / 1_000_000);
    }

    void setLoopMarkers(List<Double> markers) {
        progressBar.setLoopMarkers(markers);
    }

    private void showTrackInfo(String title, String copyright) {
        titleLabel.setText(title);
        titleLabel.setToolTipText(title);
        copyrightLabel.setText(copyright.isEmpty() ? "Unknown Artist" : copyright);
        copyrightLabel.setToolTipText(copyright.isEmpty() ? null : copyright);
    }

    private void showTime(long seconds, long total) {
        if (positionSeconds != seconds) {
            positionSeconds = seconds;
            positionLabel.setText(formatTime(seconds));
        }
        if (totalSeconds != total) {
            totalSeconds = total;
            durationLabel.setText(formatTime(total));
            // 左右時間欄保持等寬，避免時間位數增加時推動滑軌。
            Dimension timeSize = durationLabel.getUI().getPreferredSize(durationLabel);
            positionLabel.setPreferredSize(timeSize);
            durationLabel.setPreferredSize(timeSize);
        }
    }

    static String formatTime(long seconds) {
        if (seconds >= 3600) {
            return String.format("%d:%02d:%02d", seconds / 3600, seconds / 60 % 60, seconds % 60);
        }
        return String.format("%d:%02d", seconds / 60, seconds % 60);
    }

    private static String contentDescription(String content) {
        switch (content) {
            case "Melo": return "Melody";
            case "Samp": return "Samples";
            case "Mix": return "Melody + samples";
            default: return content;
        }
    }

    void setPlaybackStopped() {
        setTimelineLoading(false);
        progressBar.setSeekEnabled(false);
        playButton.setPlaying(false);
        playButton.setPaused(false);
        playlistList.repaint();
    }

    void setProgressValue(int value) {
        progressBar.setPlaybackValue(value);
        showTime(totalSeconds * value / 1000, totalSeconds);
    }

    void showPlaybackFailure() {
        progressBar.setPlaybackValue(0);
        showTrackInfo("Playback failed", "");
    }

    void showInformation(String message, String title) {
        JOptionPane.showMessageDialog(frame, message, title, JOptionPane.INFORMATION_MESSAGE);
    }

    void showError(String message, String title) {
        JOptionPane.showMessageDialog(frame, message, title, JOptionPane.ERROR_MESSAGE);
    }

    Path chooseExportDirectory() {
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Choose where to create Save");
        chooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
        chooser.setAcceptAllFileFilterUsed(false);
        return chooser.showDialog(frame, "Select folder") == JFileChooser.APPROVE_OPTION
                && chooser.getSelectedFile() != null ? chooser.getSelectedFile().toPath() : null;
    }

    void showDetails(String title, String details, int messageType) {
        JTextArea text = new JTextArea(details, 12, 46);
        text.setEditable(false);
        text.setLineWrap(true);
        text.setWrapStyleWord(true);
        text.setCaretPosition(0);
        JOptionPane.showMessageDialog(frame, new JScrollPane(text), title, messageType);
    }

    private void showTrackInformation(PlaylistState.Entry entry) {
        JDialog dialog = new JDialog(frame, "Info", true);
        dialog.setContentPane(trackInformationPanel(entry));
        dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        dialog.getRootPane().registerKeyboardAction(event -> dialog.dispose(),
                KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0), JComponent.WHEN_IN_FOCUSED_WINDOW);
        dialog.pack();
        dialog.setMinimumSize(dialog.getSize());
        dialog.setLocationRelativeTo(frame);
        dialog.setVisible(true);
    }

    private static JPanel trackInformationPanel(PlaylistState.Entry entry) {
        ApplicationTrack track = entry.loadedTrack;
        JPanel panel = new JPanel(new BorderLayout(0, 16));
        panel.setBorder(BorderFactory.createEmptyBorder(16, 18, 18, 18));

        JPanel heading = new JPanel(new BorderLayout(0, 3));
        Font font = UIManager.getFont("Label.font");
        heading.add(infoText(entry.displayTitle(), 32, font.deriveFont(Font.BOLD, font.getSize2D() + 4f)),
                BorderLayout.NORTH);
        String artist = track == null ? "Unknown Artist" : track.displayCopyright();
        heading.add(infoText(artist, 40, font), BorderLayout.CENTER);
        panel.add(heading, BorderLayout.NORTH);

        JPanel rows = new JPanel(new GridBagLayout());
        String content = contentDescription(entry.contentTag());
        addInfoRow(rows, "Version", track == null ? "Unknown" : track.versionDescription());
        addInfoRow(rows, "Content", content.isEmpty() ? "Unknown" : content);
        addInfoRow(rows, "Tracks", track == null ? "Unknown" : Integer.toString(track.trackCount));
        addInfoRow(rows, "Duration", track == null ? "Unknown" : formatTime(track.durationMillis / 1000));
        addInfoRow(rows, "Loop", track == null ? "Unknown" : track.loopDescription());
        addInfoRow(rows, "Formats", track == null ? "Unknown" : track.sampleFormatDescription());
        addInfoRow(rows, "Source", sourceField(entry.sourcePath.toString()), GridBagConstraints.LINE_START);
        if (track == null && entry.loadFailure != null) {
            String failure = entry.loadFailure.getMessage();
            addInfoRow(rows, "Status", failure == null || failure.trim().isEmpty() ? "Unable to load track"
                    : failure.replace(entry.inputPath.toString(), entry.sourcePath.toString()));
        }
        panel.add(rows, BorderLayout.CENTER);
        return panel;
    }

    private static void addInfoRow(JPanel rows, String caption, String value) {
        addInfoRow(rows, caption, infoText(value, 36, UIManager.getFont("Label.font")),
                GridBagConstraints.FIRST_LINE_START);
    }

    private static void addInfoRow(JPanel rows, String caption, JComponent value, int anchor) {
        GridBagConstraints cell = new GridBagConstraints();
        cell.gridx = 0;
        cell.gridy = rows.getComponentCount() / 2;
        cell.anchor = anchor;
        cell.insets = new Insets(cell.gridy == 0 ? 0 : 8, 0, 0, 16);
        rows.add(new JLabel(caption), cell);
        cell.gridx = 1;
        cell.weightx = 1.0;
        cell.fill = GridBagConstraints.HORIZONTAL;
        cell.insets.right = 0;
        rows.add(value, cell);
    }

    private static JPanel sourceField(String fullPath) {
        JLabel path = new JLabel();
        path.setToolTipText(fullPath);
        path.setPreferredSize(new Dimension(0, path.getFontMetrics(path.getFont()).getHeight()));
        path.addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(ComponentEvent event) {
                path.setText(shortenPath(fullPath, path.getFontMetrics(path.getFont()), path.getWidth()));
            }
        });

        SwingPlayerWidgets.CopyButton copy = new SwingPlayerWidgets.CopyButton();
        copy.addActionListener(event -> {
            try {
                Toolkit.getDefaultToolkit().getSystemClipboard().setContents(new StringSelection(fullPath), null);
                copy.showCopied();
            } catch (IllegalStateException e) {
                Toolkit.getDefaultToolkit().beep();
            }
        });
        JPanel field = new JPanel(new BorderLayout(6, 0));
        field.add(path, BorderLayout.CENTER);
        field.add(copy, BorderLayout.LINE_END);
        return field;
    }

    private static String shortenPath(String path, FontMetrics font, int width) {
        if (font.stringWidth(path) <= width) return path;
        String ellipsis = "……";
        if (font.stringWidth(ellipsis) > width) return "";

        // 按實際字寬找出能保留的最長前後段，避免切開由兩個字元單位組成的字。
        int low = 1;
        int high = path.codePointCount(0, path.length()) - 1;
        String display = ellipsis;
        while (low <= high) {
            int kept = (low + high) / 2;
            int prefixEnd = path.offsetByCodePoints(0, (kept + 1) / 2);
            int suffixStart = path.offsetByCodePoints(path.length(), -(kept / 2));
            String candidate = path.substring(0, prefixEnd) + ellipsis + path.substring(suffixStart);
            if (font.stringWidth(candidate) <= width) {
                display = candidate;
                low = kept + 1;
            } else {
                high = kept - 1;
            }
        }
        return display;
    }

    private static JTextArea infoText(String text, int columns, Font font) {
        JTextArea area = new JTextArea(text, 0, columns);
        area.setEditable(false);
        area.setOpaque(false);
        area.setFont(font);
        area.setBorder(BorderFactory.createEmptyBorder());
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        area.setSize(area.getPreferredSize().width, Short.MAX_VALUE);
        area.setCaretPosition(0);
        return area;
    }

    private void buildUi(List<MidiOutput> outputs) {
        frame = new JFrame("MLD Player");
        frame.setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        soundSettings = new SoundSettingsDialog(frame, outputs);
        frame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent event) {
                listener.onWindowClosing();
            }
        });

        JPanel root = new JPanel(new BorderLayout());
        root.setPreferredSize(new Dimension(680, 680));
        root.add(createTransport(), BorderLayout.SOUTH);
        root.add(createPlaylist(), BorderLayout.CENTER);
        root.setTransferHandler(playlistContentPanel.getTransferHandler());
        int shortcut = Toolkit.getDefaultToolkit().getMenuShortcutKeyMask();
        root.registerKeyboardAction(e -> {
            playlistSearchField.requestFocusInWindow();
            playlistSearchField.selectAll();
        }, KeyStroke.getKeyStroke(KeyEvent.VK_F, shortcut), JComponent.WHEN_IN_FOCUSED_WINDOW);
        root.registerKeyboardAction(e -> listener.onAddFilesRequested(),
                KeyStroke.getKeyStroke(KeyEvent.VK_O, shortcut), JComponent.WHEN_IN_FOCUSED_WINDOW);
        updatePlaylistChrome(0, 0);
        frame.setContentPane(root);
        frame.pack();
        frame.setMinimumSize(new Dimension(490, 390));
        frame.setLocationRelativeTo(null);
    }

    private JPanel createTransport() {
        JPanel deck = new JPanel(new BorderLayout(0, 14));
        deck.setBorder(new EmptyBorder(10, 22, 22, 22));
        JPanel transport = new JPanel(new BorderLayout(14, 0));
        transport.setOpaque(false);
        JPanel metadata = new JPanel(new GridBagLayout());
        metadata.setOpaque(false);
        // 上下各留一份間距，曲名與藝術家之間合計 6 px。
        JPanel lines = new JPanel(new BorderLayout(0, 3));
        lines.setOpaque(false);
        titleLabel = new JLabel();
        titleLabel.setFont(SwingPlayerWidgets.findFont(Font.BOLD, 22));
        copyrightLabel = new JLabel();
        copyrightLabel.setBorder(new EmptyBorder(0, 1, 0, 0));
        copyrightLabel.setFont(SwingPlayerWidgets.findFont(Font.PLAIN, 15));
        showTrackInfo("No track loaded", "");
        lines.add(titleLabel, BorderLayout.NORTH);
        lines.add(copyrightLabel, BorderLayout.SOUTH);
        GridBagConstraints textCell = new GridBagConstraints();
        textCell.fill = GridBagConstraints.HORIZONTAL;
        textCell.weightx = 1;
        metadata.add(lines, textCell);
        transport.add(metadata, BorderLayout.CENTER);

        playButton = new SwingPlayerWidgets.PlayButton(lines.getPreferredSize().height);
        playButton.setContentAreaFilled(false);
        playButton.addActionListener(e -> listener.onPlayRequested());
        JPanel playArea = new JPanel(new GridBagLayout());
        playArea.setOpaque(false);
        GridBagConstraints playCell = new GridBagConstraints();
        playCell.insets = new Insets(2, 0, -2, 0);
        playArea.add(playButton, playCell);
        transport.add(playArea, BorderLayout.WEST);

        JPanel controls = new JPanel();
        controls.setOpaque(false);
        controls.setLayout(new BoxLayout(controls, BoxLayout.X_AXIS));
        loopButton = new SwingPlayerWidgets.LoopButton();
        loopButton.setContentAreaFilled(false);
        loopButton.setBorderPainted(false);
        loopButton.addActionListener(e -> listener.onLoopModeToggleRequested());
        controls.add(loopButton);
        controls.add(Box.createHorizontalStrut(8));
        final SwingPlayerWidgets.VolumeIcon volumeIcon = new SwingPlayerWidgets.VolumeIcon(initialVolume);
        controls.add(volumeIcon);
        controls.add(Box.createHorizontalStrut(8));
        final JSlider volumeSlider = new JSlider(0, 127, initialVolume);
        volumeSlider.setUI(new SwingPlayerWidgets.MinimalSliderUI(volumeSlider));
        volumeSlider.setOpaque(false);
        volumeSlider.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        Dimension volumeSize = new Dimension(92, 24);
        volumeSlider.setPreferredSize(volumeSize);
        volumeSlider.setMaximumSize(volumeSize);
        volumeSlider.getAccessibleContext().setAccessibleName("Master volume");
        volumeSlider.addChangeListener(e -> {
            int value = volumeSlider.getValue();
            listener.onMasterVolumeChanged(value);
            volumeIcon.setVolume(value);
            volumeSlider.setToolTipText("Master volume " + Math.round(value * 100f / 127f) + "%");
        });
        volumeSlider.setToolTipText("Master volume "
                + Math.round(initialVolume * 100f / 127f) + "%");
        controls.add(volumeSlider);
        transport.add(controls, BorderLayout.EAST);
        deck.add(transport, BorderLayout.CENTER);

        JPanel timeline = new JPanel(new BorderLayout(8, 0));
        timeline.setOpaque(false);
        positionLabel = timeLabel("Position", SwingConstants.LEFT);
        durationLabel = timeLabel("Duration", SwingConstants.RIGHT);
        progressBar = new SwingPlayerWidgets.ProgressBar(
                listener::onSeekDragStarted,
                fraction -> showTime((long) (totalSeconds * fraction), totalSeconds),
                listener::onSeekRequested);
        // 原生載入動畫和滑軌共用同一行，置中顯示。
        JPanel loadingTrack = new JPanel(new GridBagLayout());
        loadingTrack.setOpaque(false);
        GridBagConstraints loadingCell = new GridBagConstraints();
        loadingCell.weightx = 1;
        loadingCell.fill = GridBagConstraints.HORIZONTAL;
        loadingCell.insets = new Insets(0, 8, 0, 8);
        loadingTrack.add(loadingBar, loadingCell);
        timelineControl.add(progressBar, "position");
        timelineControl.add(loadingTrack, "loading");
        timeline.add(positionLabel, BorderLayout.WEST);
        timeline.add(timelineControl, BorderLayout.CENTER);
        timeline.add(durationLabel, BorderLayout.EAST);
        deck.add(timeline, BorderLayout.SOUTH);
        showTime(0, 0);
        return deck;
    }

    private static JLabel timeLabel(String name, int alignment) {
        JLabel label = new JLabel("", alignment);
        label.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 14));
        // 時間文字上移 1 px，與滑軌對齊。
        label.setBorder(new EmptyBorder(-1, 0, 3, 0));
        label.getAccessibleContext().setAccessibleName(name);
        return label;
    }

    private JPanel createPlaylist() {
        JPanel playlistPanel = new JPanel(new BorderLayout(0, 12));
        playlistPanel.setBorder(new EmptyBorder(20, 20, 14, 20));
        JPanel header = new JPanel(new BorderLayout(0, 12));
        JPanel heading = new JPanel(new BorderLayout());
        FlowLayout captionLayout = new FlowLayout(FlowLayout.LEADING, 0, 0);
        captionLayout.setAlignOnBaseline(true);
        JPanel caption = new JPanel(captionLayout);
        JLabel headerTitle = new JLabel("Playlist");
        headerTitle.setFont(SwingPlayerWidgets.findFont(Font.BOLD, 24));
        caption.add(headerTitle);
        playlistCountLabel = new JLabel();
        playlistCountLabel.setBorder(new EmptyBorder(0, 10, 0, 0));
        playlistCountLabel.setForeground(MUTED);
        caption.add(playlistCountLabel);
        heading.add(caption, BorderLayout.WEST);
        JPanel tools = new JPanel(new FlowLayout(FlowLayout.TRAILING, 4, 0));
        SwingPlayerWidgets.ToneLibraryButton toneButton = new SwingPlayerWidgets.ToneLibraryButton();
        toneButton.addActionListener(event -> {
            soundSettings.open();
            listener.onMidiOutputSelected(soundSettings.output());
        });
        tools.add(toneButton);

        SwingPlayerWidgets.ConvertButton convertButton = new SwingPlayerWidgets.ConvertButton();
        convertButton.addActionListener(event -> new ConversionDialog(frame).setVisible(true));
        tools.add(convertButton);
        heading.add(tools, BorderLayout.EAST);
        header.add(heading, BorderLayout.NORTH);

        JPanel filter = new JPanel(new BorderLayout(10, 0));
        playlistSearchField = new SearchTextField();
        playlistSearchField.getAccessibleContext().setAccessibleName("Search playlist");
        playlistSearchField.setPreferredSize(new Dimension(180, 34));
        playlistSearchField.setToolTipText("Search playlist");
        playlistSearchField.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent event) {
                handleSearchFieldChanged();
            }

            @Override
            public void removeUpdate(DocumentEvent event) {
                handleSearchFieldChanged();
            }

            @Override
            public void changedUpdate(DocumentEvent event) {
                handleSearchFieldChanged();
            }
        });
        filter.add(playlistSearchField, BorderLayout.CENTER);
        JButton add = new JButton("Add");
        add.addActionListener(e -> listener.onAddFilesRequested());
        filter.add(add, BorderLayout.EAST);
        header.add(filter, BorderLayout.SOUTH);

        playlistModel = new DefaultListModel<PlaylistState.Entry>();
        playlistList = new JList<PlaylistState.Entry>(playlistModel) {
            private static final long serialVersionUID = 1L;

            @Override
            public boolean getScrollableTracksViewportWidth() {
                return true;
            }
        };
        playlistList.setToolTipText("");
        playlistList.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
        playlistList.setAutoscrolls(true);
        playlistList.getAccessibleContext().setAccessibleName("Playlist");
        playlistList.registerKeyboardAction(e -> listener.onPlaylistEntryActivated(selectedPlaylistEntry()),
                KeyStroke.getKeyStroke(KeyEvent.VK_ENTER, 0), JComponent.WHEN_FOCUSED);
        playlistList.registerKeyboardAction(e -> listener.onPlaylistDeleteRequested(playlistList.getSelectedValuesList()),
                KeyStroke.getKeyStroke(KeyEvent.VK_DELETE, 0), JComponent.WHEN_FOCUSED);
        playlistList.setFixedCellHeight(48);
        playlistList.setBackground(SURFACE);
        playlistList.setBorder(BorderFactory.createEmptyBorder(4, 0, 4, 0));
        playlistList.setCellRenderer(playlistRenderer);
        MouseAdapter playlistMouse = new MouseAdapter() {
            private PlaylistState.Entry dragStart;

            @Override
            public void mousePressed(MouseEvent event) {
                int index = playlistIndexAt(event.getPoint());
                dragStart = index >= 0 && isPlainClick(event) ? playlistModel.get(index) : null;
                showPlaylistMenu(event, index);
            }

            @Override
            public void mouseReleased(MouseEvent event) {
                dragStart = null;
                showPlaylistMenu(event, playlistIndexAt(event.getPoint()));
            }

            @Override
            public void mouseDragged(MouseEvent event) {
                if (dragStart == null) return;
                int first = playlistModel.indexOf(dragStart);
                int last = playlistList.locationToIndex(event.getPoint());
                if (first >= 0 && last >= 0) {
                    playlistList.setSelectionInterval(first, last);
                    playlistList.ensureIndexIsVisible(last);
                }
            }

            @Override
            public void mouseClicked(MouseEvent event) {
                if (event.getClickCount() == 2 && isPlainClick(event)) {
                    int index = playlistIndexAt(event.getPoint());
                    if (index >= 0) listener.onPlaylistEntryActivated(playlistModel.get(index));
                }
            }
        };
        playlistList.addMouseListener(playlistMouse);
        playlistList.addMouseMotionListener(playlistMouse);

        TransferHandler transferHandler = new PlaylistTransferHandler();
        playlistList.setTransferHandler(transferHandler);
        JScrollPane scrollPane = new JScrollPane(playlistList);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        scrollPane.getViewport().setBackground(SURFACE);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scrollPane.setTransferHandler(transferHandler);

        JLabel drop = new JLabel("Drop files here", JLabel.CENTER);
        drop.setFont(drop.getFont().deriveFont(drop.getFont().getSize2D() + 2f));
        drop.setForeground(MUTED);
        drop.setTransferHandler(transferHandler);
        playlistCardLayout = new CardLayout();
        playlistContentPanel = new JPanel(playlistCardLayout);
        playlistContentPanel.setBackground(SURFACE);
        playlistContentPanel.setBorder(SwingPlayerWidgets.listBorder());
        playlistContentPanel.add(drop, "empty");
        JLabel noMatches = new JLabel("No matching tracks", JLabel.CENTER);
        noMatches.setForeground(MUTED);
        playlistContentPanel.add(noMatches, "noMatches");
        playlistContentPanel.add(scrollPane, "list");
        playlistContentPanel.setTransferHandler(transferHandler);

        playlistPanel.setTransferHandler(transferHandler);
        playlistPanel.add(header, BorderLayout.NORTH);
        playlistPanel.add(playlistContentPanel, BorderLayout.CENTER);
        return playlistPanel;
    }

    private int playlistIndexAt(Point point) {
        int index = playlistList.locationToIndex(point);
        Rectangle row = index < 0 ? null : playlistList.getCellBounds(index, index);
        return row != null && row.contains(point) ? index : -1;
    }

    private static boolean isPlainClick(MouseEvent event) {
        return SwingUtilities.isLeftMouseButton(event)
                && !event.isControlDown() && !event.isShiftDown() && !event.isMetaDown();
    }

    private void showPlaylistMenu(MouseEvent event, int index) {
        if (!event.isPopupTrigger() || index < 0) return;
        playlistList.requestFocusInWindow();
        if (!playlistList.isSelectedIndex(index)) playlistList.setSelectedIndex(index);
        List<PlaylistState.Entry> selected = playlistList.getSelectedValuesList();
        ConversionDialog.PlaylistMode mode = ConversionDialog.PlaylistMode.forSelection(selected);
        JPopupMenu menu = new JPopupMenu();

        JMenuItem export = addPlaylistMenuItem(menu, "Save");
        export.addActionListener(e -> listener.onPlaylistExportRequested(selected));

        JMenuItem convert = addPlaylistMenuItem(menu, "Convert");
        convert.setEnabled(mode != null);
        convert.addActionListener(e -> {
            ConversionDialog dialog = new ConversionDialog(frame);
            dialog.addPlaylistInputs(selected, mode);
            dialog.setVisible(true);
        });

        JMenuItem delete = addPlaylistMenuItem(menu, "Delete");
        delete.addActionListener(e -> listener.onPlaylistDeleteRequested(selected));

        JMenuItem info = addPlaylistMenuItem(menu, "Info");
        PlaylistState.Entry entry = selected.size() == 1 ? selected.get(0) : null;
        info.setEnabled(entry != null && (entry.loadedTrack != null || entry.loadFailure != null));
        info.addActionListener(e -> showTrackInformation(entry));
        menu.show(playlistList, event.getX(), event.getY());
    }

    private static JMenuItem addPlaylistMenuItem(JPopupMenu menu, String title) {
        JMenuItem item = menu.add(title);
        Font font = item.getFont();
        item.setFont(font.deriveFont(font.getSize2D() + 1f));
        Dimension size = item.getPreferredSize();
        item.setPreferredSize(new Dimension(size.width + 18, size.height + 6));
        return item;
    }

    void updatePlaylistChrome(int visibleCount, int totalCount) {
        playlistCountLabel.setText(visibleCount == totalCount
                ? totalCount + (totalCount == 1 ? " track" : " tracks")
                : visibleCount + " / " + totalCount);
        String card = totalCount == 0 ? "empty" : visibleCount == 0 ? "noMatches" : "list";
        playlistCardLayout.show(playlistContentPanel, card);
    }

    private void handleSearchFieldChanged() {
        listener.onPlaylistSearchChanged(playlistSearchField.getText());
    }

    private static final class SearchTextField extends JTextField {
        private static final long serialVersionUID = 1L;
        private static final int CLEAR_REGION_WIDTH = 26;

        SearchTextField() {
            registerKeyboardAction(e -> setText(""), KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0),
                    JComponent.WHEN_FOCUSED);
            addMouseListener(new MouseAdapter() {
                @Override
                public void mouseClicked(MouseEvent event) {
                    if (hasClearIcon() && event.getX() >= getWidth() - CLEAR_REGION_WIDTH) {
                        setText("");
                        requestFocusInWindow();
                    }
                }

                @Override
                public void mouseExited(MouseEvent event) {
                    setCursor(Cursor.getPredefinedCursor(Cursor.TEXT_CURSOR));
                }
            });
            addMouseMotionListener(new MouseMotionAdapter() {
                @Override
                public void mouseMoved(MouseEvent event) {
                    setCursor(Cursor.getPredefinedCursor(
                            hasClearIcon() && event.getX() >= getWidth() - CLEAR_REGION_WIDTH
                                    ? Cursor.HAND_CURSOR
                                    : Cursor.TEXT_CURSOR));
                }
            });
        }

        @Override
        public Insets getInsets() {
            Insets insets = super.getInsets();
            return new Insets(insets.top, insets.left + 26, insets.bottom, insets.right + CLEAR_REGION_WIDTH);
        }

        @Override
        protected void paintComponent(Graphics graphics) {
            super.paintComponent(graphics);
            Graphics2D g2d = (Graphics2D) graphics.create();
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            Color color = getForeground();
            g2d.setColor(new Color(color.getRed(), color.getGreen(), color.getBlue(), 150));
            g2d.setStroke(new BasicStroke(1.6f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            int y = getHeight() / 2;
            int x = super.getInsets().left + 6;
            g2d.drawOval(x, y - 6, 9, 9);
            g2d.drawLine(x + 8, y + 2, x + 13, y + 7);
            if (!hasClearIcon()) {
                if (getText().isEmpty()) {
                    g2d.setFont(getFont());
                    g2d.drawString("Search playlist", getInsets().left, getBaseline(getWidth(), getHeight()));
                }
                g2d.dispose();
                return;
            }
            int centerX = getWidth() - 13;
            int centerY = getHeight() / 2;
            int radius = 4;
            g2d.drawLine(centerX - radius, centerY - radius, centerX + radius, centerY + radius);
            g2d.drawLine(centerX + radius, centerY - radius, centerX - radius, centerY + radius);
            g2d.dispose();
        }

        private boolean hasClearIcon() {
            return isEnabled() && getDocument() != null && getDocument().getLength() > 0;
        }
    }

    private final class PlaylistTransferHandler extends TransferHandler {
        private static final long serialVersionUID = 1L;

        @Override
        public boolean canImport(TransferSupport support) {
            return support.isDataFlavorSupported(DataFlavor.javaFileListFlavor);
        }

        @Override
        public boolean importData(TransferSupport support) {
            if (!canImport(support)) {
                return false;
            }
            try {
                listener.onFilesDropped(extractDroppedPaths(support.getTransferable()));
                return true;
            } catch (Exception e) {
                return false;
            }
        }
    }

    private static List<Path> extractDroppedPaths(Transferable transferable) throws Exception {
        List<Path> paths = new ArrayList<Path>();
        if (transferable == null || !transferable.isDataFlavorSupported(DataFlavor.javaFileListFlavor)) {
            return paths;
        }
        @SuppressWarnings("unchecked")
        List<File> files = (List<File>) transferable.getTransferData(DataFlavor.javaFileListFlavor);
        for (File file : files) {
            if (file != null) {
                paths.add(file.toPath().toAbsolutePath().normalize());
            }
        }
        return paths;
    }

    /** 共用列元件顯示曲目資料，每次繪製時更新內容，避免沿用上一列的資料。 */
    static final class PlaylistCellRenderer implements ListCellRenderer<PlaylistState.Entry> {
        private final JPanel panel = new JPanel(new BorderLayout(10, 0));
        private final JLabel title = new JLabel();
        private final JLabel duration = new JLabel();
        private final Font normalFont = SwingPlayerWidgets.findFont(Font.PLAIN, 18);
        private final JLabel versionTag = createVersionTag();
        private final Font activeFont = normalFont.deriveFont(Font.BOLD);
        private PlaylistState.Entry activeEntry;

        PlaylistCellRenderer() {
            JPanel details = new JPanel();
            details.setLayout(new BoxLayout(details, BoxLayout.X_AXIS));
            details.setOpaque(false);
            panel.setBorder(new EmptyBorder(0, 14, 0, 4));
            duration.setFont(SwingPlayerWidgets.findFont(Font.PLAIN, 13));
            duration.setHorizontalAlignment(SwingConstants.RIGHT);
            int timeWidth = duration.getFontMetrics(duration.getFont()).stringWidth("00:00:00");
            duration.setPreferredSize(new Dimension(timeWidth, duration.getFontMetrics(duration.getFont()).getHeight()));
            details.add(versionTag);
            details.add(Box.createHorizontalStrut(24));
            details.add(duration);
            panel.add(title, BorderLayout.CENTER);
            panel.add(details, BorderLayout.EAST);
        }

        void setActiveEntry(PlaylistState.Entry entry) {
            activeEntry = entry;
        }

        private JLabel createVersionTag() {
            // 按最寬的標籤預留空間，切換邊框或顯示 Broken 時都維持對齊。
            JLabel label = new JLabel("", SwingConstants.CENTER);
            label.setFont(normalFont.deriveFont(15f));
            label.setBorder(new EmptyBorder(2, 6, 2, 6));
            Dimension size = new Dimension();
            for (String value : new String[] {"MFi1", "MFi2", "MFi3", "MFi4", "MFi5", "MIDI", "Broken"}) {
                label.setText(value);
                Dimension preferred = label.getPreferredSize();
                size.width = Math.max(size.width, preferred.width);
                size.height = Math.max(size.height, preferred.height);
            }
            label.setText("");
            label.setBorder(null);
            label.setMinimumSize(size);
            label.setPreferredSize(size);
            label.setMaximumSize(size);
            return label;
        }

        private void showVersionTag(String version, String content, Color ink, Color background) {
            // 旋律用底色，取樣用外框，混合則兩者都有。顏色跟隨清單外觀和選取狀態。
            String text = "Broken".equals(content) ? content : version;
            boolean visible = !text.isEmpty();
            boolean outlined = "Samp".equals(content) || "Mix".equals(content);
            versionTag.setText(text);
            versionTag.setBorder(visible && outlined ? BorderFactory.createLineBorder(ink) : null);
            versionTag.setOpaque(visible && !"Samp".equals(content));
            versionTag.setForeground(ink);
            versionTag.setBackground(SwingPlayerWidgets.mix(background, ink, 0.2f));
        }

        @Override
        public java.awt.Component getListCellRendererComponent(
                JList<? extends PlaylistState.Entry> list,
                PlaylistState.Entry value,
                int index,
                boolean isSelected,
                boolean cellHasFocus) {
            String display = value.displayTitle();
            String content = value.contentTag();
            if (value.metadataLoading && value.loadedTrack == null) {
                display += "  (loading...)";
            } else if (value.loadFailure != null && content.isEmpty()) {
                display += "  (failed)";
            }
            title.setText(display);
            duration.setText(value.durationText == null ? "--:--" : value.durationText);
            panel.setBackground(isSelected ? list.getSelectionBackground() : list.getBackground());
            String description = contentDescription(content);
            panel.setToolTipText(display + (description.isEmpty() ? "" : "  ·  " + description));
            title.setFont(value == activeEntry ? activeFont : normalFont);
            title.setForeground(isSelected ? list.getSelectionForeground() : list.getForeground());
            Color detail = isSelected ? list.getSelectionForeground() : MUTED;
            ApplicationTrack track = value.loadedTrack;
            showVersionTag(track == null ? "" : track.versionTag, content, title.getForeground(), panel.getBackground());
            duration.setForeground(detail);
            panel.setOpaque(true);
            return panel;
        }
    }

}
