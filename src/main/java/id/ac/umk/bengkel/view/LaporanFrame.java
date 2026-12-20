
package id.ac.umk.bengkel.view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.NumberFormat;
import java.util.Locale;

import id.ac.umk.bengkel.util.DatabaseConnection;

public class LaporanFrame extends JFrame {

    private JTextArea areaLaporan;
    private JTable tabelDetail;
    private DefaultTableModel modelDetail;

    private String kodeServisAktif = "";
    private boolean laporanSiapCetak = false;

    private final String[] kolomDetail = {
        "Nama Item",
        "Jenis",
        "Jumlah",
        "Harga Satuan",
        "Subtotal"
    };

    public LaporanFrame() {

        setTitle("Laporan Bengkel Servis Motor");
        setSize(900, 650);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(null);
        panel.setBackground(new Color(240, 244, 248));

        JLabel lblJudul = new JLabel("LAPORAN BENGKEL SERVIS MOTOR");
        lblJudul.setFont(new Font("Arial", Font.BOLD, 23));
        lblJudul.setForeground(new Color(25, 55, 90));
        lblJudul.setBounds(100, 20, 700, 40);
        lblJudul.setHorizontalAlignment(SwingConstants.CENTER);

        JButton btnLaporan1 = new JButton("Laporan Bukti Servis");
        btnLaporan1.setBounds(150, 80, 250, 40);

        JButton btnLaporan2 = new JButton("Laporan Rekap Servis");
        btnLaporan2.setBounds(450, 80, 250, 40);

        areaLaporan = new JTextArea();
        areaLaporan.setEditable(false);
        areaLaporan.setFont(new Font("Monospaced", Font.PLAIN, 13));

        JScrollPane scrollLaporan = new JScrollPane(areaLaporan);
        scrollLaporan.setBounds(40, 140, 800, 180);

        modelDetail = new DefaultTableModel(kolomDetail, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabelDetail = new JTable(modelDetail);

        JScrollPane scrollTabel = new JScrollPane(tabelDetail);
        scrollTabel.setBounds(40, 335, 800, 140);

        JButton btnCetak = new JButton("Cetak Laporan");
        btnCetak.setBounds(250, 510, 150, 40);

        JButton btnKembali = new JButton("Kembali");
        btnKembali.setBounds(450, 510, 150, 40);

        btnLaporan1.addActionListener(e -> cariBuktiServis());

        btnLaporan2.addActionListener(e -> tampilkanRekapServis());

        btnCetak.addActionListener(e -> cetakLaporan());

        btnKembali.addActionListener(e -> dispose());

        panel.add(lblJudul);
        panel.add(btnLaporan1);
        panel.add(btnLaporan2);
        panel.add(scrollLaporan);
        panel.add(scrollTabel);
        panel.add(btnCetak);
        panel.add(btnKembali);

        add(panel);
    }

    // ==========================================
    // LAPORAN 1 - BUKTI SERVIS
    // ==========================================

    private void cariBuktiServis() {

        String kode = JOptionPane.showInputDialog(
                this,
                "Masukkan kode servis:",
                "Cari Bukti Servis",
                JOptionPane.QUESTION_MESSAGE
        );

        if (kode == null || kode.trim().isEmpty()) {
            return;
        }

        tampilkanBuktiServis(kode.trim());
    }

    private void tampilkanBuktiServis(String kode) {

        String sql =
                "SELECT s.kode_servis, p.nama_pelanggan, "
                + "p.no_hp, s.no_polisi, s.merk_motor, "
                + "s.tipe_motor, s.tanggal_servis, s.keluhan, "
                + "s.total_biaya, s.status_servis, "
                + "pt.nama_petugas "
                + "FROM servis s "
                + "JOIN pelanggan p "
                + "ON s.id_pelanggan = p.id_pelanggan "
                + "JOIN petugas pt "
                + "ON s.id_petugas = pt.id_petugas "
                + "WHERE s.kode_servis = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, kode);

            try (ResultSet rs = ps.executeQuery()) {

                if (!rs.next()) {

                    JOptionPane.showMessageDialog(
                            this,
                            "Data servis tidak ditemukan."
                    );

                    return;
                }

                kodeServisAktif = kode;
                laporanSiapCetak = true;

                modelDetail.setColumnIdentifiers(kolomDetail);
                modelDetail.setRowCount(0);

                StringBuilder laporan = new StringBuilder();

                laporan.append("              BUKTI SERVIS MOTOR\n");
                laporan.append("================================================\n\n");

                laporan.append("Kode Servis    : ")
                        .append(rs.getString("kode_servis")).append("\n");

                laporan.append("Nama Pelanggan : ")
                        .append(rs.getString("nama_pelanggan")).append("\n");

                laporan.append("No. HP         : ")
                        .append(rs.getString("no_hp")).append("\n");

                laporan.append("Nomor Polisi   : ")
                        .append(rs.getString("no_polisi")).append("\n");

                laporan.append("Merk Motor     : ")
                        .append(rs.getString("merk_motor")).append("\n");

                laporan.append("Tipe Motor     : ")
                        .append(rs.getString("tipe_motor")).append("\n");

                laporan.append("Tanggal Servis : ")
                        .append(rs.getString("tanggal_servis")).append("\n");

                laporan.append("Keluhan        : ")
                        .append(rs.getString("keluhan")).append("\n");

                laporan.append("Petugas        : ")
                        .append(rs.getString("nama_petugas")).append("\n");

                laporan.append("Status         : ")
                        .append(rs.getString("status_servis")).append("\n\n");

                laporan.append("================================================\n");
                laporan.append("RINCIAN JASA DAN SPAREPART\n");
                laporan.append("================================================\n");

                areaLaporan.setText(laporan.toString());

                tampilkanDetailServis(conn, kode);

                areaLaporan.append("\nTotal Biaya : "
                        + formatRupiah(rs.getDouble("total_biaya")));

                areaLaporan.append("\n================================================");
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Gagal mengambil laporan: " + e.getMessage(),
                    "Kesalahan Database",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void tampilkanDetailServis(Connection conn, String kode)
            throws SQLException {

        String sql =
                "SELECT i.nama_item, i.jenis_item, "
                + "d.jumlah, d.harga_satuan, d.subtotal "
                + "FROM detail_servis d "
                + "JOIN servis s "
                + "ON d.id_servis = s.id_servis "
                + "JOIN item_servis i "
                + "ON d.id_item = i.id_item "
                + "WHERE s.kode_servis = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, kode);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    modelDetail.addRow(new Object[]{
                        rs.getString("nama_item"),
                        rs.getString("jenis_item"),
                        rs.getInt("jumlah"),
                        formatRupiah(rs.getDouble("harga_satuan")),
                        formatRupiah(rs.getDouble("subtotal"))
                    });
                }
            }
        }
    }

    // ==========================================
    // LAPORAN 2 - REKAP SERVIS
    // ==========================================

    private void tampilkanRekapServis() {

        String sql =
                "SELECT s.kode_servis, "
                + "p.nama_pelanggan, "
                + "pt.nama_petugas, "
                + "s.no_polisi, "
                + "s.tanggal_servis, "
                + "s.status_servis, "
                + "COUNT(d.id_detail) AS jumlah_rincian, "
                + "COALESCE(SUM(d.jumlah), 0) AS jumlah_item, "
                + "COALESCE(SUM(d.subtotal), 0) AS total_biaya "
                + "FROM servis s "
                + "JOIN pelanggan p "
                + "ON s.id_pelanggan = p.id_pelanggan "
                + "JOIN petugas pt "
                + "ON s.id_petugas = pt.id_petugas "
                + "LEFT JOIN detail_servis d "
                + "ON s.id_servis = d.id_servis "
                + "GROUP BY "
                + "s.id_servis, s.kode_servis, "
                + "p.nama_pelanggan, pt.nama_petugas, "
                + "s.no_polisi, s.tanggal_servis, "
                + "s.status_servis "
                + "ORDER BY s.id_servis DESC";

        modelDetail.setColumnIdentifiers(new String[]{
            "Kode Servis",
            "Pelanggan",
            "Petugas",
            "Jumlah Item",
            "Total Biaya"
        });

        modelDetail.setRowCount(0);

        kodeServisAktif = "REKAP";
        laporanSiapCetak = false;

        StringBuilder laporan = new StringBuilder();

        laporan.append("             LAPORAN REKAP SERVIS MOTOR\n");
        laporan.append("===============================================================\n\n");

        int jumlahTransaksi = 0;
        double totalPendapatan = 0;

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                jumlahTransaksi++;

                String kode = rs.getString("kode_servis");
                String pelanggan = rs.getString("nama_pelanggan");
                String petugas = rs.getString("nama_petugas");
                int jumlahItem = rs.getInt("jumlah_item");
                double total = rs.getDouble("total_biaya");

                totalPendapatan += total;

                modelDetail.addRow(new Object[]{
                    kode,
                    pelanggan,
                    petugas,
                    jumlahItem,
                    formatRupiah(total)
                });

                laporan.append("Kode Servis : ")
                        .append(kode).append("\n");

                laporan.append("Pelanggan   : ")
                        .append(pelanggan).append("\n");

                laporan.append("Petugas     : ")
                        .append(petugas).append("\n");

                laporan.append("No Polisi   : ")
                        .append(rs.getString("no_polisi")).append("\n");

                laporan.append("Tanggal     : ")
                        .append(rs.getString("tanggal_servis")).append("\n");

                laporan.append("Jumlah Item : ")
                        .append(jumlahItem).append("\n");

                laporan.append("Rincian     : ")
                        .append(rs.getInt("jumlah_rincian")).append("\n");

                laporan.append("Total Biaya : ")
                        .append(formatRupiah(total)).append("\n");

                laporan.append("Status      : ")
                        .append(rs.getString("status_servis")).append("\n");

                laporan.append("---------------------------------------------------------------\n");
            }

            laporan.append("\nRINGKASAN LAPORAN\n");
            laporan.append("===============================================================\n");

            laporan.append("Jumlah Transaksi : ")
                    .append(jumlahTransaksi).append("\n");

            laporan.append("Total Pendapatan : ")
                    .append(formatRupiah(totalPendapatan)).append("\n");

            laporan.append("===============================================================");

            areaLaporan.setText(laporan.toString());

            laporanSiapCetak = true;

            if (jumlahTransaksi == 0) {

                JOptionPane.showMessageDialog(
                        this,
                        "Belum ada data transaksi servis.",
                        "Informasi",
                        JOptionPane.INFORMATION_MESSAGE
                );
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Gagal membuat laporan rekap: "
                    + e.getMessage(),
                    "Kesalahan Database",
                    JOptionPane.ERROR_MESSAGE
            );

            e.printStackTrace();
        }
    }

    // ==========================================
    // FORMAT RUPIAH
    // ==========================================

    private String formatRupiah(double angka) {

        NumberFormat format = NumberFormat.getCurrencyInstance(
                new Locale("id", "ID")
        );

        return format.format(angka);
    }

    // ==========================================
    // CETAK LAPORAN
    // ==========================================

    private void cetakLaporan() {

        if (!laporanSiapCetak) {

            JOptionPane.showMessageDialog(
                    this,
                    "Tampilkan laporan terlebih dahulu."
            );

            return;
        }

        try {

            areaLaporan.print();

        } catch (java.awt.print.PrinterException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Gagal mencetak laporan: " + e.getMessage()
            );
        }
    }
}
