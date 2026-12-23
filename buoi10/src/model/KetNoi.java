package model;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Buổi 10 — lớp có main để chạy thử SQLite trên quanan.db.
 * Bài tập 1: mở kết nối bằng try-with-resources, in tên sản phẩm CSDL và phiên bản driver
 * từ metadata, tạo bảng mon bằng CREATE TABLE IF NOT EXISTS (chạy lại lần hai không lỗi).
 * Bài tập 2: tạo thêm bảng ban, phieu; chèn 4 món, 2 bàn, 2 phiếu; sửa giá, đổi dangPhucVu,
 * xoá món, rồi SELECT giá >= 30000 giảm dần và SELECT đồ uống size S.
 */
public class KetNoi {

    public static final String URL = KhoCSDL.URL;

    public static void main(String[] args) {
        try (Connection conn = DriverManager.getConnection(URL)) {
            DatabaseMetaData md = conn.getMetaData();
            System.out.println("Da ket noi: " + md.getDatabaseProductName()
                    + " " + md.getDatabaseProductVersion());
            System.out.println("Phien ban driver: " + md.getDriverVersion());

            taoBang(conn);
            goiThuBangMon(conn);
            goiThuBangBan(conn);
            goiThuBangPhieu(conn);
            System.out.println("\nDa chay xong Bai tap 1 va Bai tap 2.");
        } catch (SQLException e) {
            System.out.println("Loi ket noi: " + e.getMessage());
        }
    }

    /** Bài tập 1–2: tạo ba bảng mon, ban, phieu; chạy lại lần hai không báo lỗi. */
    private static void taoBang(Connection conn) throws SQLException {
        String sqlMon = "CREATE TABLE IF NOT EXISTS mon ("
                + "ma TEXT PRIMARY KEY, ten TEXT NOT NULL, "
                + "loai TEXT NOT NULL, gia INTEGER NOT NULL, size TEXT)";
        String sqlBan = "CREATE TABLE IF NOT EXISTS ban ("
                + "soBan TEXT PRIMARY KEY, khuVuc TEXT NOT NULL, "
                + "sucChua INTEGER NOT NULL, dangPhucVu INTEGER NOT NULL DEFAULT 0)";
        String sqlPhieu = "CREATE TABLE IF NOT EXISTS phieu ("
                + "ma TEXT PRIMARY KEY, soBan TEXT NOT NULL, "
                + "thoiDiem TEXT NOT NULL, daThanhToan INTEGER NOT NULL DEFAULT 0, "
                + "tongTien REAL NOT NULL DEFAULT 0)";
        try (Statement st = conn.createStatement()) {
            st.executeUpdate(sqlMon);
            st.executeUpdate(sqlBan);
            st.executeUpdate(sqlPhieu);
        }
        System.out.println("\n== Tao bang ==");
        System.out.println("Da tao ba bang mon, ban, phieu (CREATE TABLE IF NOT EXISTS)");
    }

    // ------------------------------------------------------------------ bảng mon
    private static void goiThuBangMon(Connection conn) throws SQLException {
        System.out.println("\n== Bang mon ==");
        themMon(conn, "T01", "Phở bò", KhoCSDL.LOAI_DO_AN, 45000, "suất");
        themMon(conn, "T02", "Cơm rang dương châu", KhoCSDL.LOAI_DO_AN, 55000, "suất");
        themMon(conn, "T03", "Gỏi cuốn tôm thịt", KhoCSDL.LOAI_DO_AN, 30000, "suất");
        themMon(conn, "T04", "Trà đào cam sả", KhoCSDL.LOAI_DO_UONG, 30000, "M");
        themMon(conn, "T05", "Soda chanh", KhoCSDL.LOAI_DO_UONG, 22000, "S");
        System.out.println("Them 5 mon: T01–T05 (3 do an, 2 do uong)");
        inBang(conn, "SELECT ma, ten, loai, gia, size FROM mon ORDER BY ma");

        suaGia(conn, "T02", 60000);
        System.out.println("Sua gia T02 thanh 60000");
        xoaMon(conn, "T03");
        System.out.println("Xoa mon T03");
        inBang(conn, "SELECT ma, ten, loai, gia, size FROM mon ORDER BY ma");

        System.out.println("Mon co gia tu 30000, sap giam dan:");
        inBang(conn, "SELECT ma, ten, gia FROM mon WHERE gia >= ? ORDER BY gia DESC", 30000);
        System.out.println("Do uong size S:");
        inBang(conn, "SELECT ma, ten, size FROM mon WHERE loai = ? AND size = ?",
                KhoCSDL.LOAI_DO_UONG, "S");
    }

    private static void themMon(Connection conn, String ma, String ten, String loai,
                                long gia, String size) throws SQLException {
        String sql = "INSERT OR REPLACE INTO mon (ma, ten, loai, gia, size) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, ma);
            ps.setString(2, ten);
            ps.setString(3, loai);
            ps.setLong(4, gia);
            ps.setString(5, size);
            ps.executeUpdate();
        }
    }

    private static void suaGia(Connection conn, String ma, long giaMoi) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement("UPDATE mon SET gia = ? WHERE ma = ?")) {
            ps.setLong(1, giaMoi);
            ps.setString(2, ma);
            ps.executeUpdate();
        }
    }

    private static void xoaMon(Connection conn, String ma) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement("DELETE FROM mon WHERE ma = ?")) {
            ps.setString(1, ma);
            ps.executeUpdate();
        }
    }

    // ------------------------------------------------------------------ bảng ban
    private static void goiThuBangBan(Connection conn) throws SQLException {
        System.out.println("\n== Bang ban ==");
        themBan(conn, "B01", "trong nhà", 4);
        themBan(conn, "B02", "sân vườn", 6);
        capNhatDangPhucVu(conn, "B01", 1);
        System.out.println("Them B01, B02; doi dangPhucVu cua B01 thanh 1");
        inBang(conn, "SELECT soBan, khuVuc, sucChua, dangPhucVu FROM ban ORDER BY soBan");
    }

    private static void themBan(Connection conn, String soBan, String khuVuc, int sucChua)
            throws SQLException {
        String sql = "INSERT OR REPLACE INTO ban (soBan, khuVuc, sucChua, dangPhucVu) VALUES (?, ?, ?, 0)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, soBan);
            ps.setString(2, khuVuc);
            ps.setInt(3, sucChua);
            ps.executeUpdate();
        }
    }

    private static void capNhatDangPhucVu(Connection conn, String soBan, int dangPhucVu)
            throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement(
                "UPDATE ban SET dangPhucVu = ? WHERE soBan = ?")) {
            ps.setInt(1, dangPhucVu);
            ps.setString(2, soBan);
            ps.executeUpdate();
        }
    }

    // ------------------------------------------------------------------ bảng phieu
    private static void goiThuBangPhieu(Connection conn) throws SQLException {
        System.out.println("\n== Bang phieu ==");
        themPhieu(conn, "P01", "B01", "2026-01-15 12:00", 1, 126000);
        themPhieu(conn, "P02", "B02", "2026-01-16 19:00", 0, 99000);
        System.out.println("Them P01 cho ban B01 va P02 cho ban B02");
        inBang(conn, "SELECT ma, soBan, thoiDiem, daThanhToan, tongTien FROM phieu ORDER BY ma");
        System.out.println("So phieu theo daThanhToan:");
        inBang(conn, "SELECT daThanhToan, COUNT(*) AS so_phieu FROM phieu GROUP BY daThanhToan");
    }

    private static void themPhieu(Connection conn, String ma, String soBan,
                                  String thoiDiem, int daThanhToan, double tongTien)
            throws SQLException {
        String sql = "INSERT OR REPLACE INTO phieu (ma, soBan, thoiDiem, daThanhToan, tongTien) "
                + "VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, ma);
            ps.setString(2, soBan);
            ps.setString(3, thoiDiem);
            ps.setInt(4, daThanhToan);
            ps.setDouble(5, tongTien);
            ps.executeUpdate();
        }
    }

    // ------------------------------------------------------------------ in kết quả
    /** Chạy SELECT bằng PreparedStatement rồi in từng dòng ra console. */
    private static void inBang(Connection conn, String sql, Object... thamSo) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            for (int i = 0; i < thamSo.length; i++) {
                ps.setObject(i + 1, thamSo[i]);
            }
            try (ResultSet rs = ps.executeQuery()) {
                inKetQua(rs);
            }
        }
    }

    private static void inKetQua(ResultSet rs) throws SQLException {
        ResultSetMetaData md = rs.getMetaData();
        int soCot = md.getColumnCount();
        StringBuilder dau = new StringBuilder();
        for (int i = 1; i <= soCot; i++) {
            dau.append(String.format("%-22s", md.getColumnLabel(i)));
        }
        System.out.println(dau);
        int dem = 0;
        while (rs.next()) {
            StringBuilder dong = new StringBuilder();
            for (int i = 1; i <= soCot; i++) {
                dong.append(String.format("%-22s", rs.getString(i)));
            }
            System.out.println(dong);
            dem++;
        }
        System.out.println("(" + dem + " dong)");
    }
}
