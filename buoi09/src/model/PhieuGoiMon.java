package model;

import java.util.ArrayList;

/**
 * Buổi 8 — phiếu gọi món của một bàn: giữ Ban, KhachHang và danh sách DongMon.
 * tinhTienSauGiam() gọi khach.giamGia() — đa hình: KhachThuong 0% , KhachVIP 10%.
 */
public class PhieuGoiMon {

    private String ma;
    private Ban ban;
    private KhachHang khach;
    private ArrayList<DongMon> dong;
    private boolean daThanhToan;

    public PhieuGoiMon() {
        this.dong = new ArrayList<DongMon>();
    }

    public PhieuGoiMon(String ma) {
        this.ma = ma;
        this.dong = new ArrayList<DongMon>();
    }

    public PhieuGoiMon(String ma, Ban ban, KhachHang khach) {
        this.ma = ma;
        this.ban = ban;
        this.khach = khach;
        this.dong = new ArrayList<DongMon>();
        this.daThanhToan = false;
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

    public ArrayList<DongMon> getDong() {
        return dong;
    }

    public boolean isDaThanhToan() {
        return daThanhToan;
    }

    public void setDaThanhToan(boolean daThanhToan) {
        this.daThanhToan = daThanhToan;
    }

    /** Thêm một dòng món; dòng null thì ném IllegalArgumentException. */
    public void themDong(DongMon d) {
        if (d == null) {
            throw new IllegalArgumentException("Dong mon khong duoc null");
        }
        dong.add(d);
    }

    public void xoaDong(DongMon d) {
        dong.remove(d);
    }

    /** Tổng tiền các dòng món của phiếu (chưa giảm giá). */
    public double tinhTienPhieu() {
        double tong = 0;
        for (DongMon d : dong) {
            tong += d.getThanhTien();
        }
        return tong;
    }

    /** Tiền phiếu sau khi trừ giảm giá của loại khách — gọi KhachHang.giamGia() (đa hình). */
    public double tinhTienSauGiam() {
        if (khach == null) {
            return tinhTienPhieu();
        }
        return tinhTienPhieu() * (1 - khach.giamGia());
    }

    /** Tên bàn để in bảng phiếu; phiếu chưa gán bàn trả "?". */
    public String tenBan() {
        return ban == null ? "?" : ban.getMaBan();
    }

    @Override
    public String toString() {
        return ma + " - " + tenBan()
                + " - " + (khach == null ? "?" : khach.getTen())
                + " - " + tinhTienPhieu()
                + (daThanhToan ? " (da thanh toan)" : " (chua thanh toan)");
    }
}
