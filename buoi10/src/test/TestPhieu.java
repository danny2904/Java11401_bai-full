package test;

import model.DongMon;
import model.KhachHang;
import model.KhachVIP;
import model.PhieuGoiMon;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Buổi 10 — các ca tính tiền ví dụ của deck: một dòng đồ ăn, giảm giá khách VIP,
 * phiếu ba dòng, thanh toán có giảm giá + VAT và số lượng âm bị themDong chặn.
 */
public class TestPhieu {

    @Test
    void tinhTienPhieuMotDoAn() {
        PhieuGoiMon p = new PhieuGoiMon("P01");
        p.themDong(new DongMon("M01", "Phở bò", 2, 45000, ""));
        assertEquals(90000, p.tinhTienPhieu(), 0.001);
    }

    @Test
    void giamGiaKhachVIP() {
        KhachHang k = new KhachVIP("K02", "Lan", "0901234567", 60);
        assertEquals(0.10, k.giamGia(), 0.0001);
    }

    @Test
    void tinhTienPhieuBaDong() {
        PhieuGoiMon p = taoPhieuMau();
        assertEquals(135000, p.tinhTienPhieu(), 0.001);
    }

    @Test
    void thanhToanKhachVIPCoVat() {
        PhieuGoiMon p = new PhieuGoiMon("P03", null, new KhachVIP("K02", "Lan", "0901234567", 60));
        p.themDong(new DongMon("M01", "Phở bò", 2, 45000, ""));
        // 90000 - 10% = 81000; cong VAT 8% = 87480
        assertEquals(87480, p.thanhToan(), 0.001);
    }

    @Test
    void soLuongAmThiNemLoi() {
        PhieuGoiMon p = new PhieuGoiMon("P04");
        DongMon d = new DongMon("M01", "Phở bò", -2, 45000, "");
        assertThrows(IllegalArgumentException.class, () -> p.themDong(d));
    }

    static PhieuGoiMon taoPhieuMau() {
        PhieuGoiMon p = new PhieuGoiMon("P02");
        p.themDong(new DongMon("M01", "Phở bò", 2, 45000, ""));
        p.themDong(new DongMon("M02", "Cơm rang dương châu", 1, 45000, ""));
        return p;
    }
}
