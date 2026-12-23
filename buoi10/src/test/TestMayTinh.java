package test;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Buổi 10 — ba ca JUnit 5 mẫu của deck cho lớp MayTinh.
 * MayTinh là ví dụ nhỏ trong bài học (không phải lớp nghiệp vụ của ứng dụng),
 * giữ gọn trong tệp test này để cây tệp khớp phiếu.
 */
public class TestMayTinh {

    static class MayTinh {
        public int cong(int a, int b) {
            return a + b;
        }

        public int chia(int a, int b) {
            if (b == 0) {
                throw new IllegalArgumentException("Khong chia cho 0");
            }
            return a / b;
        }
    }

    private final MayTinh mt = new MayTinh();

    @Test
    void congThuong() {
        assertEquals(5, mt.cong(2, 3));
    }

    @Test
    void chiaHet() {
        assertEquals(3, mt.chia(9, 3));
    }

    @Test
    void chiaChoKhongThiNemNgoaiLe() {
        assertThrows(IllegalArgumentException.class, () -> mt.chia(7, 0));
    }
}
