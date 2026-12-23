package model;

/**
 * Buổi 8 — khách VIP: giảm 10% trên tổng tiền, giamGia() trả 0.10.
 */
public class KhachVIP extends KhachHang {

    public KhachVIP() {
    }

    public KhachVIP(String ma, String ten, String sdt, int diem) {
        super(ma, ten, sdt, diem);
    }

    @Override
    public double giamGia() {
        return PhieuGoiMon.TI_LE_GIAM_VIP;
    }
}
