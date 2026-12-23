package model;

/**
 * Buổi 5, Bài tập 5 — kho chỉ chứa món (T extends Mon) nên cộng được tiền.
 * Ràng buộc T extends Mon cho phép gọi tinhGia() và compareTo() trên từng phần tử.
 */
public class KhoCoGia<T extends Mon> extends Kho<T> {

    /** Tổng tiền của mọi món trong kho: cộng tinhGia() từng món. */
    public double tongGia() {
        double tong = 0;
        for (T m : layTatCa()) {
            tong += m.tinhGia();
        }
        return tong;
    }

    /** Món đắt nhất trong kho (null nếu kho rỗng) — dựa vào compareTo của Mon. */
    public T datNhat() {
        T max = null;
        for (T m : layTatCa()) {
            if (max == null || m.compareTo(max) > 0) {
                max = m;
            }
        }
        return max;
    }
}
