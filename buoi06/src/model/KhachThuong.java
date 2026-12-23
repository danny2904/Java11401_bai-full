package model;

/**
 * Buổi 5, Bài tập 3 — khách thường: không giảm giá, giamGia() trả 0.0.
 */
public class KhachThuong extends KhachHang {

    public KhachThuong() {
    }

    public KhachThuong(String ma, String ten, String sdt) {
        super(ma, ten, sdt, 0);
    }

    @Override
    public double giamGia() {
        return 0.0;
    }
}
