package model;

/**
 * Buổi 8 — lớp TRỪU TƯỢNG của khách hàng trong ứng dụng quản lý món ăn.
 *
 * Thuộc tính private (ma, ten, sdt, diem), getter/setter, constructor có và không đối số,
 * toString(). giamGia() là phương thức trừu tượng: KhachThuong và KhachVIP tự khai triển,
 * nên ArrayList<KhachHang> chứa được cả hai loại và vòng for gọi k.giamGia() ra đúng lớp con.
 */
public abstract class KhachHang {

    private String ma;
    private String ten;
    private String sdt;
    private int diem;

    public KhachHang() {
    }

    public KhachHang(String ma, String ten, String sdt, int diem) {
        this.ma = ma;
        this.ten = ten;
        this.sdt = sdt;
        this.diem = diem;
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

    public String getSdt() {
        return sdt;
    }

    public void setSdt(String sdt) {
        this.sdt = sdt;
    }

    public int getDiem() {
        return diem;
    }

    public void setDiem(int diem) {
        this.diem = diem;
    }

    /** Tỉ lệ giảm giá của khách: KhachThuong trả 0.0, KhachVIP trả 0.10. */
    public abstract double giamGia();

    /** Tên loại khách để in bảng phiếu (đa hình: lớp con trả tên riêng). */
    public abstract String loaiKhach();

    @Override
    public String toString() {
        return ma + " - " + ten + " - " + sdt + " - " + diem + " diem";
    }
}
