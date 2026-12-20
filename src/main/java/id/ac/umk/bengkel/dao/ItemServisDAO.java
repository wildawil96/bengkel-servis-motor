
package id.ac.umk.bengkel.dao;

import id.ac.umk.bengkel.model.ItemServis;
import id.ac.umk.bengkel.model.Jasa;
import id.ac.umk.bengkel.model.Sparepart;
import id.ac.umk.bengkel.util.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ItemServisDAO {

    // Menambahkan jasa atau sparepart
    public boolean tambah(ItemServis item) {
        String sql = "INSERT INTO item_servis "
                + "(nama_item, jenis_item, harga, stok, satuan, keterangan) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, item.getNamaItem());
            ps.setString(2, item.getJenisItem());
            ps.setDouble(3, item.getHarga());
            ps.setInt(4, item.getStok());
            ps.setString(5, item.getSatuan());
            ps.setString(6, item.getKeterangan());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Gagal menambah item: " + e.getMessage());
            return false;
        }
    }

    // Mengambil semua data jasa dan sparepart
    public List<ItemServis> tampilSemua() {
        List<ItemServis> daftar = new ArrayList<>();

        String sql = "SELECT * FROM item_servis";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                daftar.add(buatItemDariResultSet(rs));
            }

        } catch (SQLException e) {
            System.out.println("Gagal menampilkan item: " + e.getMessage());
        }

        return daftar;
    }

    // Membuat objek berdasarkan jenis item
    private ItemServis buatItemDariResultSet(ResultSet rs)
            throws SQLException {

        int id = rs.getInt("id_item");
        String nama = rs.getString("nama_item");
        String jenis = rs.getString("jenis_item");
        double harga = rs.getDouble("harga");
        int stok = rs.getInt("stok");
        String satuan = rs.getString("satuan");
        String keterangan = rs.getString("keterangan");

        if ("SPAREPART".equalsIgnoreCase(jenis)) {
            return new Sparepart(
                    id, nama, harga, stok, satuan, keterangan
            );
        }

        return new Jasa(
                id, nama, harga, stok, satuan, keterangan
        );
    }

    // Mengubah data item
    public boolean ubah(ItemServis item) {
        String sql = "UPDATE item_servis SET nama_item=?, "
                + "jenis_item=?, harga=?, stok=?, satuan=?, "
                + "keterangan=? WHERE id_item=?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, item.getNamaItem());
            ps.setString(2, item.getJenisItem());
            ps.setDouble(3, item.getHarga());
            ps.setInt(4, item.getStok());
            ps.setString(5, item.getSatuan());
            ps.setString(6, item.getKeterangan());
            ps.setInt(7, item.getIdItem());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Gagal mengubah item: " + e.getMessage());
            return false;
        }
    }

    // Menghapus item berdasarkan ID
    public boolean hapus(int idItem) {
        String sql = "DELETE FROM item_servis WHERE id_item=?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idItem);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Gagal menghapus item: " + e.getMessage());
            return false;
        }
    }

    // Mencari item berdasarkan nama
    public List<ItemServis> cari(String keyword) {
        List<ItemServis> daftar = new ArrayList<>();

        String sql = "SELECT * FROM item_servis WHERE nama_item LIKE ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, "%" + keyword + "%");

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    daftar.add(buatItemDariResultSet(rs));
                }
            }

        } catch (SQLException e) {
            System.out.println("Gagal mencari item: " + e.getMessage());
        }

        return daftar;
    }
}
