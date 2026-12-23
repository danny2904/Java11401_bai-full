package test;

import model.Ban;
import model.BaoCao;
import model.DongMon;
import model.HoaDon;
import model.KhachHang;
import model.KhachThuong;
import model.KhachVIP;
import model.PhieuGoiMon;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Buổi 10, Bài tập 5–7 — chạy main để in bảng doanh thu theo ngày, số khách theo đầu số,
 * top món bán chạy, bàn nhiều lượt và khách quen; kèm bốn ca JUnit 5 cho
 * BaoCao.doanhThuTheoNgay (hai hoá đơn cùng ngày, một hoá đơn, danh sách rỗng, danh sách null).
 */
public class TestBaoCao {

    private List<HoaDon> hoaDons;

    @BeforeEach
    void napDuLieu() {
        LocalDate ngay = LocalDate.now();
        hoaDons = List.of(
                new HoaDon("HD01", ngay.atTime(12, 0), 220000),
                new HoaDon("HD02", ngay.atTime(19, 0), 180000));
    }

    @Test
    void congDonHaiHoaDonCungNgay() {
        Map<LocalDate, Double> kq = BaoCao.doanhThuTheoNgay(hoaDons);
        assertEquals(400000, kq.get(LocalDate.now()), 0.01);
    }

    @Test
    void motHoaDonMotNgay() {
        LocalDate ngay = LocalDate.now();
        Map<LocalDate, Double> kq = BaoCao.doanhThuTheoNgay(
                List.of(new HoaDon("HD03", ngay.atTime(8, 30), 150000)));
        assertEquals(1, kq.size());
        assertEquals(150000, kq.get(ngay), 0.01);
    }

    @Test
    void danhSachRongTraMapRong() {
        Map<LocalDate, Double> kq = BaoCao.doanhThuTheoNgay(List.of());
        assertTrue(kq.isEmpty());
    }

    @Test
    void danhSachNullThiNemNgoaiLe() {
        assertThrows(IllegalArgumentException.class,
                () -> BaoCao.doanhThuTheoNgay(null));
    }

    // ------------------------------------------------------------------ chạy thử console
    public static void main(String[] args) {
        LocalDate homQua = LocalDate.now().minusDays(1);
        LocalDate homNay = LocalDate.now();
        List<HoaDon> hoaDons = List.of(
                new HoaDon("HD01", homQua.atTime(18, 0), 150000),
                new HoaDon("HD02", homNay.atTime(12, 0), 220000),
                new HoaDon("HD03", homNay.atTime(19, 0), 180000));
        List<PhieuGoiMon> phieus = phieuMau(homNay);

        inDoanhThuTheoNgay(hoaDons, phieus);
        inKhachTheoDauSo();
        inTopMon(phieus);
        inBanNhieuLuot(phieus);
        inKhachQuen(phieus);
    }

    private static void inDoanhThuTheoNgay(List<HoaDon> hoaDons, List<PhieuGoiMon> phieus) {
        System.out.println("-- Doanh thu theo ngay --");
        System.out.printf("%-12s | %8s | %12s%n", "Ngay", "So phieu", "Doanh thu");
        Map<LocalDate, Double> doanhThu = BaoCao.doanhThuTheoNgay(hoaDons);
        Map<LocalDate, Long> soPhieu = BaoCao.soPhieuTheoNgay(phieus);
        double tong = 0;
        for (Map.Entry<LocalDate, Double> e : doanhThu.entrySet()) {
            System.out.printf("%-12s | %8d | %12.0f%n",
                    e.getKey(), soPhieu.getOrDefault(e.getKey(), 0L), e.getValue());
            tong += e.getValue();
        }
        System.out.printf("%-12s | %8s | %12.0f%n", "Tong", "", tong);
    }

    private static void inKhachTheoDauSo() {
        System.out.println("-- So khach theo dau so --");
        List<KhachHang> khachs = List.of(
                new KhachThuong("K01", "An", "0901234567"),
                new KhachVIP("K02", "Bình", "0907654321", 60),
                new KhachThuong("K03", "Chi", "0912345678"),
                new KhachThuong("K04", "Dũng", null),
                new KhachThuong("K05", "Em", "09"));
        for (Map.Entry<String, Long> e : BaoCao.soKhachTheoDauSo(khachs).entrySet()) {
            System.out.printf("%-6s | %4d khach%n", e.getKey(), e.getValue());
        }
    }

    private static void inTopMon(List<PhieuGoiMon> phieus) {
        System.out.println("-- Top mon ban chay --");
        System.out.printf("%-6s %-22s %4s %12s%n", "Ma", "Ten mon", "SL", "Doanh thu");
        Map<String, String> tenTheoMa = tenTheoMa(phieus);
        Map<String, Double> doanhThu = BaoCao.doanhThuTheoMon(phieus);
        for (Map.Entry<String, Integer> e : BaoCao.topMonBanChay(phieus, BaoCao.SO_MON_TOP)) {
            System.out.printf("%-6s %-22s %4d %12.0f%n",
                    e.getKey(), tenTheoMa.getOrDefault(e.getKey(), ""),
                    e.getValue(), doanhThu.getOrDefault(e.getKey(), 0.0));
        }
    }

    private static void inBanNhieuLuot(List<PhieuGoiMon> phieus) {
        System.out.println("-- Ban nhieu luot --");
        Map<String, Double> doanhThuBan = BaoCao.doanhThuTheoBan(phieus);
        for (Map.Entry<String, Long> e : BaoCao.banNhieuLuot(phieus)) {
            System.out.printf("%-6s %4d luot, %12.0f d%n",
                    e.getKey(), e.getValue(), doanhThuBan.getOrDefault(e.getKey(), 0.0));
        }
    }

    private static void inKhachQuen(List<PhieuGoiMon> phieus) {
        System.out.println("-- Khach quen --");
        Map<String, Double> tongChi = BaoCao.tongChiTheoKhach(phieus);
        for (Map.Entry<String, Long> e : BaoCao.khachQuen(phieus)) {
            System.out.printf("%-12s %4d luot, %12.0f d%n",
                    e.getKey(), e.getValue(), tongChi.getOrDefault(e.getKey(), 0.0));
        }
    }

    private static Map<String, String> tenTheoMa(List<PhieuGoiMon> phieus) {
        Map<String, String> tenTheoMa = new HashMap<String, String>();
        for (PhieuGoiMon p : phieus) {
            for (DongMon d : p.getDong()) {
                tenTheoMa.put(d.getMaMon(), d.getTenMon());
            }
        }
        return tenTheoMa;
    }

    /** Bốn phiếu mẫu: hai phiếu cùng bàn B1 trong hôm nay, một phiếu hôm qua, một phiếu chưa thanh toán. */
    static List<PhieuGoiMon> phieuMau(LocalDate homNay) {
        Ban b1 = new Ban("B1", "trong nha", 2);
        Ban b2 = new Ban("B2", "trong nha", 4);
        KhachHang an = new KhachVIP("K01", "An", "0901234567", 60);
        KhachHang binh = new KhachThuong("K02", "Bình", "0907654321");

        List<PhieuGoiMon> ds = new ArrayList<PhieuGoiMon>();

        PhieuGoiMon p1 = new PhieuGoiMon("P01", b1, an, homNay.atTime(12, 0));
        p1.themDong(new DongMon("M01", "Phở bò", 2, 45000, ""));
        p1.themDong(new DongMon("U02", "Trà đào cam sả", 1, 36000, ""));
        p1.setDaThanhToan(true);
        ds.add(p1);

        PhieuGoiMon p2 = new PhieuGoiMon("P02", b1, binh, homNay.atTime(18, 0));
        p2.themDong(new DongMon("M01", "Phở bò", 1, 45000, ""));
        p2.setDaThanhToan(true);
        ds.add(p2);

        PhieuGoiMon p3 = new PhieuGoiMon("P03", b2, an, homNay.minusDays(1).atTime(19, 0));
        p3.themDong(new DongMon("M02", "Cơm rang dương châu", 2, 55000, ""));
        p3.setDaThanhToan(true);
        ds.add(p3);

        PhieuGoiMon p4 = new PhieuGoiMon("P04", new Ban("B3", "san vuon", 4),
                new KhachThuong("K03", "Chi", "0912345678"), homNay.atTime(20, 0));
        p4.themDong(new DongMon("U02", "Trà đào cam sả", 1, 36000, ""));
        p4.setDaThanhToan(false);
        ds.add(p4);

        return ds;
    }
}
