package model;

import java.text.DecimalFormat;

/**
 * Buổi 7 — lớp trừu tượng Mon của ứng dụng quản lý món ăn (đúng hướng buổi 5).
 *
 * Bốn thuộc tính private: ma, ten (String); giaGoc (double); conBan (boolean).
 * Getter cho từng thuộc tính; setter kiểm tra ràng buộc: dữ liệu sai thì in thông báo
 * và GIỮ giá trị cũ (cùng cách chọn ở buổi 3). Constructor gọi setter ngay.
 * tinhGia() là phương thức trừu tượng: DoAn trả giá gốc, DoUong nhân hệ số size.
 */
public abstract class Mon {

    /** Định dạng tiền dùng chung khi in giá: 45000 -> 45,000. */
    public static final DecimalFormat TIEN = new DecimalFormat("#,###");

    private String ma;
    private String ten;
    private double giaGoc;
    private boolean conBan;

    public Mon() {
        this.conBan = true;
    }

    public Mon(String ma, String ten, double giaGoc) {
        setMa(ma);
        setTen(ten);
        setGiaGoc(giaGoc);
        this.conBan = true;
    }

    public String getMa() {
        return ma;
    }

    public String getTen() {
        return ten;
    }

    public double getGiaGoc() {
        return giaGoc;
    }

    public boolean isConBan() {
        return conBan;
    }

    /** Mã món không được rỗng. */
    public void setMa(String ma) {
        if (ma == null || ma.trim().isEmpty()) {
            System.out.println("Ma mon khong duoc rong");
            return;
        }
        this.ma = ma.trim();
    }

    /** Tên món không được rỗng. */
    public void setTen(String ten) {
        if (ten == null || ten.trim().isEmpty()) {
            System.out.println("Ten mon khong duoc rong");
            return;
        }
        this.ten = ten.trim();
    }

    /** Giá gốc phải lớn hơn 0. */
    public void setGiaGoc(double giaGoc) {
        if (giaGoc <= 0) {
            System.out.println("Gia goc phai lon hon 0");
            return;
        }
        this.giaGoc = giaGoc;
    }

    public void setConBan(boolean conBan) {
        this.conBan = conBan;
    }

    /** Giá bán của một món — mỗi lớp con tự tính. */
    public abstract double tinhGia();

    /** Một dòng món cho areaThucDon. */
    @Override
    public String toString() {
        return ma + " - " + ten + " - " + TIEN.format(tinhGia()) + " d"
                + (conBan ? "" : " - ngung ban");
    }

    /** Hai món trùng nhau khi cùng mã. */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Mon)) return false;
        Mon khac = (Mon) o;
        return ma != null && ma.equals(khac.ma);
    }

    @Override
    public int hashCode() {
        return ma == null ? 0 : ma.hashCode();
    }
}
