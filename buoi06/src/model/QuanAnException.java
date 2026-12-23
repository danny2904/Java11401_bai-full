package model;

/**
 * Buổi 6, Bài tập 1 — lớp ngoại lệ gốc của quán ăn.
 * Kế thừa RuntimeException (unchecked): nơi gọi không bắt buộc phải try/catch hay khai báo throws,
 * vì lỗi nghiệp vụ kiểu này xảy ra lúc chạy chứ không phải lỗi của môi trường như IOException.
 */
public class QuanAnException extends RuntimeException {

    public QuanAnException(String thongDiep) {
        super(thongDiep);
    }
}
