package model;

/**
 * Buổi 8 — một dòng trong phiếu gọi món.
 * donGia chép vào dòng ngay lúc gọi món nên sau này sửa giá trong thực đơn
 * không làm sai phiếu cũ. Số lượng phải lớn hơn 0.
 */
public class DongMon {

    private String maMon;
    private String tenMon;
    private int soLuong;
    private double donGia;
    private String ghiChu;

    public DongMon() {
    }

    public DongMon(String maMon, String tenMon, int soLuong, double donGia, String ghiChu) {
        this.maMon = maMon;
        this.tenMon = tenMon;
        setSoLuong(soLuong);
        setDonGia(donGia);
        this.ghiChu = ghiChu;
    }

    public String getMaMon() {
        return maMon;
    }

    public void setMaMon(String maMon) {
        this.maMon = maMon;
    }

    public String getTenMon() {
        return tenMon;
    }

    public void setTenMon(String tenMon) {
        this.tenMon = tenMon;
    }

    public int getSoLuong() {
        return soLuong;
    }

    /** Số lượng phải lớn hơn 0; sai thì ném IllegalArgumentException. */
    public void setSoLuong(int soLuong) {
        if (soLuong <= 0) {
            throw new IllegalArgumentException("So luong phai lon hon 0");
        }
        this.soLuong = soLuong;
    }

    public double getDonGia() {
        return donGia;
    }

    public void setDonGia(double donGia) {
        if (donGia < 0) {
            throw new IllegalArgumentException("Don gia khong duoc am");
        }
        this.donGia = donGia;
    }

    public String getGhiChu() {
        return ghiChu;
    }

    public void setGhiChu(String ghiChu) {
        this.ghiChu = ghiChu;
    }

    /** Thành tiền của dòng: số lượng nhân đơn giá. */
    public double getThanhTien() {
        return soLuong * donGia;
    }

    @Override
    public String toString() {
        return maMon + " - " + tenMon + " x" + soLuong + " - " + donGia
                + (ghiChu == null || ghiChu.isEmpty() ? "" : " (" + ghiChu + ")");
    }
}
