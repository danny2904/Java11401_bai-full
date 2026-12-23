package model;

/**
 * Buổi 5, Bài tập 3 — hoá đơn của một khách: thanhTien() = tongTien * (1 - khach.giamGia()).
 * (Buổi 6 sẽ đổi sang mẫu Strategy với interface ChinhSachGiamGia.)
 */
public class HoaDon {
    private double tongTien;
    private KhachHang khach;

    public HoaDon() {
    }

    public HoaDon(double tongTien, KhachHang khach) {
        this.tongTien = tongTien;
        this.khach = khach;
    }

    public double getTongTien() { return tongTien; }
    public KhachHang getKhach() { return khach; }

    public void setTongTien(double tongTien) { this.tongTien = tongTien; }
    public void setKhach(KhachHang khach) { this.khach = khach; }

    /** Tiền khách phải trả sau khi trừ mức giảm của loại khách. */
    public double thanhTien() {
        double giam = khach == null ? 0 : khach.giamGia();
        return tongTien * (1 - giam);
    }

    @Override
    public String toString() {
        double giam = khach == null ? 0 : khach.giamGia();
        return "Hoa don: tong " + tongTien + " - giam " + (giam * 100) + "% - thanh tien " + thanhTien();
    }
}
