package model;

/**
 * Buổi 8 — lớp trừu tượng của khách hàng: mã, tên, số điện thoại, điểm.
 * giamGia() trừu tượng để KhachThuong (0%) và KhachVIP (10%) tự khai triển.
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

    /** Mức giảm giá của khách: KhachThuong trả 0.0, KhachVIP trả 0.10. */
    public abstract double giamGia();

    @Override
    public String toString() {
        return ma + " - " + ten + " - " + sdt + " - " + diem + " diem";
    }
}
