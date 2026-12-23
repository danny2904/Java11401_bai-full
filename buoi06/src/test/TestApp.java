package test;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import model.*;

/**
 * Buổi 6 — chạy thử cả năm bài tập của buổi 6 trên project QuanLyQuanAn.
 * Chạy tại thư mục gốc: javac -d out src/model/*.java src/test/*.java
 *                     java -cp out test.TestApp
 * Lưu ý: bài 4 chờ 5 giây, bài 5 đếm ngược 3 giây nên chương trình chạy khoảng 8 giây.
 */
public class TestApp {

    // ------------------------------------------------------------------ Bài tập 1

    /**
     * Đọc số lượng từ chuỗi: không phải số thì bắt NumberFormatException và trả về 0;
     * số âm thì ném IllegalArgumentException cho nơi gọi tự xử.
     */
    public static int docSoLuong(String s) {
        int so;
        try {
            so = Integer.parseInt(s);
        } catch (NumberFormatException e) {
            System.out.println("  \"" + s + "\" khong phai so -> tra ve 0");
            return 0;
        }
        if (so < 0) {
            throw new IllegalArgumentException("So luong khong duoc am: " + so);
        }
        return so;
    }

    // ------------------------------------------------------------------ Bài tập 2
    // Bảy chức năng của menu thực đơn: mỗi chức năng một phương thức static.

    static void themMon(List<Mon> ds, Map<String, Mon> monTheoMa, Mon m) {
        ds.add(m);
        monTheoMa.put(m.getMa(), m);
        System.out.println("  Da them: " + m.getMa() + " - " + m.getTen());
    }

    static void inDanhSach(List<Mon> ds) {
        if (ds.isEmpty()) {
            System.out.println("  Thuc don dang rong");
            return;
        }
        for (int i = 0; i < ds.size(); i++) {
            System.out.println("  " + (i + 1) + ". " + ds.get(i));
        }
    }

    static boolean kiemTraRong(List<Mon> ds) {
        return ds.isEmpty();
    }

    static int soLuongMon(List<Mon> ds) {
        return ds.size();
    }

    static Mon timMonTheoMa(Map<String, Mon> monTheoMa, String ma) {
        return monTheoMa.get(ma);
    }

    static void suaGiaTheoMa(Map<String, Mon> monTheoMa, String ma, double giaMoi) {
        Mon m = monTheoMa.get(ma);
        if (m == null) {
            System.out.println("  Khong co mon ma " + ma);
            return;
        }
        m.setGiaGoc(giaMoi);
        System.out.println("  Da sua gia " + ma + " thanh " + giaMoi);
    }

    static void inMonNgungBan(List<Mon> ds) {
        System.out.println("  Mon da ngung ban:");
        boolean co = false;
        for (Mon m : ds) {
            if (!m.isConBan()) {
                System.out.println("    " + m);
                co = true;
            }
        }
        if (!co) {
            System.out.println("    (khong co)");
        }
    }

    static boolean xoaMonTheoMa(List<Mon> ds, Map<String, Mon> monTheoMa, String ma) {
        Mon m = monTheoMa.remove(ma);
        if (m == null) {
            return false;
        }
        ds.remove(m);
        return true;
    }

    static void lamRong(List<Mon> ds, Map<String, Mon> monTheoMa) {
        ds.clear();
        monTheoMa.clear();
    }

    // ------------------------------------------------------------------ Bài tập 4

    /** Hai luồng tăng DemGio.dem không có synchronized — kết quả có thể nhỏ hơn 2000. */
    static class DemKhongDongBo implements Runnable {
        @Override
        public void run() {
            for (int i = 0; i < 1000; i++) {
                DemGio.dem++;
            }
        }
    }

    /** Hai luồng tăng DemGio.dem qua hàm static synchronized — luôn đủ 2000. */
    static class DemCoDongBo implements Runnable {
        @Override
        public void run() {
            for (int i = 0; i < 1000; i++) {
                DemGio.tangDem();
            }
        }
    }

    public static void main(String[] args) throws InterruptedException {
        baiTap1();
        baiTap2();
        baiTap3();
        baiTap4();
        baiTap5();
    }

    /** Bài tập 1: ngoại lệ cho quán ăn. */
    static void baiTap1() {
        System.out.println("=== BAI TAP 1: ngoai le cho quan an ===");
        Mon phoBo = new DoAn("A01", "Pho bo", 45000);
        Mon comRang = new DoAn("A02", "Com rang", 35000);
        Mon traDao = new DoUong("U01", "Tra dao", 25000, "M");
        Mon soda = new DoUong("U02", "Soda chanh", 20000, "S");
        comRang.setConBan(false);           // Com rang đã ngừng bán

        PhieuGoiMon phieu = new PhieuGoiMon("PG01");
        phieu.themMon(phoBo, 2);
        phieu.themMon(traDao, 1);
        System.out.println("Da them 2 dong: " + phieu);

        try {
            phieu.themMon(comRang, 1);      // món đã ngừng bán
        } catch (MonDaNgungBanException e) {
            System.out.println("Bat MonDaNgungBanException: " + e.getMessage());
        }
        try {
            phieu.themMon(phoBo, 0);        // số lượng không dương
        } catch (SoLuongKhongHopLeException e) {
            System.out.println("Bat SoLuongKhongHopLeException: " + e.getMessage());
        }
        try {
            phieu.themMon(soda, -2);        // bắt bằng lớp cha QuanAnException
        } catch (QuanAnException e) {
            System.out.println("Bat QuanAnException (lop cha): " + e.getMessage());
        }

        Ban ban1 = new Ban("B01", "trong nha", 4);
        phieu.moPhieu(ban1);
        System.out.println("Mo phieu cho ban B01, dangPhucVu = " + ban1.isDangPhucVu());
        try {
            phieu.moPhieu(ban1);            // gọi lần hai: bàn đang phục vụ
        } catch (BanDangPhucVuException e) {
            System.out.println("Bat BanDangPhucVuException: " + e.getMessage());
        }

        System.out.println("docSoLuong(\"5\") = " + docSoLuong("5"));
        System.out.println("docSoLuong(\"abc\") = " + docSoLuong("abc"));
        try {
            System.out.println("docSoLuong(\"-2\") = " + docSoLuong("-2"));
        } catch (IllegalArgumentException e) {
            System.out.println("Bat IllegalArgumentException: " + e.getMessage());
        }
        System.out.println();
    }

    /** Bài tập 2: quản lý thực đơn bằng ArrayList và HashMap. */
    static void baiTap2() {
        System.out.println("=== BAI TAP 2: menu ArrayList<Mon> va HashMap ===");
        List<Mon> thucDon = new ArrayList<>();
        Map<String, Mon> monTheoMa = new HashMap<>();

        // 1. Thêm món vào danh sách và vào map theo mã
        themMon(thucDon, monTheoMa, new DoAn("A01", "Pho bo", 45000));
        themMon(thucDon, monTheoMa, new DoAn("A02", "Com rang", 35000));
        themMon(thucDon, monTheoMa, new DoAn("A03", "Goi cuon", 25000));
        themMon(thucDon, monTheoMa, new DoUong("U01", "Tra dao", 25000, "M"));
        themMon(thucDon, monTheoMa, new DoUong("U02", "Soda chanh", 20000, "S"));
        thucDon.get(1).setConBan(false);    // Com rang đã ngừng bán

        // 2. In danh sách
        System.out.println("2. Danh sach mon:");
        inDanhSach(thucDon);

        // 3. Kiểm tra danh sách có rỗng
        System.out.println("3. Danh sach rong? " + kiemTraRong(thucDon));

        // 4. Số lượng món
        System.out.println("4. So luong mon: " + soLuongMon(thucDon));

        // 5. Tìm món theo mã trong HashMap
        System.out.println("5. Tim ma A02: " + timMonTheoMa(monTheoMa, "A02"));

        // 6. Sửa giá một món theo mã
        suaGiaTheoMa(monTheoMa, "A03", 30000);
        System.out.println("   Mon A03 sau khi sua: " + timMonTheoMa(monTheoMa, "A03"));

        // 7. In các món đã ngừng bán
        inMonNgungBan(thucDon);

        // 8. Xoá món theo mã
        System.out.println("8. Xoa A02: " + xoaMonTheoMa(thucDon, monTheoMa, "A02"));
        inDanhSach(thucDon);
        System.out.println("   Mon dat nhat (Collections.max): " + Collections.max(thucDon));

        // 9. Làm rỗng danh sách
        lamRong(thucDon, monTheoMa);
        System.out.println("9. Sau khi lam rong: rong? " + kiemTraRong(thucDon)
                + ", so luong " + soLuongMon(thucDon));
        System.out.println();
    }

    /** Bài tập 3: lọc và thống kê thực đơn bằng Stream. */
    static void baiTap3() {
        System.out.println("=== BAI TAP 3: loc va thong ke thuc don bang Stream ===");
        List<Mon> ds = new ArrayList<>();
        ds.add(new DoAn("A01", "Pho bo", 45000));
        ds.add(new DoAn("A02", "Com rang", 35000));
        ds.add(new DoAn("A03", "Goi cuon", 25000));
        ds.add(new DoUong("U01", "Tra dao", 25000, "M"));
        ds.add(new DoUong("U02", "Ca phe sua", 25000, "L"));
        ds.add(new DoUong("U03", "Soda chanh", 20000, "S"));
        ds.get(5).setConBan(false);         // Soda chanh đã ngừng bán

        // Lọc món còn bán có giá từ 30000, sắp giảm dần theo giá, lấy tên
        List<String> tenMon = ds.stream()
                .filter(m -> m.isConBan())
                .filter(m -> m.tinhGia() >= 30000)
                .sorted(Comparator.comparingDouble(Mon::tinhGia).reversed())
                .map(m -> m.getTen())
                .collect(Collectors.toList());
        System.out.println("Mon con ban, gia >= 30000 (giam dan): " + tenMon);

        long soNgungBan = ds.stream().filter(m -> !m.isConBan()).count();
        System.out.println("So mon da ngung ban: " + soNgungBan);

        // Nhóm theo loại đồ ăn / đồ uống: đếm số lượng
        Map<String, Long> theoLoai = ds.stream()
                .collect(Collectors.groupingBy(
                        m -> m instanceof DoUong ? "Do uong" : "Do an",
                        Collectors.counting()));
        System.out.println("So luong theo loai: " + theoLoai);

        // Nhóm theo loại: cộng tổng giá
        Map<String, Double> tongGiaTheoLoai = ds.stream()
                .collect(Collectors.groupingBy(
                        m -> m instanceof DoUong ? "Do uong" : "Do an",
                        Collectors.summingDouble(Mon::tinhGia)));
        System.out.println("Tong gia theo loai: " + tongGiaTheoLoai);

        System.out.println("Ba mon dat nhat con ban:");
        ds.stream()
                .filter(m -> m.isConBan())
                .sorted(Comparator.comparingDouble(Mon::tinhGia).reversed())
                .limit(3)
                .forEach(m -> System.out.println("   " + m.getTen() + " - " + m.tinhGia()));

        boolean conDoUongChuaBan = ds.stream()
                .anyMatch(m -> m instanceof DoUong && !m.isConBan());
        System.out.println("Con do uong nao chua ban? " + conDoUongChuaBan);
        System.out.println();
    }

    /** Bài tập 4: luồng đọc hiểu và đồng hồ chờ món. */
    static void baiTap4() throws InterruptedException {
        System.out.println("=== BAI TAP 4: luong va dong ho cho mon ===");
        Thread dongHo = new Thread(new DemGio("Ban 1"));
        dongHo.start();
        System.out.println("Nhan vien dang lam viec khac...");
        dongHo.join();                      // chờ luồng đồng hồ chạy xong mới đi tiếp

        // Hai luồng cùng tăng biến static dem: chưa synchronized
        DemGio.dem = 0;
        Thread a = new Thread(new DemKhongDongBo());
        Thread b = new Thread(new DemKhongDongBo());
        a.start();
        b.start();
        a.join();
        b.join();
        System.out.println("Khong synchronized: dem = " + DemGio.dem + " (mong doi 2000)");

        // Thêm synchronized cho hàm tăng: chạy lại
        DemGio.dem = 0;
        Thread c = new Thread(new DemCoDongBo());
        Thread d = new Thread(new DemCoDongBo());
        c.start();
        d.start();
        c.join();
        d.join();
        System.out.println("Co synchronized: dem = " + DemGio.dem + " (mong doi 2000)");
        System.out.println();
    }

    /** Bài tập 5: chính sách giảm giá (Strategy) và tổng hợp quán ăn. */
    static void baiTap5() throws InterruptedException {
        System.out.println("=== BAI TAP 5: chinh sach giam gia (Strategy) va tong hop ===");

        // Ba chính sách gắn lần lượt lên cùng một hoá đơn 200000
        HoaDon hd = new HoaDon(200000);
        hd.setChinhSach(new KhachThuongGiamGia());
        System.out.println("Khach thuong: giam " + hd.giamGia() + " - thanh tien " + hd.thanhTien());
        hd.setChinhSach(new KhachVipGiamGia());
        System.out.println("Khach VIP: giam " + hd.giamGia() + " - thanh tien " + hd.thanhTien());
        hd.setChinhSach(new GioVangGiamGia());
        System.out.println("Gio vang: giam " + hd.giamGia() + " - thanh tien " + hd.thanhTien());

        // Đổi chính sách theo giờ (14 đến 16 là giờ vàng) và theo loại khách
        int gio = 15;
        String loaiKhach = "VIP";
        HoaDon hoaDon = new HoaDon(200000);
        if (gio >= 14 && gio <= 16) {
            hoaDon.setChinhSach(new GioVangGiamGia());
            System.out.println("15 gio -> chinh sach gio vang 15%");
        } else if (loaiKhach.equals("VIP")) {
            hoaDon.setChinhSach(new KhachVipGiamGia());
            System.out.println("Khach VIP -> chinh sach VIP 10%");
        } else {
            hoaDon.setChinhSach(new KhachThuongGiamGia());
            System.out.println("Khach thuong -> khong giam");
        }
        System.out.println("Thanh tien hoa don 200000: " + hoaDon.thanhTien());

        // Tổng hợp: ArrayList<Mon> + ngoại lệ + Stream lọc món còn bán + giảm giá + đếm ngược 3 giây
        List<Mon> ds = new ArrayList<>();
        ds.add(new DoAn("A01", "Pho bo", 45000));
        ds.add(new DoAn("A02", "Com rang", 35000));
        ds.add(new DoUong("U01", "Tra dao", 25000, "M"));
        ds.add(new DoUong("U02", "Soda chanh", 20000, "S"));
        ds.get(3).setConBan(false);         // Soda chanh đã ngừng bán

        PhieuGoiMon phieu = new PhieuGoiMon("PG05");
        try {
            phieu.themMon(ds.get(0), 0);    // số lượng không dương
        } catch (SoLuongKhongHopLeException e) {
            System.out.println("Bat SoLuongKhongHopLeException: " + e.getMessage());
        }
        phieu.themMon(ds.get(0), 2);
        phieu.themMon(ds.get(2), 1);

        double tong = ds.stream()
                .filter(m -> m.isConBan())
                .mapToDouble(m -> m.tinhGia())
                .sum();
        HoaDon hoaDon5 = new HoaDon(tong);
        if (gio >= 14 && gio <= 16) {
            hoaDon5.setChinhSach(new GioVangGiamGia());
        } else {
            hoaDon5.setChinhSach(new KhachThuongGiamGia());
        }
        System.out.println("Tong tien mon con ban (Stream): " + tong);
        System.out.println("Phieu: " + phieu);

        Thread demNguoc = new Thread(() -> {
            for (int giay = 3; giay >= 1; giay--) {
                System.out.println("Con " + giay + " giay...");
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    System.out.println("Da huy dem nguoc");
                    return;
                }
            }
            System.out.println("Hoa don san sang!");
        });
        demNguoc.start();
        demNguoc.join();
        System.out.println("Tong tien: " + hoaDon5.getTongTien());
        System.out.println("Giam gia: " + hoaDon5.giamGia());
        System.out.println("Thanh tien: " + hoaDon5.thanhTien());
    }
}
