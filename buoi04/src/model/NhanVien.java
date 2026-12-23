package model;

public class NhanVien extends Nguoi {
    private String ca;

    public NhanVien() {
    }

    public NhanVien(String ma, String ten, String ca) {
        super(ma, ten);
        this.ca = ca;
        System.out.println("[NhanVien] khoi tao " + ma);
    }

    public String getCa() { return ca; }

    @Override
    public String toString() {
        return super.toString() + " - " + ca;
    }
}
