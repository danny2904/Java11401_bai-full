package model;

import java.util.ArrayList;
import java.util.List;

/**
 * Buổi 5, Bài tập 5 — lớp generic Kho<T>: một kho chứa danh sách kiểu T.
 * Cùng một lớp dùng lại cho Mon, Ban, KhachHang... mà vẫn kiểm kiểu ngay lúc biên dịch.
 */
public class Kho<T> {
    private final List<T> ds = new ArrayList<>();

    public void them(T item) {
        ds.add(item);
    }

    public T lay(int i) {
        return ds.get(i);
    }

    /** Trả bản sao danh sách để nơi gọi không sửa được danh sách bên trong kho. */
    public List<T> layTatCa() {
        return new ArrayList<>(ds);
    }

    public int kichThuoc() {
        return ds.size();
    }

    public boolean xoa(T item) {
        return ds.remove(item);
    }

    public boolean rong() {
        return ds.isEmpty();
    }

    public boolean co(T item) {
        return ds.contains(item);
    }
}
