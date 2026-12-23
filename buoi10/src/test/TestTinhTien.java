package test;

import model.DoAn;
import model.DoUong;
import model.Mon;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/** Buổi 10 — ba ca JUnit 5 cho Mon, DoAn, DoUong: hệ số size, giá theo suất, số lượng âm. */
public class TestTinhTien {

    static double thanhTien(Mon m, int soLuong) {
        if (soLuong <= 0) {
            throw new IllegalArgumentException("So luong phai lon hon 0");
        }
        return m.tinhGia() * soLuong;
    }

    @Test
    void doUongSizeMNhanHeSo12() {
        DoUong traDao = new DoUong("U02", "Trà đào cam sả", 30000, "M");
        assertEquals(36000.0, traDao.tinhGia(), 0.001);
    }

    @Test
    void doAnTinhTheoSuatVaSoLuong() {
        DoAn phoBo = new DoAn("M01", "Phở bò", 45000);
        assertEquals(45000.0, phoBo.tinhGia(), 0.001);
        assertEquals(135000.0, thanhTien(phoBo, 3), 0.001);
    }

    @Test
    void soLuongAmNemNgoaiLe() {
        DoAn goiCuon = new DoAn("M04", "Gỏi cuốn tôm thịt", 30000);
        assertThrows(IllegalArgumentException.class, () -> thanhTien(goiCuon, -1));
    }
}
