package test;

import java.sql.Connection;
import java.sql.DriverManager;

/** Buổi 11 — chạy thử các thao tác CSDL của cả buổi. */
public class TestDoc {
    public static void main(String[] args) throws Exception {
        String url = "jdbc:sqlite:quanan.db";
        try (Connection conn = DriverManager.getConnection(url)) {
            conn.createStatement().executeUpdate("PRAGMA foreign_keys = ON");
            System.out.println("Da noi " + url);
        }
    }
}
