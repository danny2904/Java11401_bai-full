package model;

/**
 * Buổi 4–5 — lớp con của Mon cho đồ ăn: giá tính theo suất, bằng đúng giá gốc.
 */
public class DoAn extends Mon {

    public DoAn() {
    }

    public DoAn(String ma, String ten, double giaGoc) {
        super(ma, ten, giaGoc);
    }

    @Override
    public double tinhGia() {
        return getGiaGoc();
    }
}
