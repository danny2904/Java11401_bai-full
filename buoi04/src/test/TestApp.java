package test;

import model.*;

public class TestApp {
    public static void main(String[] args) {
        // Bai tap 2: tao bang constructor -> thay thu tu khoi tao lop cha truoc lop con
        KhachHang k = new KhachHang("K01", "An", "0900000001", 20);
        NhanVien nv = new NhanVien("N01", "Binh", "sang");
        DoUong du = new DoUong("U01", "Tra da", 20000, "L");
        DoAn da = new DoAn("A01", "Com rang", 35000);
        Mon m = new Mon("M01", "Phin sua", 25000, true);

        // Bai tap 3: in thang doi tuong -> Java goi toString()
        System.out.println(k);
        System.out.println(nv);
        System.out.println(du);
        System.out.println(da);
        System.out.println(m);

        // Bai tap 4: ba ban nap chong inGia() cua Mon + ban ghi de cua DoUong
        m.inGia();
        m.inGia(1.1);
        m.inGia("Gia goc");
        Mon m2 = du;          // bien Mon tro toi DoUong -> goi ban ghi de cua DoUong
        m2.inGia();

        // Bai tap 5: equals theo ma
        KhachHang k2 = new KhachHang("K01", "An", "0900000001", 20);
        System.out.println("KhachHang: " + (k == k2) + " / " + k.equals(k2));
        Mon m3 = new Mon("M01", "Phin sua", 25000, true);
        System.out.println("Mon: " + (m == m3) + " / " + m.equals(m3));
    }
}
