package model;

/**
 * Buổi 4 — lớp cha của KhachHang và NhanVien (ma, ten). Giữ từ buổi 4, buổi 5 không sửa.
 */
public class Nguoi {
    protected String ma;
    protected String ten;

    public Nguoi() {
    }

    public Nguoi(String ma, String ten) {
        this.ma = ma;
        this.ten = ten;
    }

    public String getMa() { return ma; }
    public String getTen() { return ten; }

    public void inTen() {
        System.out.println("Ten: " + ten);
    }

    @Override
    public String toString() {
        return ma + " - " + ten;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Nguoi)) return false;
        Nguoi khac = (Nguoi) o;
        return ma != null && ma.equals(khac.ma);
    }
}
