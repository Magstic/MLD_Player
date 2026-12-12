package main;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.UnsupportedFlavorException;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.function.Function;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.DefaultComboBoxModel;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JDialog;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTextArea;
import javax.swing.KeyStroke;
import javax.swing.ListCellRenderer;
import javax.swing.SwingWorker;
import javax.swing.ToolTipManager;
import javax.swing.TransferHandler;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.plaf.basic.ComboPopup;

import export.ExportService;
import export.MelodyMldTarget;
import export.MfiVersion;
import export.SampledMldTarget;

final class ConversionDialog extends JDialog {
    private static final long serialVersionUID = 1L;

    private final JComboBox<Format> source = new JComboBox<Format>(new Format[] {Format.MLD, Format.MIDI});
    private final JComboBox<Format> target = new JComboBox<Format>(new Format[] {Format.MLD, Format.MIDI});
    private final JComboBox<MfiVersion> version = new JComboBox<MfiVersion>(MfiVersion.values());
    private final JComboBox<MelodyMldTarget> handset = new JComboBox<MelodyMldTarget>();
    private final JPanel versionField = field("MFi version", version);
    private final JPanel handsetField = field("Handset", handset);
    // 依頁面和來源格式保存待轉檔案，切換後仍可恢復先前的清單。
    private final DefaultListModel<Path> mldFiles = new DefaultListModel<Path>();
    private final DefaultListModel<Path> midiFiles = new DefaultListModel<Path>();
    private final DefaultListModel<Path> sampledFiles = new DefaultListModel<Path>();
    private final DefaultListModel<Path> wavFiles = new DefaultListModel<Path>();
    private final SampleOptions sampleOptions = new SampleOptions();
    private final Map<Path, String> playlistTitles = new HashMap<Path, String>();
    private final SwingPlayerWidgets.PathList fileList = new SwingPlayerWidgets.PathList(mldFiles,
            path -> playlistTitles.getOrDefault(path, path.getFileName().toString()));
    private final JLabel dropHint = new JLabel("", JLabel.CENTER);
    private final JScrollPane filePane = new JScrollPane(fileList);
    private final JTabbedPane tabs = new JTabbedPane();
    private final JButton add = new JButton("Add");
    private final JButton remove = new JButton("Remove");
    private final JButton convert = new JButton("Conv");
    private boolean busy;

    ConversionDialog(JFrame owner) {
        super(owner, "Converter", true);
        target.setSelectedItem(Format.MIDI);
        version.setSelectedItem(MfiVersion.MFI_3_0);
        version.addActionListener(event -> updateHandsets());
        handset.addActionListener(event -> updateHandsetTooltip());
        updateHandsets();
        installRowTooltips(handset, profile -> handsetTooltip(profile.modelNames()));
        source.addActionListener(event -> syncFormats(source, target));
        target.addActionListener(event -> syncFormats(target, source));
        sampleOptions.input.addActionListener(event -> refreshActions());
        fileList.addListSelectionListener(event -> refreshActions());
        add.addActionListener(event -> chooseInputs());
        remove.addActionListener(event -> {
            fileList.removeSelectedPaths(files());
            refreshActions();
        });
        fileList.bindDeleteKey(remove);
        convert.addActionListener(event -> chooseOutput());

        addTab("Melody", createMelodyTab());
        addTab("Samples", sampleOptions);
        JPanel fileActions = new JPanel(new FlowLayout(FlowLayout.LEADING, 0, 0));
        fileActions.add(add);
        fileActions.add(Box.createHorizontalStrut(6));
        fileActions.add(remove);
        JPanel footer = new JPanel(new BorderLayout());
        footer.add(fileActions, BorderLayout.LINE_START);
        footer.add(convert, BorderLayout.LINE_END);
        tabs.addChangeListener(event -> {
            JPanel selected = (JPanel) tabs.getSelectedComponent();
            selected.add(filePane, BorderLayout.CENTER);
            refreshActions();
        });
        JPanel content = new JPanel(new BorderLayout(0, 14));
        content.setBorder(BorderFactory.createEmptyBorder(18, 18, 16, 18));
        content.add(tabs, BorderLayout.CENTER);
        content.add(footer, BorderLayout.SOUTH);
        setContentPane(content);
        content.registerKeyboardAction(e -> {
            if (!busy) dispose();
        }, KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0), JComponent.WHEN_IN_FOCUSED_WINDOW);
        getRootPane().setDefaultButton(convert);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        refreshActions();
        pack();
        setMinimumSize(getSize());
        setLocationRelativeTo(owner);
    }

    private void addTab(String title, JPanel content) {
        tabs.addTab(title, content);
        JLabel label = new JLabel(title);
        label.setFont(tabs.getFont());
        label.setBorder(BorderFactory.createEmptyBorder(0, 3, 0, 3));
        tabs.setTabComponentAt(tabs.getTabCount() - 1, label);
    }

    enum PlaylistMode {
        MELODY, SAMPLES, MIDI;

        static PlaylistMode forSelection(List<PlaylistState.Entry> entries) {
            if (entries.isEmpty()) return null;
            ApplicationTrack first = entries.get(0).loadedTrack;
            if (first == null) return null;
            if (first.isStandardMidi()) {
                for (PlaylistState.Entry entry : entries) {
                    if (entry.loadedTrack == null || !entry.loadedTrack.canConvertToMld()) return null;
                }
                return MIDI;
            }
            if (entries.size() == 1) {
                if (first.hasMidi()) return MELODY;
                return "Samp".equals(first.contentTag) && first.renderableAudio ? SAMPLES : null;
            }
            boolean melody = false;
            boolean samples = false;
            boolean mix = false;
            for (PlaylistState.Entry entry : entries) {
                ApplicationTrack track = entry.loadedTrack;
                if (track == null || track.isStandardMidi()) return null;
                switch (track.contentTag) {
                    case "Melo":
                        if (!track.hasMidi()) return null;
                        melody = true;
                        break;
                    case "Samp":
                        if (!track.renderableAudio) return null;
                        samples = true;
                        break;
                    case "Mix":
                        if (!track.hasMidi()) return null;
                        mix = true;
                        break;
                    default:
                        return null;
                }
            }
            if (samples) return melody || mix ? null : SAMPLES;
            return melody ? MELODY : null;
        }
    }

    void addPlaylistInputs(List<PlaylistState.Entry> entries, PlaylistMode mode) {
        DefaultListModel<Path> inputs = mode == PlaylistMode.SAMPLES ? sampledFiles
                : mode == PlaylistMode.MIDI ? midiFiles : mldFiles;
        for (PlaylistState.Entry entry : entries) {
            playlistTitles.put(entry.inputPath, entry.displayTitle());
            inputs.addElement(entry.inputPath);
        }
        if (mode == PlaylistMode.SAMPLES) tabs.setSelectedComponent(sampleOptions);
        if (mode == PlaylistMode.MIDI) source.setSelectedItem(Format.MIDI);
        refreshActions();
    }

    private JPanel createMelodyTab() {
        JPanel formats = settingsGrid();
        addSettingsRow(formats, 0, field("From", source), field("To", target), versionField);
        GridBagConstraints handsetCell = new GridBagConstraints();
        handsetCell.gridx = 0;
        handsetCell.gridy = 1;
        handsetCell.gridwidth = 3;
        handsetCell.fill = GridBagConstraints.HORIZONTAL;
        handsetCell.insets = new Insets(10, 0, 0, 0);
        formats.add(handsetField, handsetCell);

        fileList.getAccessibleContext().setAccessibleName("Conversion files");
        filePane.setBorder(SwingPlayerWidgets.listBorder());
        dropHint.setOpaque(true);
        dropHint.setBackground(fileList.getBackground());
        dropHint.setForeground(SwingPlayerWidgets.mix(fileList.getForeground(), fileList.getBackground(), 0.3f));
        DropFiles transfer = new DropFiles();
        dropHint.setTransferHandler(transfer);
        fileList.setTransferHandler(transfer);
        filePane.setTransferHandler(transfer);
        filePane.setPreferredSize(new Dimension(490, 192));
        filePane.setViewportView(dropHint);

        JPanel melody = new JPanel();
        layoutTab(melody, formats);
        melody.add(filePane, BorderLayout.CENTER);
        return melody;
    }

    private static void layoutTab(JPanel tab, JPanel settings) {
        tab.setLayout(new BorderLayout(0, 16));
        tab.setBorder(BorderFactory.createEmptyBorder(14, 14, 14, 14));
        tab.add(settings, BorderLayout.NORTH);
    }

    // 兩個頁籤共用欄寬，切換時選單位置保持一致。
    private static JPanel settingsGrid() {
        GridBagLayout layout = new GridBagLayout();
        layout.columnWidths = new int[] {104, 104, 224};
        layout.columnWeights = new double[] {1, 1, 1.5};
        return new JPanel(layout);
    }

    private static void addSettingsRow(JPanel grid, int row, JPanel... fields) {
        GridBagConstraints cell = new GridBagConstraints();
        cell.gridy = row;
        cell.fill = GridBagConstraints.HORIZONTAL;
        for (int column = 0; column < fields.length; column++) {
            cell.gridx = column;
            cell.insets = new Insets(row == 0 ? 0 : 10, 0, 0, column == fields.length - 1 ? 0 : 12);
            grid.add(fields[column], cell);
        }
    }

    private static JPanel field(String text, JComboBox<?> combo) {
        JLabel label = new JLabel(text);
        label.setLabelFor(combo);
        label.setFont(label.getFont().deriveFont(Font.BOLD));
        JPanel field = new JPanel(new BorderLayout(0, 4)) {
            private static final long serialVersionUID = 1L;

            @Override
            public Dimension getPreferredSize() {
                return new Dimension(0, super.getPreferredSize().height);
            }

            @Override
            public Dimension getMinimumSize() {
                return new Dimension(0, super.getMinimumSize().height);
            }
        };
        field.add(label, BorderLayout.NORTH);
        field.add(combo, BorderLayout.CENTER);
        return field;
    }

    private Format inputFormat() {
        return (Format) (samplesSelected() ? sampleOptions.input : source).getSelectedItem();
    }

    private DefaultListModel<Path> files() {
        if (samplesSelected()) return sampleOptions.readsWav() ? wavFiles : sampledFiles;
        return inputFormat() == Format.MLD ? mldFiles : midiFiles;
    }

    private boolean samplesSelected() {
        return tabs.getSelectedComponent() == sampleOptions;
    }

    private void syncFormats(JComboBox<Format> changed, JComboBox<Format> paired) {
        Format opposite = changed.getSelectedItem() == Format.MLD ? Format.MIDI : Format.MLD;
        if (paired.getSelectedItem() != opposite) {
            paired.setSelectedItem(opposite);
        }
        refreshActions();
    }

    private void refreshActions() {
        boolean toMld = source.getSelectedItem() == Format.MIDI;
        versionField.setVisible(toMld);
        handsetField.setVisible(toMld);
        if (fileList.getModel() != files()) fileList.setModel(files());
        dropHint.setText("Drop " + inputFormat() + " files here");
        Component viewport = files().isEmpty() ? dropHint : fileList;
        if (filePane.getViewport().getView() != viewport) {
            filePane.setViewportView(viewport);
        }
        source.setEnabled(!busy);
        target.setEnabled(!busy);
        version.setEnabled(!busy);
        handset.setEnabled(!busy);
        sampleOptions.setEnabled(!busy);
        tabs.setEnabled(!busy);
        for (int tab = 0; tab < tabs.getTabCount(); tab++) {
            tabs.getTabComponentAt(tab).setEnabled(!busy);
        }
        fileList.setEnabled(!busy);
        add.setEnabled(!busy);
        remove.setEnabled(!busy && !fileList.isSelectionEmpty());
        convert.setEnabled(!busy && !files().isEmpty());
        convert.setText(busy ? "Converting…" : "Conv");
    }

    private void chooseInputs() {
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Add " + inputFormat() + " files");
        chooser.setMultiSelectionEnabled(true);
        chooser.setAcceptAllFileFilterUsed(false);
        chooser.setFileFilter(inputFormat().filter);
        if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            addInputs(Arrays.asList(chooser.getSelectedFiles()));
        }
    }

    private boolean addInputs(List<?> candidates) {
        boolean accepted = false;
        for (Object candidate : candidates) {
            if (candidate instanceof File) {
                File file = (File) candidate;
                if (file.isFile() && inputFormat().filter.accept(file)) {
                    Path path = file.toPath().toAbsolutePath().normalize();
                    if (!files().contains(path)) {
                        files().addElement(path);
                    }
                    accepted = true;
                }
            }
        }
        refreshActions();
        if (!accepted) {
            JOptionPane.showMessageDialog(this, "Choose " + inputFormat().filter.getDescription() + ".",
                    "No matching files", JOptionPane.WARNING_MESSAGE);
        }
        return accepted;
    }

    private void chooseOutput() {
        JFileChooser chooser = new JFileChooser(files().firstElement().toFile().getParentFile());
        chooser.setDialogTitle("Choose where to create Conv");
        chooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
        chooser.setAcceptAllFileFilterUsed(false);
        if (chooser.showDialog(this, "Select folder") == JFileChooser.APPROVE_OPTION
                && chooser.getSelectedFile() != null) {
            convert(chooser.getSelectedFile().toPath());
        }
    }

    // 只列出所選版本可以寫出的機種，機種組的完整名稱可從選單提示查看。
    private void updateHandsets() {
        MfiVersion selection = (MfiVersion) version.getSelectedItem();
        handset.setModel(new DefaultComboBoxModel<MelodyMldTarget>(MelodyMldTarget.forVersion(selection)));
        updateHandsetTooltip();
    }

    private void updateHandsetTooltip() {
        MelodyMldTarget profile = (MelodyMldTarget) handset.getSelectedItem();
        handset.setToolTipText(profile == null ? null : handsetTooltip(profile.modelNames()));
    }

    // 沿用系統繪製的選單。游標停在哪一列，就從該列取得完整的機種名稱。
    private static <T> void installRowTooltips(JComboBox<T> combo, Function<T, String> tooltip) {
        Object popup = combo.getUI().getAccessibleChild(combo, 0);
        if (!(popup instanceof ComboPopup)) return;

        ListCellRenderer<? super T> renderer = combo.getRenderer();
        combo.setRenderer((list, value, index, selected, focused) -> {
            Component cell = renderer.getListCellRendererComponent(list, value, index, selected, focused);
            if (cell instanceof JComponent) {
                ((JComponent) cell).setToolTipText(index >= 0 && value != null ? tooltip.apply(value) : null);
            }
            return cell;
        });
        ToolTipManager.sharedInstance().registerComponent(((ComboPopup) popup).getList());
    }

    // 每行最多三部機種，讓原生提示依實際行數決定高度。
    private static String handsetTooltip(List<String> models) {
        return models.size() == 1 ? models.get(0) : handsetTooltip(models, "");
    }

    private static String handsetTooltip(List<String> models, String format) {
        StringBuilder tooltip = new StringBuilder("<html>");
        if (!format.isEmpty()) tooltip.append(format).append("<br>");
        for (int index = 0; index < models.size(); index++) {
            if (index != 0) tooltip.append(index % 3 == 0 ? "<br>" : " / ");
            tooltip.append(models.get(index));
        }
        return tooltip.append("</html>").toString();
    }

    private void convert(Path parent) {
        List<Path> inputs = new ArrayList<Path>(files().size());
        for (int index = 0; index < files().size(); index++) {
            inputs.add(files().get(index));
        }
        MelodyMldTarget profile = inputFormat() == Format.MIDI ? (MelodyMldTarget) handset.getSelectedItem() : null;
        boolean sampled = samplesSelected();
        boolean fromWav = inputFormat() == Format.WAV;
        SampledMldTarget sampleTarget = sampled ? sampleOptions.mldTarget() : null;
        int sampleRate = sampled ? sampleOptions.rate() : 0;
        busy = true;
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        refreshActions();
        new SwingWorker<ExportService.BatchArtifacts, Void>() {
            @Override
            protected ExportService.BatchArtifacts doInBackground() throws IOException {
                ExportService service = new ExportService();
                if (fromWav) return service.convertWavToMld(inputs, parent, sampleTarget);
                return sampled ? service.convertSamples(inputs, parent, sampleRate, sampleTarget)
                        : service.convertMelodies(inputs, parent, profile);
            }

            @Override
            protected void done() {
                busy = false;
                setDefaultCloseOperation(DISPOSE_ON_CLOSE);
                refreshActions();
                try {
                    showResult(get(), inputs.size());
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    JOptionPane.showMessageDialog(ConversionDialog.this,
                            "Conversion interrupted.", "Conversion failed", JOptionPane.ERROR_MESSAGE);
                } catch (ExecutionException e) {
                    Throwable cause = e.getCause();
                    JOptionPane.showMessageDialog(ConversionDialog.this,
                            cause.getMessage(), "Conversion failed", JOptionPane.ERROR_MESSAGE);
                }
            }
        }.execute();
    }

    private void showResult(ExportService.BatchArtifacts result, int inputCount) {
        String summary = "Converted " + result.exportedCount + " of " + inputCount + " files\n"
                + result.outputDir;
        boolean hasFailures = !result.failures.isEmpty();
        if (!hasFailures && result.warnings.isEmpty()) {
            JOptionPane.showMessageDialog(this, summary, "Conversion complete", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        JTextArea details = new JTextArea(8, 48);
        details.setEditable(false);
        details.setLineWrap(true);
        details.setWrapStyleWord(true);
        if (hasFailures) {
            details.append("Failed\n" + String.join("\n", result.failures) + "\n\n");
        }
        if (!result.warnings.isEmpty()) {
            details.append("Adjustments\n" + String.join("\n", result.warnings));
        }
        details.setCaretPosition(0);
        JOptionPane.showMessageDialog(this, new Object[] {summary, new JScrollPane(details)},
                hasFailures ? "Conversion result" : "Conversion complete",
                hasFailures ? JOptionPane.WARNING_MESSAGE : JOptionPane.INFORMATION_MESSAGE);
    }

    private final class DropFiles extends TransferHandler {
        private static final long serialVersionUID = 1L;

        @Override
        public boolean canImport(TransferSupport support) {
            if (busy || !support.isDataFlavorSupported(DataFlavor.javaFileListFlavor)) {
                return false;
            }
            if (support.isDrop()) {
                if ((support.getSourceDropActions() & COPY) == 0) {
                    return false;
                }
                support.setDropAction(COPY);
            }
            return true;
        }

        @Override
        public boolean importData(TransferSupport support) {
            if (!canImport(support)) {
                return false;
            }
            try {
                return addInputs((List<?>) support.getTransferable().getTransferData(DataFlavor.javaFileListFlavor));
            } catch (UnsupportedFlavorException | IOException e) {
                return false;
            }
        }
    }

    private static final class SampleOptions extends JPanel {
        private static final long serialVersionUID = 1L;
        private static final int[] WAV_RATES = {8000, 16000, 22050, 32000, 44100, 48000};
        private final JComboBox<Format> input = new JComboBox<Format>(new Format[] {Format.MLD, Format.WAV});
        private final JComboBox<Format> output = new JComboBox<Format>(new Format[] {Format.WAV, Format.MLD});
        private final JComboBox<SampledMldTarget.Version> version =
                new JComboBox<SampledMldTarget.Version>(SampledMldTarget.Version.values());
        private final JComboBox<SampledMldTarget.Codec> codec = new JComboBox<SampledMldTarget.Codec>();
        private final JComboBox<SampleRate> sampleRate = new JComboBox<SampleRate>();
        private final JComboBox<String> channels = new JComboBox<String>();
        private final JPanel versionField = field("MFi version", version);
        private final JPanel codecField = field("Codec", codec);
        private final JPanel channelsField = field("Channels", channels);
        private Format targetForMldInput = Format.WAV;

        SampleOptions() {
            version.setSelectedItem(SampledMldTarget.Version.MFI_4);
            JPanel settings = settingsGrid();
            addSettingsRow(settings, 0, field("From", input), field("To", output), versionField);
            addSettingsRow(settings, 1, field("Sample rate", sampleRate), channelsField, codecField);
            layoutTab(this, settings);

            input.addActionListener(event -> updateOutputChoices());
            output.addActionListener(event -> updateFormats());
            version.addActionListener(event -> updateCodecs());
            codec.addActionListener(event -> updateRates());
            sampleRate.addActionListener(event -> updateChannels());
            updateCodecs();
            updateFormats();
            installRowTooltips(codec, this::codecTooltip);
            installRowTooltips(sampleRate, value -> sampleTooltip((SampledMldTarget.Codec) codec.getSelectedItem(),
                    value, selectedChannelCount()));
            installRowTooltips(channels, value -> sampleTooltip((SampledMldTarget.Codec) codec.getSelectedItem(),
                    (SampleRate) sampleRate.getSelectedItem(), "Stereo".equals(value) ? 2 : 1));
        }

        private boolean readsWav() {
            return input.getSelectedItem() == Format.WAV;
        }

        private boolean writesMld() {
            return output.getSelectedItem() == Format.MLD;
        }

        // WAV 只能轉成 MLD，切回 MLD 來源時恢復先前選擇的目標。
        private void updateOutputChoices() {
            if (readsWav() == (output.getItemCount() == 1)) return;
            if (readsWav()) {
                targetForMldInput = (Format) output.getSelectedItem();
                output.setModel(new DefaultComboBoxModel<Format>(new Format[] {Format.MLD}));
            } else {
                output.setModel(new DefaultComboBoxModel<Format>(new Format[] {Format.WAV, Format.MLD}));
                output.setSelectedItem(targetForMldInput);
            }
            updateFormats();
        }

        private void updateFormats() {
            output.setEnabled(isEnabled() && !readsWav());
            versionField.setVisible(writesMld());
            codecField.setVisible(writesMld());
            channelsField.setVisible(writesMld());
            updateRates();
        }

        private void updateCodecs() {
            SampledMldTarget.Version selected = (SampledMldTarget.Version) version.getSelectedItem();
            Object previous = codec.getSelectedItem();
            SampledMldTarget.Codec[] choices = selected.codecs();
            codec.setModel(new DefaultComboBoxModel<SampledMldTarget.Codec>(choices));
            if (Arrays.asList(choices).contains(previous)) codec.setSelectedItem(previous);
            updateRates();
        }

        private void updateRates() {
            SampledMldTarget.Codec selected = (SampledMldTarget.Codec) codec.getSelectedItem();
            int[] rates = writesMld() && selected != null ? selected.sampleRates() : WAV_RATES;
            SampleRate current = (SampleRate) sampleRate.getSelectedItem();
            int previousIndex = current == null ? -1 : Arrays.binarySearch(rates, current.hertz);
            SampleRate[] values = Arrays.stream(rates).mapToObj(SampleRate::new).toArray(SampleRate[]::new);
            sampleRate.setModel(new DefaultComboBoxModel<SampleRate>(values));
            sampleRate.setSelectedIndex(previousIndex >= 0
                    ? previousIndex : writesMld() ? rates.length - 1 : Arrays.binarySearch(rates, 32000));
            updateChannels();
        }

        private void updateChannels() {
            int oldChannel = channels.getSelectedIndex();
            SampledMldTarget.Codec selected = (SampledMldTarget.Codec) codec.getSelectedItem();
            SampleRate rate = (SampleRate) sampleRate.getSelectedItem();
            boolean stereo = selected != null && rate != null && selected.supportsStereo(rate.hertz);
            if (channels.getItemCount() != (stereo ? 2 : 1)) {
                channels.setModel(new DefaultComboBoxModel<String>(stereo
                        ? new String[] {"Mono", "Stereo"} : new String[] {"Mono"}));
                if (stereo) channels.setSelectedIndex(oldChannel < 0 ? 1 : oldChannel);
            }
        }

        private int selectedChannelCount() {
            return channels.getSelectedIndex() + 1;
        }

        // 切換編碼時會保留可用的取樣率，否則選最高值。提示使用切換後的設定。
        private String codecTooltip(SampledMldTarget.Codec choice) {
            int[] rates = choice.sampleRates();
            SampleRate current = (SampleRate) sampleRate.getSelectedItem();
            SampleRate effective = current != null && Arrays.binarySearch(rates, current.hertz) >= 0
                    ? current : new SampleRate(rates[rates.length - 1]);
            return sampleTooltip(choice, effective, selectedChannelCount());
        }

        private String sampleTooltip(SampledMldTarget.Codec choice, SampleRate rate, int channelCount) {
            if (!writesMld() || choice == null || rate == null) return null;
            int channelsForOutput = choice.supportsStereo(rate.hertz) ? channelCount : 1;
            List<String> models = SampledMldTarget.documentedHandsets((SampledMldTarget.Version) version.getSelectedItem(),
                    choice, rate.hertz, channelsForOutput);
            String format = choice + " · " + rate + (channelsForOutput == 2 ? " · Stereo" : " · Mono");
            return handsetTooltip(models.isEmpty() ? Arrays.asList("Handset compatibility unverified") : models, format);
        }

        @Override
        public void setEnabled(boolean enabled) {
            super.setEnabled(enabled);
            input.setEnabled(enabled);
            output.setEnabled(enabled && !readsWav());
            version.setEnabled(enabled);
            codec.setEnabled(enabled);
            sampleRate.setEnabled(enabled);
            channels.setEnabled(enabled);
        }

        int rate() {
            return ((SampleRate) sampleRate.getSelectedItem()).hertz;
        }

        SampledMldTarget mldTarget() {
            return writesMld() ? new SampledMldTarget((SampledMldTarget.Version) version.getSelectedItem(),
                    (SampledMldTarget.Codec) codec.getSelectedItem(), rate(), selectedChannelCount()) : null;
        }
    }

    private static final class SampleRate {
        final int hertz;

        SampleRate(int hertz) {
            this.hertz = hertz;
        }

        @Override
        public String toString() {
            return (hertz % 1000 == 0 ? Integer.toString(hertz / 1000) : Double.toString(hertz / 1000.0)) + " kHz";
        }
    }

    private enum Format {
        MLD("MLD files (.mld, .mfi)", "mld", "mfi"),
        MIDI("MIDI files (.mid, .midi)", "mid", "midi"),
        WAV("WAV files (.wav, .wave)", "wav", "wave");

        final FileNameExtensionFilter filter;

        Format(String description, String... extensions) {
            filter = new FileNameExtensionFilter(description, extensions);
        }
    }
}
