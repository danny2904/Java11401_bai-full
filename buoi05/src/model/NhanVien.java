package model;

/**
 * Buổi 4 — nhân viên của quán: thêm ca làm việc. Giữ từ buổi 4, buổi 5 không sửa.
 */
public class NhanVien extends Nguoi {
    private String ca;

    public NhanVien() {
    }

    public NhanVien(String ma, String ten, String ca) {
        super(ma, ten);
        this.ca = ca;
    }

    public String getCa() { return ca; }

    @Override
    public String toString() {
        return super.toString() + " - " + ca;
    }
}
