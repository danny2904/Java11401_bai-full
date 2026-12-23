package model;

import java.util.ArrayList;
import java.util.List;

/**
 * Buổi 6, Bài tập 1 — phiếu gọi món của một bàn.
 * themMon(Mon, int) ném MonDaNgungBanException khi món ngừng bán và SoLuongKhongHopLeException
 * khi số lượng không dương; moPhieu(Ban) ném BanDangPhucVuException khi bàn đang phục vụ.
 */
public class PhieuGoiMon {
    private String ma;
    private Ban ban;
    private final List<DongMon> dong = new ArrayList<>();

    public PhieuGoiMon() {
    }

    public PhieuGoiMon(String ma) {
        this.ma = ma;
    }

    public String getMa() { return ma; }
    public Ban getBan() { return ban; }
    public List<DongMon> getDong() { return dong; }

    /** Mở phiếu cho bàn còn trống; bàn đang phục vụ thì ném BanDangPhucVuException. */
    public void moPhieu(Ban ban) {
        if (ban.isDangPhucVu()) {
            throw new BanDangPhucVuException(ban.getMaBan());
        }
        this.ban = ban;
        ban.setDangPhucVu(true);
    }

    /** Thêm một dòng món: kiểm tra món còn bán và số lượng dương trước khi thêm. */
    public void themMon(Mon m, int soLuong) {
        if (!m.isConBan()) {
            throw new MonDaNgungBanException(m.getMa(), m.getTen());
        }
        if (soLuong <= 0) {
            throw new SoLuongKhongHopLeException(soLuong);
        }
        dong.add(new DongMon(m.getMa(), m.getTen(), soLuong, m.tinhGia()));
    }

    /** Tổng tiền các dòng của phiếu (chưa giảm giá). */
    public double tongTien() {
        double tong = 0;
        for (DongMon d : dong) {
            tong += d.getThanhTien();
        }
        return tong;
    }

    public int soDong() {
        return dong.size();
    }

    @Override
    public String toString() {
        return "Phieu " + ma + (ban == null ? "" : " - ban " + ban.getMaBan())
                + " - " + dong.size() + " dong - tong " + tongTien();
    }
}
