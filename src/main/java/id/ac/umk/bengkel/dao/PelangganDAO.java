
package id.ac.umk.bengkel.dao;

import id.ac.umk.bengkel.model.Pelanggan;
import id.ac.umk.bengkel.model.Reguler;
import id.ac.umk.bengkel.model.Member;
import id.ac.umk.bengkel.util.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PelangganDAO {

    // Menambahkan pelanggan
    public boolean tambah(Pelanggan pelanggan) {
        String sql = "INSERT INTO pelanggan "
                + "(nama_pelanggan, no_hp, alamat, jenis_pelanggan, diskon) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, pelanggan.getNamaPelanggan());
            ps.setString(2, pelanggan.getNoHp());
            ps.setString(3, pelanggan.getAlamat());
            ps.setString(4, pelanggan.getJenisPelanggan());

            double diskon = pelanggan.hitungDiskon(100);
            ps.setDouble(5, diskon);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Gagal menambah pelanggan: " + e.getMessage());
            return false;
        }
    }

    // Menampilkan semua pelanggan
    public List<Pelanggan> tampilSemua() {
        List<Pelanggan> daftar = new ArrayList<>();

        String sql = "SELECT * FROM pelanggan";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                String jenis = rs.getString("jenis_pelanggan");

                Pelanggan pelanggan;

                if ("MEMBER".equalsIgnoreCase(jenis)) {
                    pelanggan = new Member(
                            rs.getInt("id_pelanggan"),
                            rs.getString("nama_pelanggan"),
                            rs.getString("no_hp"),
                            rs.getString("alamat")
                    );
                } else {
                    pelanggan = new Reguler(
                            rs.getInt("id_pelanggan"),
                            rs.getString("nama_pelanggan"),
                            rs.getString("no_hp"),
                            rs.getString("alamat")
                    );
                }

                daftar.add(pelanggan);
            }

        } catch (SQLException e) {
            System.out.println("Gagal menampilkan pelanggan: " + e.getMessage());
        }

        return daftar;
    }

    // Mengubah data pelanggan
    public boolean ubah(Pelanggan pelanggan) {
        String sql = "UPDATE pelanggan SET nama_pelanggan=?, "
                + "no_hp=?, alamat=?, jenis_pelanggan=?, diskon=? "
                + "WHERE id_pelanggan=?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, pelanggan.getNamaPelanggan());
            ps.setString(2, pelanggan.getNoHp());
            ps.setString(3, pelanggan.getAlamat());
            ps.setString(4, pelanggan.getJenisPelanggan());
            ps.setDouble(5, pelanggan.hitungDiskon(100));
            ps.setInt(6, pelanggan.getIdPelanggan());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Gagal mengubah pelanggan: " + e.getMessage());
            return false;
        }
    }

    // Menghapus pelanggan
    public boolean hapus(int idPelanggan) {
        String sql = "DELETE FROM pelanggan WHERE id_pelanggan=?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idPelanggan);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Gagal menghapus pelanggan: " + e.getMessage());
            return false;
        }
    }

    // Mencari pelanggan berdasarkan nama
    public List<Pelanggan> cari(String keyword) {
        List<Pelanggan> daftar = new ArrayList<>();

        String sql = "SELECT * FROM pelanggan WHERE nama_pelanggan LIKE ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, "%" + keyword + "%");

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    String jenis = rs.getString("jenis_pelanggan");

                    Pelanggan pelanggan;

                    if ("MEMBER".equalsIgnoreCase(jenis)) {
                        pelanggan = new Member(
                                rs.getInt("id_pelanggan"),
                                rs.getString("nama_pelanggan"),
                                rs.getString("no_hp"),
                                rs.getString("alamat")
                        );
                    } else {
                        pelanggan = new Reguler(
                                rs.getInt("id_pelanggan"),
                                rs.getString("nama_pelanggan"),
                                rs.getString("no_hp"),
                                rs.getString("alamat")
                        );
                    }

                    daftar.add(pelanggan);
                }
            }

        } catch (SQLException e) {
            System.out.println("Gagal mencari pelanggan: " + e.getMessage());
        }

        return daftar;
    }
}
