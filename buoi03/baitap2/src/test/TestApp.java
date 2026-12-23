package test;

import model.*;

public class TestApp {
    public static void main(String[] args) {
        Mon m = new Mon("M01", "Phin sua", 25000);
        KhachHang k = new KhachHang("K01", "An", "0900000001", 20);
        Ban b = new Ban("B01", "san vuon", 4);

        m.setGia(-5);
        k.setSdt("09012345");
        b.setSucChua(0);

        m.inThongTin();
        k.inThongTin();
        b.inThongTin();
    }
}
