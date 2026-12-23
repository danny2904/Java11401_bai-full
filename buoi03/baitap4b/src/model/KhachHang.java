package model;

public class KhachHang {
    private static int dem = 0;
    private String ma;
    private String ten;
    private String sdt;
    private int diem;

    public KhachHang() {
        dem++;
    }

    public KhachHang(String ma, String ten, String sdt, int diem) {
        dem++;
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

    public static int getDem() {
        return dem;
    }

    public void inThongTin() {
        System.out.println(getMa() + " - " + getTen() + " - " + getSdt() + " - " + getDiem() + " diem");
    }

    @Override
    public String toString() {
        return ma + " - " + ten + " - " + sdt + " - " + diem + " diem";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof KhachHang)) return false;
        KhachHang khac = (KhachHang) o;
        return ma != null && ma.equals(khac.ma);
    }
}
