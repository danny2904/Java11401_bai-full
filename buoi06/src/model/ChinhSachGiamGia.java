package model;

/**
 * Buổi 6, Bài tập 5 — mẫu Strategy: họ thuật toán tính giảm giá cùng một giao diện.
 * HoaDon giữ một ChinhSachGiamGia (giao diện) chứ không giữ lớp cài đặt cụ thể nào,
 * nên thêm loại khách mới chỉ cần viết thêm một lớp implements interface này.
 */
public interface ChinhSachGiamGia {
    double giamGia(HoaDon hoaDon);
}
