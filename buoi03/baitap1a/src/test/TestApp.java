package test;

import model.*;

public class TestApp {
    public static void main(String[] args) {
        Mon m = new Mon();
        m.ma = "M01";
        m.ten = "Phin sua";
        m.gia = 25000;
        m.conBan = true;

        KhachHang k = new KhachHang();
        k.ma = "K01";
        k.ten = "An";
        k.sdt = "0900000001";
        k.diem = 20;

        Ban b = new Ban();
        b.maBan = "B01";
        b.khuVuc = "san vuon";
        b.sucChua = 4;
        b.dangPhucVu = false;

        m.inThongTin();
        k.inThongTin();
        b.inThongTin();
    }
}
