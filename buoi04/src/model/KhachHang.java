package model;

public class KhachHang extends Nguoi {
    private String sdt;
    private int diem;

    public KhachHang() {
    }

    public KhachHang(String ma, String ten, String sdt, int diem) {
        super(ma, ten);
        this.sdt = sdt;
        this.diem = diem;
        System.out.println("[KhachHang] khoi tao " + ma);
    }

    public String getSdt() { return sdt; }
    public int getDiem() { return diem; }

    @Override
    public String toString() {
        return super.toString() + " - " + sdt + " - " + diem + " diem";
    }
}
