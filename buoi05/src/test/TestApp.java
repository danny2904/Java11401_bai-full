package test;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import model.*;

/**
 * Buổi 5 — chạy thử cả năm bài tập của buổi 5 trên project QuanLyQuanAn.
 * Chạy tại thư mục gốc: javac -d out src/model/*.java src/test/*.java
 *                     java -cp out test.TestApp
 */
public class TestApp {
    public static void main(String[] args) {
        baiTap1();
        baiTap2();
        baiTap3();
        baiTap4();
        baiTap5();
    }

    /** Bài tập 1: đa hình và instanceof trên thực đơn. */
    static void baiTap1() {
        System.out.println("=== BAI TAP 1: da hinh va instanceof ===");
        Mon[] mang = {
                new DoAn("A01", "Com rang", 35000),
                new DoAn("A02", "Pho bo", 45000),
                new DoUong("U01", "Tra da", 20000, "M"),
                new DoUong("U02", "Ca phe sua", 25000, "L")
        };
        double tong = 0;
        for (Mon m : mang) {
            System.out.println(m.getTen() + " -> " + m.tinhGia());
            tong += m.tinhGia();
        }
        System.out.println("Tong tien ca mang: " + tong);

        for (Mon m : mang) {
            if (m instanceof DoUong) {
                DoUong u = (DoUong) m;          // ép kiểu xuống sau khi đã kiểm tra
                System.out.println(m.getTen() + " - size " + u.getSize());
            } else if (m instanceof DoAn) {
                System.out.println(m.getTen() + " - Theo suat");
            }
        }

        // Ép kiểu xuống sai: mang[0] là DoAn, không phải DoUong -> biên dịch được nhưng chạy ném ClassCastException.
        try {
            Mon m = mang[0];
            DoUong u = (DoUong) m;
            System.out.println("Size: " + u.getSize());
        } catch (ClassCastException e) {
            System.out.println("ClassCastException: " + e.getMessage());
        }
        System.out.println();
    }

    /** Bài tập 2: Mon trừu tượng và hệ số size. */
    static void baiTap2() {
        System.out.println("=== BAI TAP 2: Mon truu tuong va he so size ===");
        List<Mon> ds = new ArrayList<>();
        ds.add(new DoAn("A01", "Com rang", 35000));
        ds.add(new DoAn("A02", "Pho bo", 45000));
        ds.add(new DoUong("U01", "Tra da", 20000, "S"));
        ds.add(new DoUong("U02", "Tra dao", 25000, "M"));
        ds.add(new DoUong("U03", "Ca phe sua", 25000, "L"));

        double tong = 0;
        for (Mon m : ds) {
            String size = "";
            if (m instanceof DoUong) {
                size = " - size " + ((DoUong) m).getSize();
            }
            System.out.println(m.getTen() + size + " -> " + m.tinhGia());
            tong += m.tinhGia();
        }
        System.out.println("Tong tinhGia: " + tong);
        // Thử new Mon("A00", "Mon thuong", 30000) -> lỗi biên dịch: Mon is abstract; cannot be instantiated.
        // Xoá @Override tinhGia() trong DoAn.java -> lỗi: DoAn is not abstract and does not override abstract method tinhGia().
        System.out.println();
    }

    /** Bài tập 3: KhachHang trừu tượng, HienThi và hoá đơn theo loại khách. */
    static void baiTap3() {
        System.out.println("=== BAI TAP 3: KhachHang truu tuong va hai loai khach ===");
        KhachHang an = new KhachThuong("K01", "An", "0900000001");
        KhachHang binh = new KhachThuong("K02", "Binh", "0900000002");
        KhachHang chi = new KhachVIP("K03", "Chi", "0900000003", 120);
        KhachHang dung = new KhachVIP("K04", "Dung", "0900000004", 50);

        List<KhachHang> dsKhach = new ArrayList<>();
        dsKhach.add(an);
        dsKhach.add(binh);
        dsKhach.add(chi);
        dsKhach.add(dung);
        for (KhachHang k : dsKhach) {
            k.hienThi();
        }

        HoaDon hd1 = new HoaDon(100000, an);
        HoaDon hd2 = new HoaDon(200000, chi);
        HoaDon hd3 = new HoaDon(150000, dung);
        System.out.println("Hoa don cua An (thuong, 100000): " + hd1.thanhTien());
        System.out.println("Hoa don cua Chi (VIP, 200000): " + hd2.thanhTien());
        System.out.println("Hoa don cua Dung (VIP, 150000): " + hd3.thanhTien());
        System.out.println();
    }

    /** Bài tập 4: sắp xếp thực đơn bằng Comparable. */
    static void baiTap4() {
        System.out.println("=== BAI TAP 4: sap xep thuc don bang Comparable ===");
        List<Mon> ds = new ArrayList<>();
        ds.add(new DoAn("A01", "Com rang", 35000));
        ds.add(new DoAn("A02", "Pho bo", 45000));
        ds.add(new DoAn("A03", "Goi cuon", 45000));
        ds.add(new DoUong("U01", "Tra da", 20000, "S"));
        ds.add(new DoUong("U02", "Tra dao", 25000, "M"));
        ds.add(new DoUong("U03", "Ca phe sua", 25000, "L"));
        ds.get(4).setConBan(false);      // Tra dao đã ngừng bán

        Collections.sort(ds);
        System.out.println("Sau Collections.sort (tang dan theo tinhGia, hoa gia thi theo ten):");
        for (Mon m : ds) {
            System.out.println("  " + m);
        }
        System.out.println("Mon dat nhat (Collections.max): " + Collections.max(ds));

        List<Mon> conBan = new ArrayList<>();
        for (Mon m : ds) {
            if (m.isConBan()) {
                conBan.add(m);
            }
        }
        Collections.sort(conBan);
        System.out.println("Chi mon con ban, sap tang dan:");
        for (Mon m : conBan) {
            System.out.println("  " + m);
        }

        Collections.sort(conBan, Collections.reverseOrder());
        System.out.println("Giam dan bang Collections.reverseOrder():");
        for (Mon m : conBan) {
            System.out.println("  " + m);
        }
        System.out.println();
    }

    /** Bài tập 5: Kho<T>, KhoCoGia<T extends Mon> và tổng hợp thực đơn. */
    static void baiTap5() {
        System.out.println("=== BAI TAP 5: Kho<T> va tong hop thuc don ===");
        Kho<Mon> khoMon = new Kho<>();
        khoMon.them(new DoAn("A01", "Com rang", 35000));
        khoMon.them(new DoAn("A02", "Pho bo", 45000));
        khoMon.them(new DoUong("U01", "Tra da", 20000, "S"));
        khoMon.them(new DoUong("U02", "Tra dao", 25000, "M"));
        System.out.println("Kho<Mon> co " + khoMon.kichThuoc() + " mon, rong? " + khoMon.rong());

        Kho<Ban> khoBan = new Kho<>();
        khoBan.them(new Ban("B01", "trong nha", 4));
        khoBan.them(new Ban("B02", "san vuon", 2));
        System.out.println("Kho<Ban> co " + khoBan.kichThuoc() + " ban");
        // khoMon.them(new Ban("B03", "trong nha", 2));  // lỗi biên dịch: Ban không phải Mon
        khoBan.xoa(new Ban("B02", "san vuon", 2));   // Ban.equals so theo maBan
        System.out.println("Sau khi xoa B02, Kho<Ban> con " + khoBan.kichThuoc() + " ban");

        Kho<KhachHang> khoKhach = new Kho<>();
        khoKhach.them(new KhachThuong("K01", "An", "0900000001"));
        khoKhach.them(new KhachVIP("K02", "Binh", "0900000002", 30));
        System.out.println("Kho<KhachHang> co " + khoKhach.kichThuoc() + " khach");

        KhoCoGia<Mon> khoCoGia = new KhoCoGia<>();
        khoCoGia.them(new DoAn("A01", "Com rang", 35000));
        khoCoGia.them(new DoAn("A02", "Pho bo", 45000));
        khoCoGia.them(new DoUong("U01", "Tra da", 20000, "S"));
        khoCoGia.them(new DoUong("U02", "Tra dao", 25000, "M"));
        System.out.println("Tong gia trong KhoCoGia: " + khoCoGia.tongGia());

        List<Mon> ds = khoCoGia.layTatCa();
        Collections.sort(ds);
        System.out.println("Mon dat nhat sau khi sap xep: " + Collections.max(ds));

        // Tổng hợp: lọc món còn bán, sắp theo Comparable, tính hoá đơn cho một khách VIP.
        List<Mon> monBan = new ArrayList<>();
        for (Mon m : ds) {
            if (m.isConBan()) {
                monBan.add(m);
            }
        }
        Collections.sort(monBan);
        double tongBan = 0;
        for (Mon m : monBan) {
            tongBan += m.tinhGia();
        }
        KhachVIP khachVip = new KhachVIP("K05", "Chi", "0900000005", 100);
        HoaDon hoaDon = new HoaDon(tongBan, khachVip);
        System.out.println("Tong tien mon con ban: " + tongBan);
        System.out.println("Khach VIP giam " + (khachVip.giamGia() * 100) + "%");
        System.out.println(hoaDon);
    }
}
