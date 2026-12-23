package test;

import model.DoUong;
import model.DongMon;
import model.PhieuGoiMon;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Buổi 10, Bài tập 4 — ba ca JUnit 5 cho PhieuGoiMon:
 *   1) biên số lượng 1: một Phở bò 45000;
 *   2) hai Phở bò cùng một Trà đào cam sả size M (giá 30000 x 1,2 = 36000) ra 126000;
 *   3) themDong với số lượng âm phải ném IllegalArgumentException.
 */
public class TestPhieuGoiMon {

    @Test
    void tinhTienPhieuMotMonBienSoLuongMot() {
        PhieuGoiMon p = new PhieuGoiMon("P01");
        p.themDong(new DongMon("M01", "Phở bò", 1, 45000, ""));
        assertEquals(45000, p.tinhTienPhieu(), 0.001);
    }

    @Test
    void tinhTienPhieuHaiPhoBoVaTraDaoSizeM() {
        PhieuGoiMon p = new PhieuGoiMon("P02");
        p.themDong(new DongMon("M01", "Phở bò", 2, 45000, ""));
        double giaTraDaoM = new DoUong("U02", "Trà đào cam sả", 30000, "M").tinhGia();
        p.themDong(new DongMon("U02", "Trà đào cam sả", 1, giaTraDaoM, ""));
        // 2 x 45000 + 36000 = 126000
        assertEquals(126000, p.tinhTienPhieu(), 0.001);
    }

    @Test
    void themDongSoLuongAmThiNemNgoaiLe() {
        PhieuGoiMon p = new PhieuGoiMon("P03");
        DongMon d = new DongMon("U01", "Trà đào cam sả", -1, 36000, "");
        assertThrows(IllegalArgumentException.class, () -> p.themDong(d));
    }
}
