package model;

public class Mon {
    public String ma;
    public String ten;
    public double gia;
    public boolean conBan;

    public Mon(String ma, String ten) {
        this(ma, ten, 0);
    }

    public Mon(String ma, String ten, double gia) {
        this.ma = ma;
        this.ten = ten;
        this.gia = gia;
        this.conBan = true;
    }

    public void inThongTin() {
        System.out.println(ma + " - " + ten + " - " + gia + " - " + conBan);
    }
}
