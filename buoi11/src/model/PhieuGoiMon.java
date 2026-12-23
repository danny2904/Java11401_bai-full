package model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Buổi 8, 10 — phiếu gọi món của một bàn: giữ tham chiếu Ban và KhachHang,
 * danh sách DongMon, cờ đã thanh toán và thời điểm thanh toán.
 * themDong chặn số lượng không dương bằng IllegalArgumentException;
 * thanhToan() trừ giảm giá của khách (giamGia() đa hình) rồi cộng VAT.
 */
public class PhieuGoiMon {

    /** Tỉ lệ giảm giá VIP tính trên tổng tiền phiếu. */
    public static final double TI_LE_GIAM_VIP = 0.10;

    /** Thuế giá trị gia tăng tính trên tiền sau giảm giá. */
    public static final double THUE_VAT = 0.08;

    private String ma;
    private Ban ban;
    private KhachHang khach;
    private List<DongMon> dong;
    private boolean daThanhToan;
    private LocalDateTime thoiDiemTT;

    public PhieuGoiMon() {
        this.dong = new ArrayList<DongMon>();
    }

    public PhieuGoiMon(String ma) {
        this.ma = ma;
        this.dong = new ArrayList<DongMon>();
    }

    public PhieuGoiMon(String ma, Ban ban, KhachHang khach) {
        this(ma, ban, khach, LocalDateTime.now());
    }

    public PhieuGoiMon(String ma, Ban ban, KhachHang khach, LocalDateTime thoiDiemTT) {
        this.ma = ma;
        this.ban = ban;
        this.khach = khach;
        this.thoiDiemTT = thoiDiemTT;
        this.dong = new ArrayList<DongMon>();
    }

    public String getMa() {
        return ma;
    }

    public void setMa(String ma) {
        this.ma = ma;
    }

    public Ban getBan() {
        return ban;
    }

    public void setBan(Ban ban) {
        this.ban = ban;
    }

    public KhachHang getKhach() {
        return khach;
    }

    public void setKhach(KhachHang khach) {
        this.khach = khach;
    }

    public List<DongMon> getDong() {
        return dong;
    }

    public void setDong(List<DongMon> dong) {
        this.dong = dong;
    }

    public boolean isDaThanhToan() {
        return daThanhToan;
    }

    public void setDaThanhToan(boolean daThanhToan) {
        this.daThanhToan = daThanhToan;
    }

    public LocalDateTime getThoiDiemTT() {
        return thoiDiemTT;
    }

    public void setThoiDiemTT(LocalDateTime thoiDiemTT) {
        this.thoiDiemTT = thoiDiemTT;
    }

    /** Thêm một dòng món; số lượng <= 0 thì ném IllegalArgumentException. */
    public void themDong(DongMon d) {
        if (d == null) {
            throw new IllegalArgumentException("Dong mon khong duoc null");
        }
        if (d.getSoLuong() <= 0) {
            throw new IllegalArgumentException("So luong phai > 0");
        }
        dong.add(d);
    }

    public void xoaDong(DongMon d) {
        dong.remove(d);
    }

    /** Tổng tiền các dòng món của phiếu (chưa giảm giá, chưa VAT). */
    public double tinhTienPhieu() {
        double tong = 0;
        for (DongMon d : dong) {
            tong += d.getThanhTien();
        }
        return tong;
    }

    /** Tên gọi khác của tinhTienPhieu() trong bảng phiếu. */
    public double getTongTien() {
        return tinhTienPhieu();
    }

    /** Tiền giảm cho khách VIP: 10% tổng tiền phiếu. */
    public double giamGiaVIP() {
        return tinhTienPhieu() * TI_LE_GIAM_VIP;
    }

    /** Tiền phải trả: tổng tiền trừ giảm giá của khách (0% hoặc 10%) rồi cộng VAT 8%. */
    public double thanhToan() {
        double tong = tinhTienPhieu();
        double giam = khach == null ? 0 : tong * khach.giamGia();
        return (tong - giam) * (1 + THUE_VAT);
    }

    @Override
    public String toString() {
        return ma + " - " + (ban == null ? "?" : ban.getSoBan())
                + " - " + (khach == null ? "?" : khach.getTen())
                + " - " + tinhTienPhieu()
                + (daThanhToan ? " (da thanh toan)" : " (chua thanh toan)");
    }
}
