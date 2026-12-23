package model;

/**
 * Buổi 5, Bài tập 3 — lớp trừu tượng của khách hàng.
 * Kế thừa Nguoi (ma, ten), thêm sdt, diem; giamGia() để KhachThuong, KhachVIP tự cài.
 * implements HienThi: hienThi() in thông tin kèm mức giảm dạng phần trăm (gọi giamGia() của lớp con).
 */
public abstract class KhachHang extends Nguoi implements HienThi {
    private String sdt;
    private int diem;

    public KhachHang() {
    }

    public KhachHang(String ma, String ten, String sdt, int diem) {
        super(ma, ten);
        this.sdt = sdt;
        this.diem = diem;
    }

    public String getSdt() { return sdt; }
    public int getDiem() { return diem; }

    public void setSdt(String sdt) { this.sdt = sdt; }
    public void setDiem(int diem) { this.diem = diem; }

    /** Mức giảm giá của khách: KhachThuong trả 0.0, KhachVIP trả 0.10. */
    public abstract double giamGia();

    @Override
    public void hienThi() {
        System.out.println(toString() + " - giam " + String.format("%.0f%%", giamGia() * 100));
    }

    @Override
    public String toString() {
        return super.toString() + " - " + sdt + " - " + diem + " diem";
    }
}
