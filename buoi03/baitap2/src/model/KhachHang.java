package model;

public class KhachHang {
    private String ma;
    private String ten;
    private String sdt;
    private int diem;

    public KhachHang() {
    }

    public KhachHang(String ma, String ten, String sdt, int diem) {
        this.ma = ma;
        setTen(ten);
        setSdt(sdt);
        setDiem(diem);
    }

    public String getMa() { return ma; }
    public String getTen() { return ten; }
    public String getSdt() { return sdt; }
    public int getDiem() { return diem; }

    public void setTen(String ten) {
        if (ten == null || ten.trim().isEmpty()) {
            System.out.println("Ten khong duoc rong");
            return;
        }
        this.ten = ten;
    }

    public void setSdt(String sdt) {
        if (sdt == null || !sdt.matches("\\d{10}")) {
            System.out.println("SDT phai du 10 chu so");
            return;
        }
        this.sdt = sdt;
    }

    public void setDiem(int diem) {
        if (diem < 0) {
            System.out.println("Diem khong am");
            return;
        }
        this.diem = diem;
    }

    public void inThongTin() {
        System.out.println(getMa() + " - " + getTen() + " - " + getSdt() + " - " + getDiem() + " diem");
    }
}
