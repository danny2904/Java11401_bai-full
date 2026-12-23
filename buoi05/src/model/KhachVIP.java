package model;

/**
 * Buổi 5, Bài tập 3 — khách VIP: giảm 10% trên tổng tiền, giamGia() trả 0.10.
 */
public class KhachVIP extends KhachHang {

    public KhachVIP() {
    }

    public KhachVIP(String ma, String ten, String sdt, int diem) {
        super(ma, ten, sdt, diem);
    }

    @Override
    public double giamGia() {
        return 0.10;
    }
}
