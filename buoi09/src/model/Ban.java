package model;

/**
 * Bàn của quán ăn — lớp giữ từ buổi 3–4, buổi 9 dùng lại để dựng nhánh Bàn trên cayThucDon.
 * Khu vực để không dấu: "trong nha" / "san vuon" (cây trên giao diện hiện "Trong nha" / "San vuon").
 */
public class Ban {

    private static final int SO_CHO_MAC_DINH = 2;
    private String maBan;
    private String khuVuc;
    private int sucChua;
    private boolean dangPhucVu;

    public Ban() {
        this("B00", "trong nha", SO_CHO_MAC_DINH);
    }

    public Ban(String maBan, String khuVuc, int sucChua) {
        this.maBan = maBan;
        this.khuVuc = khuVuc;
        this.sucChua = sucChua;
        this.dangPhucVu = false;
    }

    public String getMaBan() {
        return maBan;
    }

    public String getKhuVuc() {
        return khuVuc;
    }

    public int getSucChua() {
        return sucChua;
    }

    public boolean isDangPhucVu() {
        return dangPhucVu;
    }

    public void setDangPhucVu(boolean dangPhucVu) {
        this.dangPhucVu = dangPhucVu;
    }

    @Override
    public String toString() {
        return maBan + " - " + khuVuc + " - " + sucChua + " cho";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Ban)) return false;
        Ban khac = (Ban) o;
        return maBan != null && maBan.equals(khac.maBan);
    }

    @Override
    public int hashCode() {
        return maBan == null ? 0 : maBan.hashCode();
    }
}
