package model;

public class KhachHang {
    public String ma;
    public String ten;
    public String sdt;
    public int diem;

    public KhachHang() {
    }

    public KhachHang(String ma, String ten, String sdt, int diem) {
        this.ma = ma;
        this.ten = ten;
        this.sdt = sdt;
        this.diem = diem;
    }

    public void inThongTin() {
        System.out.println(ma + " - " + ten + " - " + sdt + " - " + diem + " diem");
    }
}
