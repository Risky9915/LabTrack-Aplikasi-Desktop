package config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    private static final String DB_URL = "jdbc:sqlite:database/labtrack.db";

    public static Connection getConnection() {
        try {
            Connection conn = DriverManager.getConnection(DB_URL);
            System.out.println("Koneksi ke SQLite BERHASIL");
            return conn;
        } catch (SQLException e) {
            System.out.println("Koneksi ke SQLite GAGAL");
            e.printStackTrace();
            return null;
        }
    }
}
