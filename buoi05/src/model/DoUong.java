package model;

/**
 * Buổi 4–5 — đồ uống: có size S / M / L, hệ số 1,0 / 1,2 / 1,5.
 * Buổi 5, Bài tập 2: tinhGia() = giaGoc x heSoSize().
 */
public class DoUong extends Mon {
    private String size;

    public DoUong() {
    }

    public DoUong(String ma, String ten, double giaGoc, String size) {
        super(ma, ten, giaGoc, true);
        this.size = size;
    }

    public String getSize() { return size; }
    public void setSize(String size) { this.size = size; }

    /** Hệ số theo size: S 1,0 — M 1,2 — L 1,5. Size khác S, M thì tính 1,5. */
    public double heSoSize() {
        if ("S".equals(size)) return 1.0;
        if ("M".equals(size)) return 1.2;
        return 1.5;
    }

    @Override
    public double tinhGia() {
        return giaGoc * heSoSize();
    }

    @Override
    public String toString() {
        return super.toString() + " - " + size;
    }

    @Override
    public void inGia() {
        System.out.println("Gia goc (" + size + "): " + giaGoc);
    }
}
