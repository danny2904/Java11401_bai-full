package model;

/**
 * Buổi 9–10 — bàn của quán ăn: số bàn, khu vực (trong nhà / sân vườn), sức chứa, đang phục vụ.
 */
public class Ban {

    private String soBan;
    private String khuVuc;
    private int sucChua;
    private boolean dangPhucVu;

    public Ban() {
    }

    public Ban(String soBan, String khuVuc, int sucChua) {
        this.soBan = soBan;
        this.khuVuc = khuVuc;
        this.sucChua = sucChua;
        this.dangPhucVu = false;
    }

    public String getSoBan() {
        return soBan;
    }

    public void setSoBan(String soBan) {
        this.soBan = soBan;
    }

    public String getKhuVuc() {
        return khuVuc;
    }

    public void setKhuVuc(String khuVuc) {
        this.khuVuc = khuVuc;
    }

    public int getSucChua() {
        return sucChua;
    }

    public void setSucChua(int sucChua) {
        this.sucChua = sucChua;
    }

    public boolean isDangPhucVu() {
        return dangPhucVu;
    }

    public void setDangPhucVu(boolean dangPhucVu) {
        this.dangPhucVu = dangPhucVu;
    }

    @Override
    public String toString() {
        return soBan + " - " + khuVuc + " - " + sucChua + " cho";
    }
}
