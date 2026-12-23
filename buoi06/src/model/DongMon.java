package model;

/**
 * Buổi 6 — một dòng món trong phiếu gọi món.
 * donGia chép vào dòng ngay lúc gọi nên sửa giá thực đơn sau không làm sai phiếu cũ.
 * Chưa dùng: chưa học ghi tệp (Serializable) hay ngày giờ (LocalDateTime) nên để đơn giản.
 */
public class DongMon {
    private final String maMon;
    private final String tenMon;
    private final int soLuong;
    private final double donGia;

    public DongMon(String maMon, String tenMon, int soLuong, double donGia) {
        this.maMon = maMon;
        this.tenMon = tenMon;
        this.soLuong = soLuong;
        this.donGia = donGia;
    }

    public String getMaMon() { return maMon; }
    public String getTenMon() { return tenMon; }
    public int getSoLuong() { return soLuong; }
    public double getDonGia() { return donGia; }

    /** Thành tiền của dòng: số lượng nhân đơn giá. */
    public double getThanhTien() {
        return soLuong * donGia;
    }

    @Override
    public String toString() {
        return maMon + " - " + tenMon + " x" + soLuong + " - " + donGia + " = " + getThanhTien();
    }
}
