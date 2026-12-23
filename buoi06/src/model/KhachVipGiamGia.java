package model;

/**
 * Buổi 6, Bài tập 5 — chính sách khách VIP: giảm 10% tổng tiền hoá đơn.
 */
public class KhachVipGiamGia implements ChinhSachGiamGia {

    @Override
    public double giamGia(HoaDon hoaDon) {
        return hoaDon.getTongTien() * 0.10;
    }
}
