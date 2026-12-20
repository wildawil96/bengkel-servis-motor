
package id.ac.umk.bengkel.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    // Konfigurasi database
    private static final String URL =
            "jdbc:mysql://localhost:3306/bengkel_servis_motor";

    private static final String USER = "root";
    private static final String PASSWORD = "";

    // Membuat koneksi database
    public static Connection getConnection() throws SQLException {

        return DriverManager.getConnection(
                URL,
                USER,
                PASSWORD
        );
    }

    // Menguji koneksi database
    public static void main(String[] args) {

        try (Connection connection = getConnection()) {

            System.out.println("================================");
            System.out.println("KONEKSI DATABASE BERHASIL!");
            System.out.println("Database: bengkel_servis_motor");
            System.out.println("================================");

        } catch (SQLException e) {

            System.out.println("KONEKSI DATABASE GAGAL!");
            System.out.println("Penyebab: " + e.getMessage());

        }
    }
}
