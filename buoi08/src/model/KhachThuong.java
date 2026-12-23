package model;

/**
 * Buổi 8 — khách thường: không giảm giá, giamGia() trả 0.0.
 */
public class KhachThuong extends KhachHang {

    public KhachThuong() {
    }

    public KhachThuong(String ma, String ten, String sdt) {
        super(ma, ten, sdt, 0);
    }

    public KhachThuong(String ma, String ten, String sdt, int diem) {
        super(ma, ten, sdt, diem);
    }

    @Override
    public double giamGia() {
        return 0.0;
    }

    @Override
    public String loaiKhach() {
        return "Thuong";
    }
}
