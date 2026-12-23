package model;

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
        setKhuVuc(khuVuc);
        setSucChua(sucChua);
        this.dangPhucVu = false;
    }

    public String getMaBan() { return maBan; }
    public String getKhuVuc() { return khuVuc; }
    public int getSucChua() { return sucChua; }
    public boolean isDangPhucVu() { return dangPhucVu; }

    public void setKhuVuc(String khuVuc) {
        if (khuVuc == null || khuVuc.trim().isEmpty()) {
            System.out.println("Khu vuc khong duoc rong");
            return;
        }
        this.khuVuc = khuVuc;
    }

    public void setSucChua(int sucChua) {
        if (sucChua <= 0) {
            System.out.println("Suc chua phai lon hon 0");
            return;
        }
        this.sucChua = sucChua;
    }

    public void setDangPhucVu(boolean dangPhucVu) { this.dangPhucVu = dangPhucVu; }

    public void inThongTin() {
        System.out.println(getMaBan() + " - " + getKhuVuc() + " - " + getSucChua() + " - " + isDangPhucVu());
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
}
