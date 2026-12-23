package model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/** Buổi 11 — lớp kho của bảng dongmon: thêm lô dòng món và báo cáo doanh thu theo ngày. */
public class KhoDongMon {
    public void luuDong(Connection conn, String maPhieu, DongMon d) throws SQLException {
        String sql = "INSERT OR REPLACE INTO dongmon(ma, maMon, maPhieu, soLuong, donGia) VALUES (?,?,?,?,?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maPhieu + "-" + d.getMaMon());
            ps.setString(2, d.getMaMon());
            ps.setString(3, maPhieu);
            ps.setInt(4, d.getSoLuong());
            ps.setDouble(5, d.getDonGia());
            ps.executeUpdate();
        }
    }

    public void luuCaPhieu(Connection conn, PhieuGoiMon p, List<DongMon> dsDong) throws SQLException {
        String soBan = p.getBan() == null ? "" : p.getBan().getSoBan();
        String thoiDiem = p.getThoiDiemTT() == null ? "" : p.getThoiDiemTT().toString();
        conn.setAutoCommit(false);
        try (PreparedStatement psP = conn.prepareStatement(
                "INSERT OR REPLACE INTO phieu(ma, soBan, thoiDiem, daThanhToan, tongTien) VALUES (?,?,?,?,?)");
             PreparedStatement psD = conn.prepareStatement(
                "INSERT OR REPLACE INTO dongmon(ma, maMon, maPhieu, soLuong, donGia) VALUES (?,?,?,?,?)")) {
            psP.setString(1, p.getMa());
            psP.setString(2, soBan);
            psP.setString(3, thoiDiem);
            psP.setInt(4, p.isDaThanhToan() ? 1 : 0);
            psP.setDouble(5, p.tinhTienPhieu());
            psP.executeUpdate();
            int stt = 1;
            for (DongMon d : dsDong) {
                psD.setString(1, p.getMa() + "-" + (stt++));
                psD.setString(2, d.getMaMon());
                psD.setString(3, p.getMa());
                psD.setInt(4, d.getSoLuong());
                psD.setDouble(5, d.getDonGia());
                psD.executeUpdate();
            }
            conn.commit();
        } catch (SQLException ex) {
            conn.rollback();
            throw ex;
        } finally {
            conn.setAutoCommit(true);
        }
    }

    public List<String[]> doanhThuTheoKhoang(Connection conn, String tuNgay, String denNgay)
            throws SQLException {
        List<String[]> kq = new ArrayList<>();
        String sql = "SELECT p.thoiDiem AS ngay, SUM(d.soLuong * d.donGia) AS doanhThu "
                + "FROM phieu p JOIN dongmon d ON d.maPhieu = p.ma "
                + "WHERE p.daThanhToan = 1 AND p.thoiDiem BETWEEN ? AND ? "
                + "GROUP BY p.thoiDiem ORDER BY p.thoiDiem";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, tuNgay);
            ps.setString(2, denNgay);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    kq.add(new String[] { rs.getString("ngay"),
                            String.format("%.0f", rs.getDouble("doanhThu")) });
                }
            }
        }
        return kq;
    }
}
