package model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/** Buổi 11 — lớp kho của bảng ban: đọc/ghi danh sách bàn xuống quanan.db. */
public class KhoBan {
    public void luuDanhSach(Connection conn, List<Ban> ds) throws SQLException {
        String sql = "INSERT OR REPLACE INTO ban(soBan, khuVuc, sucChua, dangPhucVu) VALUES (?,?,?,?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            for (Ban b : ds) {
                ps.setString(1, b.getSoBan());
                ps.setString(2, b.getKhuVuc());
                ps.setInt(3, b.getSucChua());
                ps.setInt(4, b.isDangPhucVu() ? 1 : 0);
                ps.addBatch();
            }
            ps.executeBatch();
        }
    }

    public List<Ban> docDanhSach(Connection conn) throws SQLException {
        List<Ban> ds = new ArrayList<>();
        String sql = "SELECT soBan, khuVuc, sucChua, dangPhucVu FROM ban ORDER BY soBan";
        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Ban b = new Ban(rs.getString("soBan"), rs.getString("khuVuc"), rs.getInt("sucChua"));
                b.setDangPhucVu(rs.getInt("dangPhucVu") == 1);
                ds.add(b);
            }
        }
        return ds;
    }
}
