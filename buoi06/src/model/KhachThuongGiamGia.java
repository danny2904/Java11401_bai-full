package model;

/**
 * Buổi 6, Bài tập 5 — chính sách khách thường: giảm 0%.
 */
public class KhachThuongGiamGia implements ChinhSachGiamGia {

    @Override
    public double giamGia(HoaDon hoaDon) {
        return 0;
    }
}
