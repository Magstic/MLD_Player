package main;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.UnsupportedFlavorException;
import java.awt.event.MouseEvent;
import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ExecutionException;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.DefaultListCellRenderer;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTextArea;
import javax.swing.SwingWorker;
import javax.swing.TransferHandler;
import javax.swing.filechooser.FileNameExtensionFilter;

import export.ExportService;
import export.MfiVersion;

final class ConversionDialog extends JDialog {
    private static final long serialVersionUID = 1L;

    private final JComboBox<Format> source = new JComboBox<Format>(Format.values());
    private final JComboBox<Format> target = new JComboBox<Format>(Format.values());
    private final JComboBox<MfiVersion> version = new JComboBox<MfiVersion>(MfiVersion.values());
    private final JPanel versionField = field("MFi version", version);
    private final DefaultListModel<Path> mldFiles = new DefaultListModel<Path>();
    private final DefaultListModel<Path> midiFiles = new DefaultListModel<Path>();
    private final JList<Path> fileList = new JList<Path>(mldFiles) {
        @Override
        public String getToolTipText(MouseEvent event) {
            int index = locationToIndex(event.getPoint());
            return index >= 0 && getCellBounds(index, index).contains(event.getPoint())
                    ? getModel().getElementAt(index).toString() : null;
        }
    };
    private final JLabel dropHint = new JLabel("", JLabel.CENTER);
    private final JScrollPane filePane = new JScrollPane(fileList);
    private final JTabbedPane tabs = new JTabbedPane();
    private final JButton add = new JButton("Add files…");
    private final JButton remove = new JButton("Remove");
    private final JButton convert = new JButton("Convert…");
    private boolean busy;

    ConversionDialog(JFrame owner) {
        super(owner, "MLD Converter", true);
        target.setSelectedItem(Format.MIDI);
        version.setSelectedItem(MfiVersion.MFI_3_0);
        source.addActionListener(event -> syncFormats(source, target));
        target.addActionListener(event -> syncFormats(target, source));
        fileList.addListSelectionListener(event -> refreshActions());
        add.addActionListener(event -> chooseInputs());
        remove.addActionListener(event -> {
            int[] selected = fileList.getSelectedIndices();
            for (int i = selected.length - 1; i >= 0; i--) {
                files().remove(selected[i]);
            }
            refreshActions();
        });
        convert.addActionListener(event -> chooseOutput());

        tabs.addTab("Melody", createMelodyTab());
        tabs.addTab("Samples", new JLabel("Unavailable", JLabel.CENTER));
        JPanel fileActions = new JPanel(new FlowLayout(FlowLayout.LEADING, 0, 0));
        fileActions.add(add);
        fileActions.add(Box.createHorizontalStrut(6));
        fileActions.add(remove);
        JPanel footer = new JPanel(new BorderLayout());
        footer.add(fileActions, BorderLayout.LINE_START);
        footer.add(convert, BorderLayout.LINE_END);
        tabs.addChangeListener(event -> {
            fileActions.setVisible(tabs.getSelectedIndex() == 0);
            refreshActions();
        });
        JPanel content = new JPanel(new BorderLayout(0, 12));
        content.setBorder(BorderFactory.createEmptyBorder(14, 14, 14, 14));
        content.add(tabs, BorderLayout.CENTER);
        content.add(footer, BorderLayout.SOUTH);
        setContentPane(content);
        getRootPane().setDefaultButton(convert);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        refreshActions();
        pack();
        setMinimumSize(getSize());
        setLocationRelativeTo(owner);
    }

    private JPanel createMelodyTab() {
        JPanel formats = new JPanel(new GridBagLayout());
        GridBagConstraints columns = new GridBagConstraints();
        columns.gridy = 0;
        columns.fill = GridBagConstraints.HORIZONTAL;
        columns.weightx = 1;
        columns.insets = new Insets(0, 0, 0, 12);
        columns.gridx = 0;
        formats.add(field("From", source), columns);
        columns.gridx = 1;
        formats.add(field("To", target), columns);
        // Reserve the third column so the format selectors stay in place.
        JPanel versionSlot = new JPanel(new BorderLayout());
        versionSlot.add(versionField);
        versionSlot.setPreferredSize(versionSlot.getPreferredSize());
        columns.gridx = 2;
        columns.weightx = 1.5;
        columns.insets = new Insets(0, 0, 0, 0);
        formats.add(versionSlot, columns);

        DefaultListCellRenderer renderer = new DefaultListCellRenderer();
        fileList.setCellRenderer((list, path, index, selected, focus) -> {
            renderer.getListCellRendererComponent(list, path.getFileName(), index, selected, focus);
            renderer.setBorder(BorderFactory.createEmptyBorder(5, 8, 5, 8));
            return renderer;
        });
        fileList.setToolTipText("");
        dropHint.setOpaque(true);
        dropHint.setBackground(fileList.getBackground());
        dropHint.setBorder(BorderFactory.createDashedBorder(fileList.getForeground(), 3, 3));
        DropFiles transfer = new DropFiles();
        dropHint.setTransferHandler(transfer);
        fileList.setTransferHandler(transfer);
        filePane.setTransferHandler(transfer);
        filePane.setPreferredSize(new Dimension(470, 190));
        filePane.setViewportView(dropHint);

        JPanel melody = new JPanel(new BorderLayout(0, 10));
        melody.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        melody.add(formats, BorderLayout.NORTH);
        melody.add(filePane, BorderLayout.CENTER);
        return melody;
    }

    private static JPanel field(String text, JComboBox<?> combo) {
        JLabel label = new JLabel(text);
        label.setLabelFor(combo);
        JPanel field = new JPanel(new BorderLayout(0, 4));
        field.add(label, BorderLayout.NORTH);
        field.add(combo, BorderLayout.CENTER);
        return field;
    }

    private Format inputFormat() {
        return (Format) source.getSelectedItem();
    }

    private DefaultListModel<Path> files() {
        return inputFormat() == Format.MLD ? mldFiles : midiFiles;
    }

    private void syncFormats(JComboBox<Format> changed, JComboBox<Format> paired) {
        Format opposite = changed.getSelectedItem() == Format.MLD ? Format.MIDI : Format.MLD;
        if (paired.getSelectedItem() != opposite) {
            paired.setSelectedItem(opposite);
        }
        if (fileList.getModel() != files()) {
            fileList.setModel(files());
        }
        refreshActions();
    }

    private void refreshActions() {
        boolean toMld = inputFormat() == Format.MIDI;
        versionField.setVisible(toMld);
        dropHint.setText("Drop " + inputFormat() + " files here");
        Component viewport = files().isEmpty() ? dropHint : fileList;
        if (filePane.getViewport().getView() != viewport) {
            filePane.setViewportView(viewport);
        }
        source.setEnabled(!busy);
        target.setEnabled(!busy);
        version.setEnabled(!busy);
        tabs.setEnabled(!busy);
        fileList.setEnabled(!busy);
        add.setEnabled(!busy);
        remove.setEnabled(!busy && !fileList.isSelectionEmpty());
        convert.setEnabled(!busy && tabs.getSelectedIndex() == 0 && !files().isEmpty());
        convert.setText(busy ? "Converting…" : "Convert…");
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

    private void convert(Path parent) {
        List<Path> inputs = new ArrayList<Path>(files().size());
        for (int index = 0; index < files().size(); index++) {
            inputs.add(files().get(index));
        }
        MfiVersion profile = inputFormat() == Format.MIDI ? (MfiVersion) version.getSelectedItem() : null;
        busy = true;
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        refreshActions();
        new SwingWorker<ExportService.BatchArtifacts, Void>() {
            @Override
            protected ExportService.BatchArtifacts doInBackground() throws IOException {
                return new ExportService().convertMelodies(inputs, parent, profile);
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

    private enum Format {
        MLD("MLD files (.mld, .mfi)", "mld", "mfi"),
        MIDI("MIDI files (.mid, .midi)", "mid", "midi");

        final FileNameExtensionFilter filter;

        Format(String description, String... extensions) {
            filter = new FileNameExtensionFilter(description, extensions);
        }
    }
}
