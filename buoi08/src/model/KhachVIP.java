package model;

/**
 * Buổi 8 — khách VIP: giảm 10% trên tổng tiền phiếu, giamGia() trả 0.10.
 */
public class KhachVIP extends KhachHang {

    /** Tỉ lệ giảm của khách VIP. */
    public static final double TI_LE_GIAM = 0.10;

    public KhachVIP() {
    }

    public KhachVIP(String ma, String ten, String sdt, int diem) {
        super(ma, ten, sdt, diem);
    }

    @Override
    public double giamGia() {
        return TI_LE_GIAM;
    }

    @Override
    public String loaiKhach() {
        return "VIP";
    }
}
