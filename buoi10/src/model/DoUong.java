package model;

/**
 * Buổi 4–5 — lớp con của Mon cho đồ uống: có size S/M/L, hệ số 1,0 / 1,2 / 1,5.
 */
public class DoUong extends Mon {

    private String size;

    public DoUong() {
    }

    public DoUong(String ma, String ten, double giaGoc, String size) {
        super(ma, ten, giaGoc);
        this.size = size;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    @Override
    public double tinhGia() {
        double heSo = "S".equals(size) ? HE_SO_S : "M".equals(size) ? HE_SO_M : HE_SO_L;
        return getGiaGoc() * heSo;
    }
}
