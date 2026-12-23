package model;

public class Mon {
    protected String ma;
    protected String ten;
    protected double giaGoc;
    protected boolean conBan;

    public Mon() {
    }

    public Mon(String ma, String ten, double giaGoc, boolean conBan) {
        this.ma = ma;
        this.ten = ten;
        this.giaGoc = giaGoc;
        this.conBan = conBan;
        System.out.println("[Mon] khoi tao " + ma);
    }

    public String getMa() { return ma; }
    public String getTen() { return ten; }
    public double getGiaGoc() { return giaGoc; }
    public boolean isConBan() { return conBan; }

    public void inMon() {
        System.out.println("Mon: " + ma + " - " + ten);
    }

    // --- Bai tap 4: nap chong (overload) inGia ---
    public void inGia() {
        System.out.println("Gia goc: " + giaGoc);
    }

    public void inGia(double heSo) {
        System.out.println("Gia sau he so " + heSo + ": " + (giaGoc * heSo));
    }

    public void inGia(String nhan) {
        System.out.println(nhan + ": " + giaGoc);
    }

    @Override
    public String toString() {
        return ma + " - " + ten + " - " + giaGoc;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Mon)) return false;
        Mon khac = (Mon) o;
        return ma != null && ma.equals(khac.ma);
    }
}
