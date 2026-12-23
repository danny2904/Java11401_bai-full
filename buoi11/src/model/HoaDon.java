package model;

import java.time.LocalDateTime;

/**
 * Buổi 10 — hoá đơn đã chốt của quán: mã, thời điểm thanh toán, tổng tiền
 * và phiếu gọi món gốc. BaoCao dùng thoiDiemTT để gom doanh thu theo ngày.
 */
public class HoaDon {

    private String ma;
    private LocalDateTime thoiDiemTT;
    private double tongTien;
    private PhieuGoiMon phieu;

    public HoaDon() {
    }

    public HoaDon(String ma, LocalDateTime thoiDiemTT, double tongTien) {
        this.ma = ma;
        this.thoiDiemTT = thoiDiemTT;
        this.tongTien = tongTien;
    }

    public HoaDon(String ma, LocalDateTime thoiDiemTT, double tongTien, PhieuGoiMon phieu) {
        this.ma = ma;
        this.thoiDiemTT = thoiDiemTT;
        this.tongTien = tongTien;
        this.phieu = phieu;
    }

    public String getMa() {
        return ma;
    }

    public void setMa(String ma) {
        this.ma = ma;
    }

    public LocalDateTime getThoiDiemTT() {
        return thoiDiemTT;
    }

    public void setThoiDiemTT(LocalDateTime thoiDiemTT) {
        this.thoiDiemTT = thoiDiemTT;
    }

    public double getTongTien() {
        return tongTien;
    }

    public void setTongTien(double tongTien) {
        this.tongTien = tongTien;
    }

    public PhieuGoiMon getPhieu() {
        return phieu;
    }

    public void setPhieu(PhieuGoiMon phieu) {
        this.phieu = phieu;
    }

    @Override
    public String toString() {
        return ma + " - " + thoiDiemTT + " - " + tongTien;
    }
}
