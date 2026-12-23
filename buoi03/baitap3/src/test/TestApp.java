package test;

import model.*;

public class TestApp {
    public static void main(String[] args) {
        KhachHang k1 = new KhachHang("K01", "An", "0900000001", 20);
        KhachHang k2 = new KhachHang("K02", "Binh", "0900000002", 5);
        System.out.println("So khach da tao: " + KhachHang.getDem());

        Ban b = new Ban();
        b.inThongTin();
    }
}
