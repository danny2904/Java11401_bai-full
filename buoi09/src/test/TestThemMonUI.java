package test;

import ui.ThemMonUI;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

/**
 * Buổi 7 — chạy thử cửa sổ ThemMonUI.
 * Chạy: java -cp out test.TestThemMonUI
 */
public class TestThemMonUI {

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
        } catch (Exception boQua) {
        }
        SwingUtilities.invokeLater(() -> new ThemMonUI().setVisible(true));
    }
}
