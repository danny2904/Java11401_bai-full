package test;

import model.*;

public class TestApp {
    public static void main(String[] args) {
        Mon a = new Mon("M01", "Phin sua", 25000);
        Mon b1 = new Mon("M01", "Phin sua sua", 30000);
        KhachHang c = new KhachHang("K01", "An", "0900000001", 20);
        KhachHang d = new KhachHang("K01", "An", "0900000001", 20);
        Ban e = new Ban("B01", "san vuon", 4);
        Ban f = new Ban("B01", "trong nha", 4);

        System.out.println("Mon: " + (a == b1) + " / " + a.equals(b1));
        System.out.println("KhachHang: " + (c == d) + " / " + c.equals(d));
        System.out.println("Ban: " + (e == f) + " / " + e.equals(f));
        System.out.println(a);
        System.out.println(c);
        System.out.println(e);
    }
}
