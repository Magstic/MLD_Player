package main;

import java.awt.EventQueue;

import javax.swing.PopupFactory;
import javax.swing.UIManager;

public final class SwingPlayer {
    private SwingPlayer() {
    }

    public static void main(String[] args) {
        final String[] launchArgs = args == null ? new String[0] : args.clone();
        installLookAndFeel();
        // 在 Swing 的畫面執行緒建立視窗，確保後續操作與畫面更新依序進行。
        EventQueue.invokeLater(() -> {
            PopupFactory.setSharedInstance(new SwingToolTipPopupFactory());
            new SwingPlayerController(launchArgs).show();
        });
    }

    private static void installLookAndFeel() {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {
            // 系統外觀無法載入時沿用 Swing 預設外觀。
        }
    }
}
