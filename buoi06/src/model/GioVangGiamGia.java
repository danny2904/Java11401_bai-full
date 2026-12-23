package model;

/**
 * Buổi 6, Bài tập 5 — chính sách giờ vàng (14 đến 16 giờ): giảm 15% tổng tiền hoá đơn.
 */
public class GioVangGiamGia implements ChinhSachGiamGia {

    @Override
    public double giamGia(HoaDon hoaDon) {
        return hoaDon.getTongTien() * 0.15;
    }
}
