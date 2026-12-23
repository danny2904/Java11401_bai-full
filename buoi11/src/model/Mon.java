package model;

import java.text.DecimalFormat;
import java.util.ArrayList;

/**
 * Buổi 5–10 — lớp trừu tượng của một món trong ứng dụng quản lý món ăn.
 * Thuộc tính private + getter/setter, hai constructor, toString() một dòng ba cột;
 * tinhGia() trừu tượng để DoAn giữ giá gốc còn DoUong nhân hệ số size.
 */
public abstract class Mon implements Comparable<Mon> {

    /** Định dạng tiền dùng chung: 45000 -> 45.000. */
    public static final DecimalFormat TIEN = new DecimalFormat("#,###");

    /** Hệ số size của đồ uống (DoUong dùng). */
    public static final double HE_SO_S = 1.0;
    public static final double HE_SO_M = 1.2;
    public static final double HE_SO_L = 1.5;

    private String ma;
    private String ten;
    private double giaGoc;
    private boolean conBan;

    public Mon() {
    }

    public Mon(String ma, String ten, double giaGoc) {
        this(ma, ten, giaGoc, true);
    }

    public Mon(String ma, String ten, double giaGoc, boolean conBan) {
        this.ma = ma;
        this.ten = ten;
        this.giaGoc = giaGoc;
        this.conBan = conBan;
    }

    public String getMa() {
        return ma;
    }

    public void setMa(String ma) {
        this.ma = ma;
    }

    public String getTen() {
        return ten;
    }

    public void setTen(String ten) {
        this.ten = ten;
    }

    public double getGiaGoc() {
        return giaGoc;
    }

    public void setGiaGoc(double giaGoc) {
        if (giaGoc <= 0) {
            System.out.println("Gia phai lon hon 0");
            return;
        }
        this.giaGoc = giaGoc;
    }

    public boolean isConBan() {
        return conBan;
    }

    public void setConBan(boolean conBan) {
        this.conBan = conBan;
    }

    /** Giá bán thật của món: DoAn giữ giá gốc, DoUong nhân hệ số size. */
    public abstract double tinhGia();

    /** Một dòng ba cột cách nhau bằng tab — in thẳng bằng System.out.println(m). */
    @Override
    public String toString() {
        return ma + "\t" + ten + "\t" + tinhGia();
    }

    /** Sắp xếp theo giá bán (Collections.sort): món rẻ hơn đứng trước. */
    @Override
    public int compareTo(Mon o) {
        return Double.compare(this.tinhGia(), o.tinhGia());
    }

    /** Dữ liệu mẫu 12 món (8 đồ ăn, 4 đồ uống, M03 ngừng bán) — dùng cho fakeData() của các cửa sổ. */
    public static ArrayList<Mon> danhSachMau() {
        ArrayList<Mon> ds = new ArrayList<Mon>();
        ds.add(new DoAn("M01", "Phở bò", 45000));
        ds.add(new DoAn("M02", "Cơm rang dương châu", 55000));
        ds.add(new DoAn("M03", "Cơm cháy chà bông", 60000));
        ds.add(new DoAn("M04", "Gỏi cuốn tôm thịt", 30000));
        ds.add(new DoAn("M05", "Khoai tây chiên", 25000));
        ds.add(new DoAn("M06", "Đùi gà chiên", 40000));
        ds.add(new DoAn("M07", "Bún chả Hà Nội", 50000));
        ds.add(new DoAn("M08", "Cháo sườn", 35000));
        ds.add(new DoUong("U01", "Phin sữa đá", 25000, "M"));
        ds.add(new DoUong("U02", "Trà đào cam sả", 30000, "M"));
        ds.add(new DoUong("U03", "Nước ép cam", 35000, "L"));
        ds.add(new DoUong("U04", "Soda chanh", 22000, "S"));
        ds.get(2).setConBan(false);   // M03 đã ngừng bán
        return ds;
    }
}
