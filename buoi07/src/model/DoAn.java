package model;

/**
 * Buổi 7 — Đồ ăn: thêm phanLoai; tinhGia() trả đúng giá gốc.
 */
public class DoAn extends Mon {

    private String phanLoai = "suat";

    public DoAn() {
    }

    public DoAn(String ma, String ten, double giaGoc) {
        super(ma, ten, giaGoc);
    }

    public String getPhanLoai() {
        return phanLoai;
    }

    public void setPhanLoai(String phanLoai) {
        if (phanLoai == null || phanLoai.trim().isEmpty()) {
            System.out.println("Phan loai khong duoc rong");
            return;
        }
        this.phanLoai = phanLoai;
    }

    @Override
    public double tinhGia() {
        return getGiaGoc();
    }
}
