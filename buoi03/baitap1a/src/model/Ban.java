package model;

public class Ban {
    public String maBan;
    public String khuVuc;
    public int sucChua;
    public boolean dangPhucVu;

    public void inThongTin() {
        System.out.println(maBan + " - " + khuVuc + " - " + sucChua + " - " + dangPhucVu);
    }
}
