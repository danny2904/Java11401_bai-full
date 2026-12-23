package model;

public class Mon {
    private String ma;
    private String ten;
    private double gia;
    private boolean conBan;

    public Mon() {
    }

    public Mon(String ma, String ten) {
        this(ma, ten, 0);
    }

    public Mon(String ma, String ten, double gia) {
        this.ma = ma;
        setTen(ten);
        setGia(gia);
        this.conBan = true;
    }

    public String getMa() { return ma; }
    public String getTen() { return ten; }
    public double getGia() { return gia; }
    public boolean isConBan() { return conBan; }

    public void setTen(String ten) {
        if (ten == null || ten.trim().isEmpty()) {
            System.out.println("Ten khong duoc rong");
            return;
        }
        this.ten = ten;
    }

    public void setGia(double gia) {
        if (gia <= 0) {
            System.out.println("Gia phai lon hon 0");
            return;
        }
        this.gia = gia;
    }

    public void setConBan(boolean conBan) { this.conBan = conBan; }

    public void inThongTin() {
        System.out.println(getMa() + " - " + getTen() + " - " + getGia() + " - " + isConBan());
    }

    @Override
    public String toString() {
        return ma + " - " + ten + " - " + gia;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Mon)) return false;
        Mon khac = (Mon) o;
        return ma != null && ma.equals(khac.ma);
    }
}
