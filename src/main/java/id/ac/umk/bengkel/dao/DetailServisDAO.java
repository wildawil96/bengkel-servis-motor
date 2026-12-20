
package id.ac.umk.bengkel.dao;

import id.ac.umk.bengkel.util.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DetailServisDAO {

    // Menambahkan detail transaksi dengan commit dan rollback
    public boolean tambah(
            int idServis,
            int idItem,
            int jumlah,
            double hargaSatuan) {

        String sqlItem =
                "SELECT jenis_item, stok, harga "
                + "FROM item_servis WHERE id_item=? FOR UPDATE";

        String sqlDetail =
                "INSERT INTO detail_servis "
                + "(id_servis, id_item, jumlah, harga_satuan, subtotal) "
                + "VALUES (?, ?, ?, ?, ?)";

        String sqlStok =
                "UPDATE item_servis SET stok = stok - ? "
                + "WHERE id_item=? AND stok >= ?";

        String sqlTotal =
                "UPDATE servis SET total_biaya = "
                + "(SELECT COALESCE(SUM(subtotal), 0) "
                + "FROM detail_servis WHERE id_servis=?) "
                + "WHERE id_servis=?";

        try (Connection conn = DatabaseConnection.getConnection()) {

            conn.setAutoCommit(false);

            try {

                String jenisItem;
                int stok;
                double hargaDatabase;

                // 1. Periksa item dan kunci baris item
                try (PreparedStatement ps =
                        conn.prepareStatement(sqlItem)) {

                    ps.setInt(1, idItem);

                    try (ResultSet rs = ps.executeQuery()) {

                        if (!rs.next()) {
                            throw new SQLException(
                                    "Item jasa atau sparepart tidak ditemukan."
                            );
                        }

                        jenisItem = rs.getString("jenis_item");
                        stok = rs.getInt("stok");
                        hargaDatabase = rs.getDouble("harga");
                    }
                }

                // 2. Validasi harga dan stok
                if (hargaSatuan <= 0 || jumlah <= 0) {
                    throw new SQLException(
                            "Harga dan jumlah harus lebih dari nol."
                    );
                }

                if (Math.abs(hargaDatabase - hargaSatuan) > 0.001) {
                    throw new SQLException(
                            "Harga item berubah. Silakan muat ulang data."
                    );
                }

                boolean sparepart =
                        "SPAREPART".equalsIgnoreCase(jenisItem);

                if (sparepart && stok < jumlah) {
                    throw new SQLException(
                            "Stok sparepart tidak mencukupi. "
                            + "Stok tersedia: " + stok
                    );
                }

                // 3. Simpan detail transaksi
                double subtotal = hargaDatabase * jumlah;

                try (PreparedStatement ps =
                        conn.prepareStatement(sqlDetail)) {

                    ps.setInt(1, idServis);
                    ps.setInt(2, idItem);
                    ps.setInt(3, jumlah);
                    ps.setDouble(4, hargaDatabase);
                    ps.setDouble(5, subtotal);

                    if (ps.executeUpdate() <= 0) {
                        throw new SQLException(
                                "Gagal menyimpan detail transaksi."
                        );
                    }
                }

                // 4. Kurangi stok hanya untuk sparepart
                if (sparepart) {

                    try (PreparedStatement ps =
                            conn.prepareStatement(sqlStok)) {

                        ps.setInt(1, jumlah);
                        ps.setInt(2, idItem);
                        ps.setInt(3, jumlah);

                        if (ps.executeUpdate() <= 0) {
                            throw new SQLException(
                                    "Gagal mengurangi stok sparepart."
                            );
                        }
                    }
                }

                // 5. Perbarui total biaya transaksi
                try (PreparedStatement ps =
                        conn.prepareStatement(sqlTotal)) {

                    ps.setInt(1, idServis);
                    ps.setInt(2, idServis);

                    if (ps.executeUpdate() <= 0) {
                        throw new SQLException(
                                "Transaksi servis tidak ditemukan."
                        );
                    }
                }

                // 6. Simpan seluruh perubahan
                conn.commit();
                return true;

            } catch (SQLException e) {

                conn.rollback();

                System.out.println(
                        "Transaksi detail dibatalkan: " + e.getMessage()
                );

                throw e;

            } finally {
                conn.setAutoCommit(true);
            }

        } catch (SQLException e) {

            System.out.println(
                    "Gagal menambah detail servis: " + e.getMessage()
            );

            return false;
        }
    }

    // Menghapus detail berdasarkan ID servis
    public boolean hapusBerdasarkanServis(int idServis) {

        String sql = "DELETE FROM detail_servis WHERE id_servis=?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idServis);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {

            System.out.println(
                    "Gagal menghapus detail servis: " + e.getMessage()
            );

            return false;
        }
    }

    // Menghitung total biaya detail servis
    public double hitungTotal(int idServis) {

        String sql =
                "SELECT COALESCE(SUM(subtotal), 0) AS total "
                + "FROM detail_servis WHERE id_servis=?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idServis);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return rs.getDouble("total");
                }
            }

        } catch (SQLException e) {

            System.out.println(
                    "Gagal menghitung total: " + e.getMessage()
            );
        }

        return 0;
    }
}
