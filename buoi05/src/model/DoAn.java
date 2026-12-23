package model;

/**
 * Buổi 4–5 — đồ ăn: bán theo suất, tinhGia() bằng đúng giá gốc.
 * Buổi 5, Bài tập 2: cài tinhGia() để lớp DoAn không còn trừu tượng.
 */
public class DoAn extends Mon {
    private String phanLoai;

    public DoAn() {
    }

    public DoAn(String ma, String ten, double giaGoc) {
        this(ma, ten, giaGoc, "do an");
    }

    public DoAn(String ma, String ten, double giaGoc, String phanLoai) {
        super(ma, ten, giaGoc, true);
        this.phanLoai = phanLoai;
    }

    public String getPhanLoai() { return phanLoai; }

    @Override
    public double tinhGia() {
        return giaGoc;
    }

    @Override
    public String toString() {
        return super.toString() + " - " + phanLoai;
    }
}
