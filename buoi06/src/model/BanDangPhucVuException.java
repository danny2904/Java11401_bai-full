package model;

/**
 * Buổi 6, Bài tập 1 — ném khi mở phiếu cho bàn đang phục vụ (Ban.isDangPhucVu() == true).
 */
public class BanDangPhucVuException extends QuanAnException {

    public BanDangPhucVuException(String maBan) {
        super("Ban dang phuc vu: " + maBan);
    }
}
