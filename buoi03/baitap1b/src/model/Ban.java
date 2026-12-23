package model;

public class Ban {
    public String maBan;
    public String khuVuc;
    public int sucChua;
    public boolean dangPhucVu;

    public Ban() {
    }

    public Ban(String maBan, String khuVuc, int sucChua) {
        this.maBan = maBan;
        this.khuVuc = khuVuc;
        this.sucChua = sucChua;
        this.dangPhucVu = false;
    }

    public void inThongTin() {
        System.out.println(maBan + " - " + khuVuc + " - " + sucChua + " - " + dangPhucVu);
    }
}
