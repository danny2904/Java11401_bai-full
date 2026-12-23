package model;

public class DoAn extends Mon {
    private String phanLoai;

    public DoAn() {
    }

    public DoAn(String ma, String ten, double giaGoc) {
        super(ma, ten, giaGoc, true);
        this.phanLoai = "do an";
        System.out.println("[DoAn] khoi tao " + ma);
    }

    public DoAn(String ma, String ten, double giaGoc, String phanLoai) {
        super(ma, ten, giaGoc, true);
        this.phanLoai = phanLoai;
    }

    public String getPhanLoai() { return phanLoai; }

    @Override
    public String toString() {
        return super.toString() + " - " + phanLoai;
    }
}
