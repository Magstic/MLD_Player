package main;

import java.awt.AlphaComposite;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.InvalidPathException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.prefs.Preferences;

import javax.swing.AbstractAction;
import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.DefaultListCellRenderer;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JDialog;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.KeyStroke;
import javax.swing.ListSelectionModel;
import javax.swing.SwingWorker;
import javax.swing.filechooser.FileNameExtensionFilter;

import playback.MidiOutput;
import playback.MidiOutput.Backend;
import playback.MidiOutputCatalog;

/** Selects the player output and keeps the user's FluidSynth SoundFont list. */
final class SoundSettingsDialog extends JDialog {
    private static final long serialVersionUID = 1L;
    private static final String FONT_COUNT = "soundFontCount";
    private static final String SELECTED_FONT = "selectedSoundFont";
    private static final String SELECTED_BACKEND = "backend";

    private final Preferences settings = Preferences.userNodeForPackage(SoundSettingsDialog.class).node("sound");
    private final Map<Backend, MidiOutput> outputs = new EnumMap<Backend, MidiOutput>(Backend.class);
    private final Map<Backend, JRadioButton> radios = new EnumMap<Backend, JRadioButton>(Backend.class);
    private final DefaultListModel<Path> fonts = new DefaultListModel<Path>();
    private final JList<Path> fontList = new JList<Path>(fonts) {
        @Override
        public String getToolTipText(MouseEvent event) {
            int index = locationToIndex(event.getPoint());
            return index >= 0 && getCellBounds(index, index).contains(event.getPoint())
                    ? fonts.get(index).toString() : null;
        }
    };
    private final JLabel emptyList = new JLabel("No SoundFonts", JLabel.CENTER);
    private final CardLayout fontCards = new CardLayout();
    private final JPanel fontContent = new JPanel(fontCards);
    private final JPanel details = new JPanel(new BorderLayout());
    private final JPanel soundFonts = new JPanel(new BorderLayout(0, 8));
    private final JButton configure = new JButton("Open VirtualMIDISynth Configurator");
    private final JButton remove = new JButton("Remove");
    private final JButton apply = new JButton("Apply");
    private MidiOutput output;
    private Backend selectedBackend;

    SoundSettingsDialog(JFrame owner, List<MidiOutput> availableOutputs) {
        super(owner, "Tone Library", true);
        for (MidiOutput available : availableOutputs) {
            outputs.put(available.backend(), available);
        }

        JPanel root = new JPanel(new BorderLayout(0, 16));
        root.setBorder(BorderFactory.createEmptyBorder(16, 18, 14, 18));
        JPanel middle = new JPanel(new BorderLayout(0, 10));
        JPanel backends = new JPanel(new FlowLayout(FlowLayout.LEADING, 12, 0));
        ButtonGroup backendGroup = new ButtonGroup();
        addBackend(backends, backendGroup, Backend.JAVA_SYNTH, "System GM");
        addBackend(backends, backendGroup, Backend.FLUIDSYNTH, "FluidSynth");
        addBackend(backends, backendGroup, Backend.MIDI_DEVICE, "VirtualMIDISynth");
        Dimension backendSize = backends.getPreferredSize();
        int selectorWidth = Math.max(420, backendSize.width);
        backends.setPreferredSize(new Dimension(selectorWidth, backendSize.height));
        middle.add(backends, BorderLayout.NORTH);
        middle.add(details, BorderLayout.CENTER);
        root.add(middle, BorderLayout.CENTER);

        JButton add = new JButton("+ Add");
        add.addActionListener(event -> addFonts());
        remove.addActionListener(event -> removeFont());
        JPanel fontActions = new JPanel(new FlowLayout(FlowLayout.TRAILING, 6, 0));
        fontActions.add(add);
        fontActions.add(remove);
        JPanel fontHeader = new JPanel(new BorderLayout());
        JLabel fontLabel = new JLabel("SoundFonts");
        fontLabel.setFont(fontLabel.getFont().deriveFont(Font.BOLD));
        fontLabel.setLabelFor(fontList);
        fontHeader.add(fontLabel, BorderLayout.LINE_START);
        fontHeader.add(fontActions, BorderLayout.LINE_END);
        soundFonts.add(fontHeader, BorderLayout.NORTH);

        fontList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        fontList.setFixedCellHeight(28);
        DefaultListCellRenderer fontRenderer = new DefaultListCellRenderer();
        fontList.setCellRenderer((list, path, index, selected, focus) -> {
            fontRenderer.getListCellRendererComponent(list, path.getFileName(), index, selected, focus);
            fontRenderer.setBorder(BorderFactory.createEmptyBorder(0, 8, 0, 8));
            return fontRenderer;
        });
        fontList.setToolTipText("");
        JScrollPane scroll = new JScrollPane(fontList);
        scroll.setBorder(BorderFactory.createEmptyBorder());
        emptyList.setOpaque(true);
        emptyList.setBackground(fontList.getBackground());
        fontContent.setPreferredSize(new Dimension(selectorWidth, 156));
        fontContent.setBorder(BorderFactory.createLineBorder(
                tint(fontList.getBackground(), fontList.getForeground(), 5)));
        fontContent.add(emptyList, "empty");
        fontContent.add(scroll, "list");
        soundFonts.add(fontContent, BorderLayout.CENTER);
        fontList.addListSelectionListener(event -> refreshFontActions());
        configure.addActionListener(event -> openConfigurator());

        JButton cancel = new JButton("Cancel");
        cancel.addActionListener(event -> setVisible(false));
        apply.addActionListener(event -> applySelection());
        JPanel actions = new JPanel(new FlowLayout(FlowLayout.TRAILING, 6, 0));
        actions.add(cancel);
        actions.add(apply);
        root.add(actions, BorderLayout.SOUTH);
        root.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0), "cancel");
        root.getActionMap().put("cancel", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent event) {
                setVisible(false);
            }
        });
        setContentPane(root);
        getRootPane().setDefaultButton(apply);
        setResizable(false);

        loadFonts();
        output = initialOutput();
    }

    MidiOutput output() {
        return output;
    }

    void open() {
        loadFonts();
        Backend backend = output == null ? null : output.backend();
        if (backend == null && !outputs.isEmpty()) {
            backend = outputs.keySet().iterator().next();
        }
        if (backend != null) {
            radios.get(backend).setSelected(true);
        }
        showBackend(backend);
        setLocationRelativeTo(getOwner());
        setVisible(true);
    }

    private void addBackend(JPanel panel, ButtonGroup group, Backend backend, String label) {
        JRadioButton radio = new JRadioButton(label) {
            @Override
            protected void paintComponent(Graphics graphics) {
                if (isEnabled()) {
                    super.paintComponent(graphics);
                    return;
                }
                Graphics2D faded = (Graphics2D) graphics.create();
                faded.setComposite(AlphaComposite.SrcOver.derive(0.55f));
                super.paintComponent(faded);
                faded.dispose();
            }
        };
        radio.setEnabled(outputs.containsKey(backend));
        radio.setOpaque(false);
        radio.addActionListener(event -> showBackend(backend));
        group.add(radio);
        panel.add(radio);
        radios.put(backend, radio);
    }

    private static Color tint(Color background, Color foreground, int divisor) {
        return new Color(
                background.getRed() + (foreground.getRed() - background.getRed()) / divisor,
                background.getGreen() + (foreground.getGreen() - background.getGreen()) / divisor,
                background.getBlue() + (foreground.getBlue() - background.getBlue()) / divisor);
    }

    private void showBackend(Backend backend) {
        selectedBackend = backend;
        details.removeAll();
        details.setVisible(backend == Backend.FLUIDSYNTH || backend == Backend.MIDI_DEVICE);
        if (backend == Backend.FLUIDSYNTH) {
            details.add(soundFonts, BorderLayout.CENTER);
        } else if (backend == Backend.MIDI_DEVICE) {
            details.add(configure, BorderLayout.LINE_START);
        }
        refreshFontActions();
        pack();
    }

    private void refreshFontActions() {
        boolean hasSelection = fontList.getSelectedValue() != null;
        fontCards.show(fontContent, fonts.isEmpty() ? "empty" : "list");
        remove.setEnabled(hasSelection);
        apply.setEnabled(selectedBackend != null && (selectedBackend != Backend.FLUIDSYNTH || hasSelection));
    }

    private void loadFonts() {
        fonts.clear();
        Path configured = outputs.containsKey(Backend.FLUIDSYNTH)
                ? outputs.get(Backend.FLUIDSYNTH).soundFont() : null;
        int count = settings.getInt(FONT_COUNT, -1);
        if (count < 0 && configured != null) {
            fonts.addElement(configured);
        }
        for (int i = 0; i < count; i++) {
            Path path = existingPath(settings.get("soundFont." + i, ""));
            if (path != null && !fonts.contains(path)) {
                fonts.addElement(path);
            }
        }
        Path selected = existingPath(settings.get(SELECTED_FONT, ""));
        if (selected != null && fonts.contains(selected)) {
            fontList.setSelectedValue(selected, true);
        } else if (!fonts.isEmpty()) {
            fontList.setSelectedIndex(0);
        }
    }

    private MidiOutput initialOutput() {
        String saved = settings.get(SELECTED_BACKEND, Backend.JAVA_SYNTH.name());
        for (MidiOutput available : outputs.values()) {
            if (available.backend().name().equals(saved)) {
                if (available.backend() != Backend.FLUIDSYNTH) {
                    return available;
                }
                if (fontList.getSelectedValue() != null) {
                    try {
                        return available.withSoundFont(fontList.getSelectedValue());
                    } catch (IllegalArgumentException ignored) {
                        // A saved SoundFont may have been changed since it was listed.
                    }
                }
            }
        }
        return outputs.containsKey(Backend.JAVA_SYNTH)
                ? outputs.get(Backend.JAVA_SYNTH) : outputs.get(Backend.MIDI_DEVICE);
    }

    private static Path existingPath(String value) {
        try {
            Path path = Paths.get(value);
            return path.isAbsolute() && Files.isRegularFile(path) ? path.normalize() : null;
        } catch (InvalidPathException ignored) {
            return null;
        }
    }

    private void addFonts() {
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Add SoundFonts");
        chooser.setFileFilter(new FileNameExtensionFilter("SoundFont (SF2 / SF3)", "sf2", "sf3"));
        chooser.setAcceptAllFileFilterUsed(false);
        chooser.setMultiSelectionEnabled(true);
        Path selected = fontList.getSelectedValue();
        if (selected != null) {
            chooser.setCurrentDirectory(selected.getParent().toFile());
        }
        if (chooser.showOpenDialog(this) != JFileChooser.APPROVE_OPTION) {
            return;
        }
        MidiOutput fluidSynth = outputs.get(Backend.FLUIDSYNTH);
        File[] files = chooser.getSelectedFiles();
        Path[] additions = new Path[files.length];
        try {
            for (int i = 0; i < files.length; i++) {
                additions[i] = fluidSynth.withSoundFont(files[i].toPath()).soundFont();
            }
        } catch (IllegalArgumentException error) {
            JOptionPane.showMessageDialog(this, error.getMessage(), "Invalid SoundFont", JOptionPane.ERROR_MESSAGE);
            return;
        }
        for (Path path : additions) {
            if (!fonts.contains(path)) {
                fonts.addElement(path);
            }
            fontList.setSelectedValue(path, true);
        }
    }

    private void removeFont() {
        int index = fontList.getSelectedIndex();
        fonts.remove(index);
        fontList.setSelectedIndex(Math.min(index, fonts.getSize() - 1));
        refreshFontActions();
    }

    private void applySelection() {
        MidiOutput selection = outputs.get(selectedBackend);
        Path path = fontList.getSelectedValue();
        if (selectedBackend == Backend.FLUIDSYNTH) {
            try {
                selection = selection.withSoundFont(path);
            } catch (IllegalArgumentException error) {
                JOptionPane.showMessageDialog(this, error.getMessage(), "Invalid SoundFont", JOptionPane.ERROR_MESSAGE);
                return;
            }
        }
        int previousCount = settings.getInt(FONT_COUNT, 0);
        for (int i = 0; i < fonts.getSize(); i++) {
            settings.put("soundFont." + i, fonts.get(i).toString());
        }
        for (int i = fonts.getSize(); i < previousCount; i++) {
            settings.remove("soundFont." + i);
        }
        settings.putInt(FONT_COUNT, fonts.getSize());
        settings.put(SELECTED_BACKEND, selectedBackend.name());
        if (path != null) {
            settings.put(SELECTED_FONT, path.toString());
        } else {
            settings.remove(SELECTED_FONT);
        }
        if (output == null || output.backend() != selectedBackend
                || !Objects.equals(output.soundFont(), selection.soundFont())) {
            output = selection;
        }
        setVisible(false);
    }

    private void openConfigurator() {
        configure.setEnabled(false);
        new SwingWorker<Void, Void>() {
            @Override
            protected Void doInBackground() throws Exception {
                MidiOutputCatalog.openVirtualMidiSynthConfigurator();
                return null;
            }

            @Override
            protected void done() {
                configure.setEnabled(true);
                try {
                    get();
                } catch (InterruptedException error) {
                    Thread.currentThread().interrupt();
                } catch (ExecutionException error) {
                    JOptionPane.showMessageDialog(SoundSettingsDialog.this, error.getCause().getMessage(),
                            "VirtualMIDISynth", JOptionPane.ERROR_MESSAGE);
                }
            }
        }.execute();
    }
}
