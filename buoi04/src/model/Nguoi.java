package model;

public class Nguoi {
    protected String ma;
    protected String ten;

    public Nguoi() {
    }

    public Nguoi(String ma, String ten) {
        this.ma = ma;
        this.ten = ten;
        System.out.println("[Nguoi] khoi tao " + ma);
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
