package test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.List;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import model.Ban;
import model.KhoBan;

/** Buổi 11 — ba ca JUnit 5 cho KhoBan trên bản sao quanan.db. */
public class TestKhoBan {
    private Path fileTmp;
    private Connection conn;
    private final KhoBan khoBan = new KhoBan();

    @BeforeEach
    public void moBanSao() throws Exception {
        fileTmp = Files.createTempFile("quanan_test_", ".db");
        Files.copy(Path.of("quanan.db"), fileTmp, java.nio.file.StandardCopyOption.REPLACE_EXISTING);
        conn = DriverManager.getConnection("jdbc:sqlite:" + fileTmp);
    }

    @AfterEach
    public void don() throws Exception {
        if (conn != null) conn.close();
        Files.deleteIfExists(fileTmp);
    }

    @Test
    public void docDuSauBan() throws Exception {
        assertEquals(6, khoBan.docDanhSach(conn).size());
    }

    @Test
    public void luuRoiDocLai() throws Exception {
        List<Ban> ds = khoBan.docDanhSach(conn);
        ds.add(new Ban("B7", "san vuon", 4));
        khoBan.luuDanhSach(conn, ds);
        assertEquals(7, khoBan.docDanhSach(conn).size());
    }

    @Test
    public void trungKhoaChinhNenLoi() {
        assertThrows(Exception.class, () -> {
            var ps = conn.prepareStatement("INSERT INTO ban(soBan, khuVuc, sucChua, dangPhucVu) VALUES (?,?,?,?)");
            ps.setString(1, "B1");
            ps.setString(2, "trong nha");
            ps.setInt(3, 4);
            ps.setInt(4, 0);
            ps.executeUpdate();
        });
    }
}
