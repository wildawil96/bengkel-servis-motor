
package id.ac.umk.bengkel.dao;

import id.ac.umk.bengkel.util.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class PetugasDAO {

    // Memeriksa login petugas
    public boolean login(String username, String password) {

        String sql = "SELECT * FROM petugas "
                + "WHERE username = ? AND password = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, password);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }

        } catch (SQLException e) {
            System.out.println("Login gagal: " + e.getMessage());
            return false;
        }
    }

    // Mengambil nama petugas setelah login
    public String ambilNamaPetugas(String username) {

        String sql = "SELECT nama_petugas FROM petugas "
                + "WHERE username = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, username);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getString("nama_petugas");
                }
            }

        } catch (SQLException e) {
            System.out.println("Gagal mengambil nama petugas: "
                    + e.getMessage());
        }

        return null;
    }

    // Mengambil ID petugas setelah login
    public int ambilIdPetugas(String username) {

        String sql = "SELECT id_petugas FROM petugas "
                + "WHERE username = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, username);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("id_petugas");
                }
            }

        } catch (SQLException e) {
            System.out.println("Gagal mengambil ID petugas: "
                    + e.getMessage());
        }

        return -1;
    }
}
