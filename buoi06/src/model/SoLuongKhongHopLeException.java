package model;

/**
 * Buổi 6, Bài tập 1 — ném khi số lượng món không dương (soLuong <= 0).
 */
public class SoLuongKhongHopLeException extends QuanAnException {

    public SoLuongKhongHopLeException(int soLuong) {
        super("So luong khong hop le: " + soLuong);
    }
}
