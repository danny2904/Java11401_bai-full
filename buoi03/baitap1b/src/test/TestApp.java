package test;

import model.*;

public class TestApp {
    public static void main(String[] args) {
        Mon m1 = new Mon("M01", "Phin sua", 25000);
        Mon m2 = new Mon("M02", "Tra dao");
        KhachHang k = new KhachHang("K01", "An", "0900000001", 20);
        Ban b = new Ban("B01", "san vuon", 4);

        m1.inThongTin();
        m2.inThongTin();
        k.inThongTin();
        b.inThongTin();
    }
}
