package model;

/**
 * Buổi 6, Bài tập 5 — hoá đơn đã đổi sang mẫu Strategy.
 * HoaDon giữ một ChinhSachGiamGia (giao diện), mặc định khách thường 0%;
 * setChinhSach(...) đổi chính sách lúc chạy: khách thường, VIP hay giờ vàng.
 * giamGia() = chinhSach.giamGia(this); thanhTien() = tongTien - giamGia().
 */
public class HoaDon {
    private double tongTien;
    private ChinhSachGiamGia chinhSach = new KhachThuongGiamGia();

    public HoaDon() {
    }

    public HoaDon(double tongTien) {
        this.tongTien = tongTien;
    }

    public HoaDon(double tongTien, ChinhSachGiamGia chinhSach) {
        this.tongTien = tongTien;
        this.chinhSach = chinhSach;
    }

    public double getTongTien() { return tongTien; }
    public ChinhSachGiamGia getChinhSach() { return chinhSach; }

    public void setTongTien(double tongTien) { this.tongTien = tongTien; }

    public void setChinhSach(ChinhSachGiamGia chinhSach) {
        this.chinhSach = chinhSach;
    }

    /** Tiền giảm của hoá đơn theo chính sách đang gắn. */
    public double giamGia() {
        return chinhSach.giamGia(this);
    }

    /** Tiền khách phải trả sau giảm giá. */
    public double thanhTien() {
        return tongTien - giamGia();
    }

    @Override
    public String toString() {
        return "Hoa don: tong " + tongTien + " - giam " + giamGia() + " - thanh tien " + thanhTien();
    }
}
