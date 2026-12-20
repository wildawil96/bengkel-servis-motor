
package id.ac.umk.bengkel.dao;

import id.ac.umk.bengkel.util.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;

public class ServisDAO {

    // Menambahkan transaksi servis
    public boolean tambah(
            String kodeServis,
            int idPelanggan,
            int idPetugas,
            String noPolisi,
            String merkMotor,
            String tipeMotor,
            String keluhan) {

        String sql = "INSERT INTO servis "
                + "(kode_servis, id_pelanggan, id_petugas, "
                + "no_polisi, merk_motor, tipe_motor, "
                + "tanggal_servis, keluhan, total_biaya, status_servis) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, kodeServis);
            ps.setInt(2, idPelanggan);
            ps.setInt(3, idPetugas);
            ps.setString(4, noPolisi);
            ps.setString(5, merkMotor);
            ps.setString(6, tipeMotor);
            ps.setTimestamp(7, new Timestamp(System.currentTimeMillis()));
            ps.setString(8, keluhan);
            ps.setDouble(9, 0);
            ps.setString(10, "MENUNGGU");

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Gagal menambah servis: " + e.getMessage());
            return false;
        }
    }

    // Menampilkan semua transaksi servis
    public ResultSet tampilSemua() throws SQLException {

        Connection conn = DatabaseConnection.getConnection();

        String sql = "SELECT s.id_servis, s.kode_servis, "
                + "p.nama_pelanggan, s.no_polisi, "
                + "s.merk_motor, s.tipe_motor, "
                + "s.tanggal_servis, s.total_biaya, "
                + "s.status_servis "
                + "FROM servis s "
                + "JOIN pelanggan p "
                + "ON s.id_pelanggan = p.id_pelanggan "
                + "ORDER BY s.id_servis DESC";

        PreparedStatement ps = conn.prepareStatement(sql);

        return ps.executeQuery();
    }

    // Mengubah status servis
    public boolean ubahStatus(int idServis, String status) {

        String sql = "UPDATE servis SET status_servis=? "
                + "WHERE id_servis=?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, status);
            ps.setInt(2, idServis);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Gagal mengubah status: " + e.getMessage());
            return false;
        }
    }

    // Menghapus transaksi servis
    public boolean hapus(int idServis) {

        String sql = "DELETE FROM servis WHERE id_servis=?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idServis);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Gagal menghapus servis: " + e.getMessage());
            return false;
        }
    }
}
