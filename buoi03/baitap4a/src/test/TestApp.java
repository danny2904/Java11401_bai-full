package test;

import model.*;

public class TestApp {
    public static void main(String[] args) {
        Mon m = new Mon("M01", "Phin sua", 25000);
        KhachHang k = new KhachHang("K01", "An", "0900000001", 20);
        Ban b = new Ban("B01", "san vuon", 4);

        System.out.println(m);
        System.out.println(k);
        System.out.println(b);
    }
}
