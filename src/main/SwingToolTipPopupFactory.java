package main;

import java.awt.Component;
import java.awt.Dimension;
import java.awt.GraphicsConfiguration;
import java.awt.Insets;
import java.awt.MouseInfo;
import java.awt.Point;
import java.awt.PointerInfo;
import java.awt.Rectangle;
import java.awt.Toolkit;

import javax.swing.JToolTip;
import javax.swing.JPopupMenu;
import javax.swing.Popup;
import javax.swing.PopupFactory;
import javax.swing.SwingUtilities;

/** 為原生的懸浮提示留出游標空間。 */
final class SwingToolTipPopupFactory extends PopupFactory {
    private static final int CURSOR_GAP = 24;

    @Override
    public Popup getPopup(Component owner, Component contents, int x, int y) {
        if (contents instanceof JToolTip && owner != null && owner.isShowing()) {
            PointerInfo mouse = MouseInfo.getPointerInfo();
            if (mouse != null) {
                Point pointer = mouse.getLocation();
                Rectangle ownerBounds = new Rectangle(owner.getLocationOnScreen(), owner.getSize());
                if (ownerBounds.contains(pointer)) {
                    GraphicsConfiguration screen = mouse.getDevice().getDefaultConfiguration();
                    Rectangle area = screen.getBounds();
                    Insets insets = Toolkit.getDefaultToolkit().getScreenInsets(screen);
                    area.x += insets.left;
                    area.y += insets.top;
                    area.width -= insets.left + insets.right;
                    area.height -= insets.top + insets.bottom;
                    Component menu = SwingUtilities.getAncestorOfClass(JPopupMenu.class, owner);
                    Rectangle menuBounds = menu == null ? null : new Rectangle(menu.getLocationOnScreen(), menu.getSize());
                    Point location = location(area, pointer, contents.getPreferredSize(), menuBounds);
                    return super.getPopup(owner, contents, location.x, location.y);
                }
            }
        }
        return super.getPopup(owner, contents, x, y);
    }

    static Point location(Rectangle area, Point pointer, Dimension tip, Rectangle menu) {
        int maxX = Math.max(area.x, area.x + area.width - tip.width);
        int maxY = Math.max(area.y, area.y + area.height - tip.height);
        if (menu != null) {
            // 提示離開整個下拉清單，讓游標移到其他列時仍能觸發更新。
            int menuX = clamp(menu.x, area.x, maxX);
            int menuY = clamp(menu.y, area.y, maxY);
            int rightOfMenu = menu.x + menu.width + CURSOR_GAP;
            int leftOfMenu = menu.x - CURSOR_GAP - tip.width;
            int aboveMenu = menu.y - CURSOR_GAP - tip.height;
            int belowMenu = menu.y + menu.height + CURSOR_GAP;
            if (rightOfMenu <= maxX) return new Point(rightOfMenu, menuY);
            if (leftOfMenu >= area.x) return new Point(leftOfMenu, menuY);
            if (aboveMenu >= area.y) return new Point(menuX, aboveMenu);
            if (belowMenu <= maxY) return new Point(menuX, belowMenu);
        }
        int right = pointer.x + CURSOR_GAP;
        int left = pointer.x - CURSOR_GAP - tip.width;
        int above = pointer.y - CURSOR_GAP - tip.height;
        int below = pointer.y + CURSOR_GAP;
        int x = clamp(right, area.x, maxX);
        // 優先放在游標上方。上、下都放不下的長提示才移到側邊。
        if (above >= area.y) return new Point(x, above);
        if (below <= maxY) return new Point(x, below);
        int centeredY = clamp(pointer.y - tip.height / 2, area.y, maxY);
        if (right <= maxX) return new Point(right, centeredY);
        if (left >= area.x) return new Point(left, centeredY);
        return new Point(x, clamp(below, area.y, maxY));
    }

    private static int clamp(int value, int min, int max) {
        return Math.max(min, Math.min(value, max));
    }
}
