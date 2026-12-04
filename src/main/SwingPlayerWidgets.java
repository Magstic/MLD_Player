package main;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Component;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Insets;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;
import java.nio.file.Path;
import java.util.Collections;
import java.util.List;
import java.util.function.DoubleConsumer;
import java.util.function.Function;

import javax.swing.BorderFactory;
import javax.swing.DefaultListCellRenderer;
import javax.swing.DefaultListModel;
import javax.swing.Icon;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JList;
import javax.swing.JProgressBar;
import javax.swing.JSlider;
import javax.swing.KeyStroke;
import javax.swing.ListModel;
import javax.swing.ListSelectionModel;
import javax.swing.Timer;
import javax.swing.UIManager;
import javax.swing.border.Border;
import javax.swing.SwingUtilities;
import javax.swing.plaf.basic.BasicSliderUI;

final class SwingPlayerWidgets {
    private static final String[] FONT_FALLBACKS = {
        "Microsoft YaHei", "SimHei", "Noto Sans CJK SC", "WenQuanYi Micro Hei",
        "Arial Unicode MS", "SansSerif"
    };

    private SwingPlayerWidgets() {
    }

    static Font findFont(int style, int size) {
        for (String name : FONT_FALLBACKS) {
            Font font = new Font(name, style, size);
            if (font.getFamily().equals(name) || !font.getFamily().equals("Dialog")) {
                return font;
            }
        }
        return new Font(Font.SANS_SERIF, style, size);
    }

    static Color mix(Color base, Color tint, float amount) {
        return new Color(Math.round(base.getRed() + (tint.getRed() - base.getRed()) * amount),
                Math.round(base.getGreen() + (tint.getGreen() - base.getGreen()) * amount),
                Math.round(base.getBlue() + (tint.getBlue() - base.getBlue()) * amount));
    }

    static Border listBorder() {
        return BorderFactory.createLineBorder(mix(UIManager.getColor("List.background"),
                UIManager.getColor("List.foreground"), 0.22f));
    }

    static final class PathList extends JList<Path> {
        private static final long serialVersionUID = 1L;

        PathList(ListModel<Path> paths) {
            this(paths, Path::getFileName);
        }

        PathList(ListModel<Path> paths, Function<Path, ?> titleForPath) {
            super(paths);
            setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
            setToolTipText("");
            DefaultListCellRenderer renderer = new DefaultListCellRenderer();
            Border padding = BorderFactory.createEmptyBorder(6, 10, 6, 10);
            setCellRenderer((list, path, index, selected, focus) -> {
                renderer.getListCellRendererComponent(list, titleForPath.apply(path), index, selected, focus);
                renderer.setBorder(padding);
                return renderer;
            });
        }

        void bindDeleteKey(JButton remove) {
            registerKeyboardAction(event -> remove.doClick(0), KeyStroke.getKeyStroke(KeyEvent.VK_DELETE, 0),
                    JComponent.WHEN_FOCUSED);
        }

        void removeSelectedPaths(DefaultListModel<Path> paths) {
            int[] selected = getSelectedIndices();
            // 從後往前移除，避免尚未移除的項目索引改變。
            for (int i = selected.length - 1; i >= 0; i--) {
                paths.remove(selected[i]);
            }
        }

        @Override
        public String getToolTipText(MouseEvent event) {
            int index = locationToIndex(event.getPoint());
            Rectangle bounds = index < 0 ? null : getCellBounds(index, index);
            return bounds != null && bounds.contains(event.getPoint())
                    ? getModel().getElementAt(index).toString() : null;
        }
    }

static final class PlayButton extends ControlButton {
    private static final long serialVersionUID = 1L;

    private boolean playing;
    private boolean paused;

    PlayButton(int size) {
        super("Play");
        setPreferredSize(new Dimension(size, size));
        setMinimumSize(new Dimension(size, size));
        setMaximumSize(new Dimension(size, size));
    }

    void setPlaying(boolean playing) {
        this.playing = playing;
        updateDescription();
        repaint();
    }

    void setPaused(boolean paused) {
        this.paused = paused;
        updateDescription();
        repaint();
    }

    private void updateDescription() {
        String action = playing && !paused ? "Pause" : "Play";
        setDescription(action);
    }

    @Override
    protected void paintBorder(Graphics graphics) {
        int side = Math.min(getWidth(), getHeight()) - 8;
        Graphics2D g2d = (Graphics2D) graphics.create();
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2d.setColor(mix(getBackground(), getForeground(), 0.42f));
        g2d.setStroke(new BasicStroke(1.25f));
        g2d.drawRoundRect((getWidth() - side) / 2, (getHeight() - side) / 2, side - 1, side - 1, 10, 10);
        g2d.dispose();
    }

    @Override
    protected void paintIcon(Graphics2D g2d) {
        int size = ICON_SIZE;
        if (!playing || paused) {
            int margin = size / 5;
            g2d.fillPolygon(
                    new int[] {margin + 2, margin + 2, size - margin + 2},
                    new int[] {margin, size - margin, size / 2},
                    3);
        } else {
            int barWidth = size / 6;
            int barHeight = size / 2;
            int margin = (size - barWidth * 3) / 2;
            g2d.fillRoundRect(margin, (size - barHeight) / 2, barWidth, barHeight, 2, 2);
            g2d.fillRoundRect(margin + barWidth * 2, (size - barHeight) / 2, barWidth, barHeight, 2, 2);
        }
    }
}

abstract static class ControlButton extends JButton {
    private static final long serialVersionUID = 1L;
    static final int ICON_SIZE = 32;

    ControlButton(String description) {
        this(description, ICON_SIZE);
    }

    ControlButton(String description, int iconSize) {
        setMargin(new Insets(1, 2, 1, 2));
        setPreferredSize(new Dimension(iconSize + 8, iconSize + 8));
        Icon icon = new Icon() {
            @Override public int getIconWidth() { return iconSize; }
            @Override public int getIconHeight() { return iconSize; }

            @Override
            public void paintIcon(Component component, Graphics g, int x, int y) {
                // 使用獨立畫筆，避免圖示設定影響其他元件。
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.translate(x, y);
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2d.setColor(isEnabled() ? getForeground() : UIManager.getColor("Label.disabledForeground"));
                g2d.setStroke(new BasicStroke(1.8f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
                ControlButton.this.paintIcon(g2d);
                g2d.dispose();
            }
        };
        setIcon(icon);
        setDisabledIcon(icon);
        setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        setDescription(description);
    }

    final void setDescription(String description) {
        setToolTipText(description);
        getAccessibleContext().setAccessibleName(description);
    }

    protected abstract void paintIcon(Graphics2D graphics);
}

static final class CopyButton extends ControlButton {
    private static final long serialVersionUID = 1L;
    private final Timer feedback = new Timer(1500, event -> setCopied(false));
    private boolean copied;

    CopyButton() {
        super("Copy full path", 16);
        feedback.setRepeats(false);
    }

    void showCopied() {
        setCopied(true);
        feedback.restart();
    }

    private void setCopied(boolean copied) {
        this.copied = copied;
        setDescription(copied ? "Copied" : "Copy full path");
        repaint();
    }

    @Override
    protected void paintIcon(Graphics2D g2d) {
        if (copied) {
            g2d.drawPolyline(new int[] {2, 6, 14}, new int[] {8, 12, 4}, 3);
        } else {
            g2d.drawPolyline(new int[] {2, 2, 11}, new int[] {11, 1, 1}, 3);
            g2d.drawRoundRect(5, 4, 9, 11, 2, 2);
        }
    }
}

static final class LoopButton extends ControlButton {
    private static final long serialVersionUID = 1L;

    private PlaylistState.LoopMode mode;

    LoopButton() {
        super("Repeat one");
    }

    void setMode(PlaylistState.LoopMode mode) {
        this.mode = mode;
        setDescription(mode == PlaylistState.LoopMode.SINGLE_TRACK ? "Repeat one" : "Repeat playlist");
        repaint();
    }

    @Override
    protected void paintIcon(Graphics2D g2d) {
        int left = 6;
        int right = ICON_SIZE - 6;
        int top = 9;
        int bottom = ICON_SIZE - 9;
        g2d.drawLine(left + 3, top, right - 3, top);
        g2d.drawLine(right - 2, top + 3, right - 2, bottom - 3);
        g2d.drawLine(right - 3, bottom, left + 3, bottom);
        g2d.drawLine(left + 2, bottom - 3, left + 2, top + 3);
        g2d.fillPolygon(new int[] {right, right - 5, right - 5}, new int[] {top, top - 4, top + 4}, 3);
        g2d.fillPolygon(new int[] {left, left + 5, left + 5}, new int[] {bottom, bottom - 4, bottom + 4}, 3);
        if (mode == PlaylistState.LoopMode.SINGLE_TRACK) {
            g2d.setFont(findFont(Font.BOLD, 10));
            String one = "1";
            int x = (ICON_SIZE - g2d.getFontMetrics().stringWidth(one)) / 2;
            int y = (ICON_SIZE + g2d.getFontMetrics().getAscent() - g2d.getFontMetrics().getDescent()) / 2;
            g2d.drawString(one, x, y);
        }
    }
}

static final class ConvertButton extends ControlButton {
    private static final long serialVersionUID = 1L;

    ConvertButton() {
        super("Converter");
    }

    @Override
    protected void paintIcon(Graphics2D g2d) {
        g2d.drawPolyline(new int[] {5, 5, 21, 27, 27}, new int[] {24, 4, 4, 10, 18}, 5);
        g2d.drawPolyline(new int[] {21, 21, 27}, new int[] {4, 10, 10}, 3);
        g2d.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 8));
        g2d.drawString("MLD", 7, 17);
        g2d.drawPolyline(new int[] {26, 24, 13, 10}, new int[] {22, 21, 21, 24}, 4);
        g2d.drawPolyline(new int[] {10, 10, 14}, new int[] {20, 24, 24}, 3);
        g2d.drawPolyline(new int[] {11, 13, 24, 27}, new int[] {27, 28, 28, 25}, 4);
        g2d.drawPolyline(new int[] {27, 27, 23}, new int[] {29, 25, 25}, 3);
    }
}

static final class ToneLibraryButton extends ControlButton {
    private static final long serialVersionUID = 1L;

    ToneLibraryButton() {
        super("SoundFonts");
    }

    @Override
    protected void paintIcon(Graphics2D g2d) {
        g2d.drawRoundRect(6, 13, 20, 13, 3, 3);
        for (int x = 11; x <= 21; x += 5) {
            g2d.drawLine(x, 19, x, 25);
            g2d.fillRoundRect(x - 1, 14, 3, 7, 1, 1);
        }
        g2d.drawPolyline(new int[] {8, 12, 15, 19, 22, 24}, new int[] {8, 8, 5, 10, 7, 7}, 6);
    }
}

static final class VolumeIcon extends JComponent {
    private static final long serialVersionUID = 1L;

    private int volume;

    VolumeIcon(int volume) {
        setPreferredSize(new Dimension(24, 24));
        setMinimumSize(new Dimension(24, 24));
        setMaximumSize(new Dimension(24, 24));
        setVolume(volume);
    }

    void setVolume(int volume) {
        this.volume = Math.max(0, Math.min(127, volume));
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2d = (Graphics2D) g.create();
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2d.setColor(UIManager.getColor("Label.foreground"));
        g2d.setStroke(new BasicStroke(1.7f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g2d.fillPolygon(new int[] {3, 7, 12, 12, 7, 3}, new int[] {9, 9, 5, 19, 15, 15}, 6);
        if (volume == 0) {
            g2d.drawLine(15, 9, 21, 15);
            g2d.drawLine(21, 9, 15, 15);
        } else {
            g2d.drawArc(10, 7, 8, 10, -55, 110);
            if (volume >= 64) {
                g2d.drawArc(10, 4, 13, 16, -55, 110);
            }
        }
        g2d.dispose();
    }
}

static class MinimalSliderUI extends BasicSliderUI {
    static final int TRACK_HEIGHT = 4;

    static Color unplayedTrackColor() {
        return mix(UIManager.getColor("Panel.background"), UIManager.getColor("Label.foreground"), 0.3f);
    }

    MinimalSliderUI(JSlider slider) {
        super(slider);
    }

    @Override
    protected Dimension getThumbSize() {
        return new Dimension(14, 14);
    }

    @Override
    protected TrackListener createTrackListener(JSlider slider) {
        return new TrackListener() {
            private boolean dragging;

            @Override
            public void mousePressed(MouseEvent event) {
                if (!SwingUtilities.isLeftMouseButton(event) || !slider.isEnabled()) return;
                calculateGeometry();
                if (slider.isRequestFocusEnabled()) slider.requestFocusInWindow();
                slider.setValueIsAdjusting(true);
                if (thumbRect.contains(event.getPoint())) {
                    // 保留按住滑塊的位置，避免開始拖曳時突然跳動。
                    offset = event.getX() - thumbRect.x;
                } else {
                    slider.setValue(valueForXPosition(event.getX()));
                    offset = thumbRect.width / 2;
                }
                dragging = true;
            }

            @Override
            public void mouseDragged(MouseEvent event) {
                if (dragging && slider.isEnabled()) {
                    slider.setValue(valueForXPosition(event.getX() - offset + thumbRect.width / 2));
                }
            }

            @Override
            public void mouseReleased(MouseEvent event) {
                if (dragging) {
                    mouseDragged(event);
                    slider.setValueIsAdjusting(false);
                }
                dragging = false;
                offset = 0;
            }
        };
    }

    @Override
    public void paintTrack(Graphics g) {
        Graphics2D g2d = (Graphics2D) g.create();
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        int top = trackRect.y + (trackRect.height - TRACK_HEIGHT) / 2;
        int startX = trackRect.x;
        int endX = trackRect.x + trackRect.width;
        int thumbX = thumbRect.x + thumbRect.width / 2;
        Color ink = UIManager.getColor("Label.foreground");
        g2d.setColor(unplayedTrackColor());
        g2d.fillRoundRect(startX, top, endX - startX, TRACK_HEIGHT, TRACK_HEIGHT, TRACK_HEIGHT);
        g2d.setColor(ink);
        if (slider.getComponentOrientation().isLeftToRight()) {
            g2d.fillRoundRect(startX, top, Math.max(0, thumbX - startX), TRACK_HEIGHT, TRACK_HEIGHT, TRACK_HEIGHT);
        } else {
            g2d.fillRoundRect(thumbX, top, Math.max(0, endX - thumbX), TRACK_HEIGHT, TRACK_HEIGHT, TRACK_HEIGHT);
        }
        g2d.dispose();
    }

    @Override
    public void paintThumb(Graphics g) {
        if (!slider.isEnabled()) return;
        Graphics2D g2d = (Graphics2D) g.create();
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        Rectangle thumb = thumbRect;
        g2d.setColor(UIManager.getColor("Label.foreground"));
        g2d.fillOval(thumb.x, thumb.y, thumb.width, thumb.height);
        g2d.dispose();
    }
}

static final class LoadingBar extends JProgressBar {
    private static final long serialVersionUID = 1L;

    LoadingBar() {
        setOpaque(false);
        setBorder(BorderFactory.createEmptyBorder());
        setBorderPainted(false);
        setPreferredSize(new Dimension(1, MinimalSliderUI.TRACK_HEIGHT));
        getAccessibleContext().setAccessibleName("Preparing playback");
    }

    @Override
    protected void paintComponent(Graphics graphics) {
        Graphics2D track = (Graphics2D) graphics.create();
        track.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        track.setColor(MinimalSliderUI.unplayedTrackColor());
        int height = getHeight();
        track.fillRoundRect(0, 0, getWidth(), height, height, height);
        track.dispose();

        // 主題仍負責繪製移動的區塊，整條滑軌使用播放器的底色。
        getUI().paint(graphics, this);
    }
}

static final class ProgressBar extends JSlider {
    private static final long serialVersionUID = 1L;

    private boolean dragging;
    private boolean updatingPlayback;
    private List<Double> loopMarkers = Collections.emptyList();

    ProgressBar(Runnable beginSeek, DoubleConsumer preview, DoubleConsumer seek) {
        super(0, 1000, 0);
        setUI(new MinimalSliderUI(this) {
            @Override
            public void paintTrack(Graphics g) {
                super.paintTrack(g);
                if (loopMarkers.isEmpty() || trackRect.width < 4) return;
                Graphics2D dots = (Graphics2D) g.create();
                dots.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                int top = trackRect.y + trackRect.height / 2 - 2;
                Color played = UIManager.getColor("Panel.background");
                Color upcoming = UIManager.getColor("Label.foreground");
                for (double fraction : loopMarkers) {
                    int value = (int) Math.round(fraction * slider.getMaximum());
                    int left = Math.max(trackRect.x, Math.min(xPositionForValue(value) - 2,
                            trackRect.x + trackRect.width - 4));
                    dots.setColor(value <= slider.getValue() ? played : upcoming);
                    dots.fillOval(left, top, 4, 4);
                }
                dots.dispose();
            }
        });
        setPreferredSize(new Dimension(1, 20));
        getAccessibleContext().setAccessibleName("Playback position");
        setSeekEnabled(false);
        addChangeListener(event -> {
            if (!isEnabled() || updatingPlayback) return;
            double fraction = (double) getValue() / getMaximum();
            if (getValueIsAdjusting()) {
                if (!dragging) beginSeek.run();
                dragging = true;
                preview.accept(fraction);
            } else {
                dragging = false;
                seek.accept(fraction);
            }
        });
    }

    void setSeekEnabled(boolean enabled) {
        setEnabled(enabled);
        if (!enabled) {
            dragging = false;
            setValueIsAdjusting(false);
        }
        setCursor(Cursor.getPredefinedCursor(enabled ? Cursor.HAND_CURSOR : Cursor.DEFAULT_CURSOR));
    }

    void setLoopMarkers(List<Double> markers) {
        loopMarkers = markers;
        repaint();
    }

    // 拖曳期間保留使用者選定的位置，並避免將進度更新誤認為跳轉。
    void setPlaybackValue(int value) {
        if (dragging) return;
        updatingPlayback = true;
        try {
            setValue(value);
        } finally {
            updatingPlayback = false;
        }
    }
}
}
