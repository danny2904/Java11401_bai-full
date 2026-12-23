package model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 * Buổi 10 — lớp JDBC riêng của ứng dụng trên tệp quanan.db.
 * taoBang() tạo bảng mon; luuDanhSach(List<Mon>) ghi cả danh sách bằng PreparedStatement
 * và addBatch; docDanhSach() đọc lại thành List<Mon>. Kết nối đóng bằng try-with-resources.
 */
public class KhoCSDL {

    public static final String URL = "jdbc:sqlite:quanan.db";

    /** Hai giá trị của cột loai trong bảng mon. */
    public static final String LOAI_DO_AN = "Đồ ăn";
    public static final String LOAI_DO_UONG = "Đồ uống";

    private KhoCSDL() {
    }

    /** Tạo bảng mon nếu chưa có; chạy lại lần hai không báo lỗi. */
    public static void taoBang() throws SQLException {
        String sql = "CREATE TABLE IF NOT EXISTS mon ("
                + "ma TEXT PRIMARY KEY, ten TEXT NOT NULL, "
                + "loai TEXT NOT NULL, gia INTEGER NOT NULL, "
                + "size TEXT)";
        try (Connection conn = DriverManager.getConnection(URL);
             Statement st = conn.createStatement()) {
            st.executeUpdate(sql);
        }
    }

    /** Ghi đè từng món vào bảng mon bằng INSERT OR REPLACE + addBatch/executeBatch. */
    public static void luuDanhSach(List<Mon> ds) throws SQLException {
        String sql = "INSERT OR REPLACE INTO mon (ma, ten, loai, gia, size) "
                + "VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DriverManager.getConnection(URL);
             PreparedStatement ps = conn.prepareStatement(sql)) {
            for (Mon m : ds) {
                boolean laDoUong = m instanceof DoUong;
                ps.setString(1, m.getMa());
                ps.setString(2, m.getTen());
                ps.setString(3, laDoUong ? LOAI_DO_UONG : LOAI_DO_AN);
                ps.setLong(4, Math.round(m.getGiaGoc()));
                ps.setString(5, laDoUong ? ((DoUong) m).getSize() : "suất");
                ps.addBatch();
            }
            ps.executeBatch();
        }
    }

    /** Đọc bảng mon thành List<Mon>; nhận cả loại "Đồ uống" lẫn "Do uong" trong quanan.db mẫu. */
    public static List<Mon> docDanhSach() throws SQLException {
        String sql = "SELECT ma, ten, loai, gia, size FROM mon ORDER BY ma";
        List<Mon> ds = new ArrayList<Mon>();
        try (Connection conn = DriverManager.getConnection(URL);
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                String ma = rs.getString("ma");
                String ten = rs.getString("ten");
                String loai = rs.getString("loai");
                double gia = rs.getDouble("gia");
                String size = rs.getString("size");
                String loaiThuong = loai == null ? "" : loai.toLowerCase();
                boolean laDoUong = loaiThuong.contains("uống") || loaiThuong.contains("uong")
                        || loaiThuong.equals("douong");
                Mon m = laDoUong
                        ? new DoUong(ma, ten, gia, size == null ? "M" : size)
                        : new DoAn(ma, ten, gia);
                ds.add(m);
            }
        }
        return ds;
    }
}
