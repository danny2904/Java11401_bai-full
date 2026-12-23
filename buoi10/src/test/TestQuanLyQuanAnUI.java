package test;

import ui.QuanLyQuanAnUI;

import javax.swing.UIManager;

/**
 * Buổi 10 — main của ứng dụng: mở cửa sổ QuanLyQuanAnUI (cây, bảng, form,
 * hai nút Lưu CSDL / Đọc CSDL gọi KhoCSDL).
 */
public class TestQuanLyQuanAnUI {

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
        } catch (Exception boQua) {
        }
        QuanLyQuanAnUI ui = new QuanLyQuanAnUI("Quản lý quán ăn — Quản lý món ăn");
        ui.showWindow();
    }
}
