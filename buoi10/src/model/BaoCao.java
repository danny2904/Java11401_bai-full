package model;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;

/**
 * Buổi 10 — các báo cáo bằng Stream cho ứng dụng quản lý món ăn.
 * Mỗi hàm lọc trước, chọn khoá gom, rồi cộng bằng collector; Map trả về là TreeMap
 * để khoá ra theo thứ tự tăng dần. Ngưỡng và số top đặt thành hằng số có tên.
 */
public class BaoCao {

    /** Bàn có từ 2 lượt thanh toán trở lên mới tính là bàn nhiều lượt. */
    public static final int SO_LUOT_NHIEU = 2;

    /** Số món mặc định của bảng top. */
    public static final int SO_MON_TOP = 5;

    /** Số khách quen mặc định khi in. */
    public static final int SO_KHACH_QUEN = 3;

    private BaoCao() {
    }

    /** Tổng doanh thu theo ngày từ danh sách hoá đơn; ngày tăng dần (TreeMap). */
    public static Map<LocalDate, Double> doanhThuTheoNgay(List<HoaDon> hoaDons) {
        if (hoaDons == null) {
            throw new IllegalArgumentException("Danh sach hoa don khong duoc null");
        }
        return hoaDons.stream()
                .filter(hd -> hd != null && hd.getThoiDiemTT() != null)
                .collect(Collectors.groupingBy(
                        hd -> hd.getThoiDiemTT().toLocalDate(),
                        TreeMap::new,
                        Collectors.summingDouble(HoaDon::getTongTien)));
    }

    /** Số phiếu đã thanh toán theo ngày; ngày tăng dần. */
    public static Map<LocalDate, Long> soPhieuTheoNgay(List<PhieuGoiMon> phieus) {
        if (phieus == null) {
            throw new IllegalArgumentException("Danh sach phieu khong duoc null");
        }
        return phieus.stream()
                .filter(p -> p != null && p.isDaThanhToan() && p.getThoiDiemTT() != null)
                .collect(Collectors.groupingBy(
                        p -> p.getThoiDiemTT().toLocalDate(),
                        TreeMap::new,
                        Collectors.counting()));
    }

    /** Số khách theo ba số đầu điện thoại, tăng dần; bỏ qua sđt null hoặc ngắn hơn 3 số. */
    public static Map<String, Long> soKhachTheoDauSo(List<KhachHang> khachs) {
        if (khachs == null) {
            throw new IllegalArgumentException("Danh sach khach khong duoc null");
        }
        return khachs.stream()
                .filter(k -> k != null && k.getSdt() != null && k.getSdt().length() >= 3)
                .collect(Collectors.groupingBy(
                        k -> k.getSdt().substring(0, 3),
                        TreeMap::new,
                        Collectors.counting()));
    }

    /** Tiền của một phiếu, dùng cho Collectors.summingDouble(BaoCao::tienPhieu). */
    public static double tienPhieu(PhieuGoiMon p) {
        return p == null ? 0 : p.tinhTienPhieu();
    }

    /** Doanh thu theo mã món của các phiếu đã thanh toán (số lượng nhân đơn giá từng dòng). */
    public static Map<String, Double> doanhThuTheoMon(List<PhieuGoiMon> phieus) {
        if (phieus == null) {
            throw new IllegalArgumentException("Danh sach phieu khong duoc null");
        }
        return phieus.stream()
                .filter(p -> p != null && p.isDaThanhToan())
                .flatMap(p -> p.getDong().stream())
                .filter(d -> d != null && d.getSoLuong() > 0)
                .collect(Collectors.groupingBy(
                        DongMon::getMaMon,
                        TreeMap::new,
                        Collectors.summingDouble(DongMon::getThanhTien)));
    }

    /**
     * Top k món bán chạy theo tổng số lượng: lọc phiếu đã thanh toán, flatMap các dòng món,
     * gom theo mã món bằng summingInt, sắp giảm dần rồi limit(k).
     */
    public static List<Map.Entry<String, Integer>> topMonBanChay(List<PhieuGoiMon> phieus, int k) {
        if (phieus == null) {
            throw new IllegalArgumentException("Danh sach phieu khong duoc null");
        }
        Map<String, Integer> soLuong = phieus.stream()
                .filter(p -> p != null && p.isDaThanhToan())
                .flatMap(p -> p.getDong().stream())
                .filter(d -> d != null && d.getSoLuong() > 0)
                .collect(Collectors.groupingBy(
                        DongMon::getMaMon,
                        Collectors.summingInt(DongMon::getSoLuong)));
        return soLuong.entrySet().stream()
                .sorted(Map.Entry.<String, Integer>comparingByValue().reversed()
                        .thenComparing(Map.Entry.comparingByKey()))
                .limit(Math.max(0, k))
                .toList();
    }

    /** Bàn có từ hai lượt thanh toán trở lên, nhiều lượt đứng trước. */
    public static List<Map.Entry<String, Long>> banNhieuLuot(List<PhieuGoiMon> phieus) {
        if (phieus == null) {
            throw new IllegalArgumentException("Danh sach phieu khong duoc null");
        }
        Map<String, Long> luotBan = phieus.stream()
                .filter(p -> p != null && p.isDaThanhToan() && p.getBan() != null)
                .collect(Collectors.groupingBy(
                        p -> p.getBan().getSoBan(),
                        Collectors.counting()));
        return luotBan.entrySet().stream()
                .filter(e -> e.getValue() >= SO_LUOT_NHIEU)
                .sorted(Map.Entry.<String, Long>comparingByValue().reversed()
                        .thenComparing(Map.Entry.comparingByKey()))
                .toList();
    }

    /** Doanh thu theo bàn của các phiếu đã thanh toán (in kèm bảng bàn nhiều lượt). */
    public static Map<String, Double> doanhThuTheoBan(List<PhieuGoiMon> phieus) {
        if (phieus == null) {
            throw new IllegalArgumentException("Danh sach phieu khong duoc null");
        }
        return phieus.stream()
                .filter(p -> p != null && p.isDaThanhToan() && p.getBan() != null)
                .collect(Collectors.groupingBy(
                        p -> p.getBan().getSoBan(),
                        TreeMap::new,
                        Collectors.summingDouble(BaoCao::tienPhieu)));
    }

    /** Tổng chi theo số điện thoại khách (các phiếu đã thanh toán). */
    public static Map<String, Double> tongChiTheoKhach(List<PhieuGoiMon> phieus) {
        if (phieus == null) {
            throw new IllegalArgumentException("Danh sach phieu khong duoc null");
        }
        return phieus.stream()
                .filter(p -> p != null && p.isDaThanhToan()
                        && p.getKhach() != null && p.getKhach().getSdt() != null
                        && !p.getKhach().getSdt().isEmpty())
                .collect(Collectors.groupingBy(
                        p -> p.getKhach().getSdt(),
                        TreeMap::new,
                        Collectors.summingDouble(BaoCao::tienPhieu)));
    }

    /** Số lượt thanh toán theo số điện thoại khách, lấy ba khách nhiều lượt nhất. */
    public static List<Map.Entry<String, Long>> khachQuen(List<PhieuGoiMon> phieus) {
        if (phieus == null) {
            throw new IllegalArgumentException("Danh sach phieu khong duoc null");
        }
        Map<String, Long> luotKhach = phieus.stream()
                .filter(p -> p != null && p.isDaThanhToan()
                        && p.getKhach() != null && p.getKhach().getSdt() != null
                        && !p.getKhach().getSdt().isEmpty())
                .collect(Collectors.groupingBy(
                        p -> p.getKhach().getSdt(),
                        Collectors.counting()));
        return luotKhach.entrySet().stream()
                .sorted(Map.Entry.<String, Long>comparingByValue().reversed()
                        .thenComparing(Map.Entry.comparingByKey()))
                .limit(SO_KHACH_QUEN)
                .toList();
    }
}
