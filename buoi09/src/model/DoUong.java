package model;

/**
 * Buổi 7 — Đồ uống: size S/M/L; tinhGia() nhân hệ số 1,0 (S) / 1,2 (M) / 1,5 (L) như buổi 5.
 */
public class DoUong extends Mon {

    private String size;

    public DoUong() {
        this.size = "M";
    }

    public DoUong(String ma, String ten, double giaGoc, String size) {
        super(ma, ten, giaGoc);
        setSize(size);
    }

    public String getSize() {
        return size;
    }

    /** Size chỉ nhận S, M hoặc L. */
    public void setSize(String size) {
        if (!"S".equals(size) && !"M".equals(size) && !"L".equals(size)) {
            System.out.println("Size chi nhan S, M hoac L");
            return;
        }
        this.size = size;
    }

    @Override
    public double tinhGia() {
        double heSo = "S".equals(size) ? 1.0 : "M".equals(size) ? 1.2 : 1.5;
        return getGiaGoc() * heSo;
    }
}
