package test;

import ui.QuanLyQuanAnUI;

import javax.swing.UIManager;

/**
 * Buổi 8 — chạy thử cửa sổ chính QuanLyQuanAnUI (năm layout, menu, popup, bảng phiếu).
 * Chạy: java -cp out test.TestQuanLyQuanAnUI
 */
public class TestQuanLyQuanAnUI {

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
        } catch (Exception boQua) {
        }
        QuanLyQuanAnUI ui = new QuanLyQuanAnUI("Quan ly quan an");
        ui.showWindow();
    }
}
