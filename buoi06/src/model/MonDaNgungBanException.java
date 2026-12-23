package model;

/**
 * Buổi 6, Bài tập 1 — ném khi gọi món đã ngừng bán (Mon.isConBan() == false).
 */
public class MonDaNgungBanException extends QuanAnException {

    public MonDaNgungBanException(String maMon, String tenMon) {
        super("Mon da ngung ban: " + maMon + " - " + tenMon);
    }
}
