
package id.ac.umk.bengkel.view;

import id.ac.umk.bengkel.dao.PelangganDAO;
import id.ac.umk.bengkel.dao.ServisDAO;
import id.ac.umk.bengkel.dao.ItemServisDAO;
import id.ac.umk.bengkel.model.Pelanggan;
import id.ac.umk.bengkel.model.ItemServis;
import id.ac.umk.bengkel.service.DetailServisService;
import id.ac.umk.bengkel.util.DatabaseConnection;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.NumberFormat;
import java.util.Locale;

public class TransaksiServisFrame extends JFrame {

    private JTextField txtKode;
    private JTextField txtNoPolisi;
    private JTextField txtMerk;
    private JTextField txtTipe;
    private JTextField txtKeluhan;
    private JTextField txtJumlah;

    private JComboBox<Pelanggan> cmbPelanggan;
    private JComboBox<ItemServis> cmbItem;

    private JTable tabelServis;
    private JTable tabelDetail;

    private DefaultTableModel modelServis;
    private DefaultTableModel modelDetail;

    private PelangganDAO pelangganDAO;
    private ServisDAO servisDAO;
    private ItemServisDAO itemDAO;
    private DetailServisService detailService;

    private JLabel lblTotal;

    private int idPetugas;
    private int idServisTerpilih = -1;

    public TransaksiServisFrame(int idPetugas) {

        this.idPetugas = idPetugas;

        pelangganDAO = new PelangganDAO();
        servisDAO = new ServisDAO();
        itemDAO = new ItemServisDAO();
        detailService = new DetailServisService();

        setTitle("Transaksi Servis Motor");
        setSize(1150, 800);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        buatFormServis();
        buatTabel();
        buatPanelDetail();

        isiPelanggan();
        isiItem();
        tampilData();
    }

    private void buatFormServis() {

        JPanel utama = new JPanel(new BorderLayout(5, 5));
        utama.setBorder(BorderFactory.createEmptyBorder(10, 15, 5, 15));
        utama.setBackground(new Color(240, 244, 248));

        JLabel judul = new JLabel(
                "TRANSAKSI SERVIS MOTOR",
                SwingConstants.CENTER
        );
        judul.setFont(new Font("Arial", Font.BOLD, 23));

        JPanel form = new JPanel(new GridLayout(3, 4, 10, 8));

        txtKode = new JTextField();
        txtKode.setEditable(false);
        buatKodeServis();

        cmbPelanggan = new JComboBox<>();

        txtNoPolisi = new JTextField();
        txtMerk = new JTextField();
        txtTipe = new JTextField();
        txtKeluhan = new JTextField();

        form.add(new JLabel("Kode Servis"));
        form.add(txtKode);
        form.add(new JLabel("Pelanggan"));
        form.add(cmbPelanggan);

        form.add(new JLabel("Nomor Polisi"));
        form.add(txtNoPolisi);
        form.add(new JLabel("Merk Motor"));
        form.add(txtMerk);

        form.add(new JLabel("Tipe Motor"));
        form.add(txtTipe);
        form.add(new JLabel("Keluhan"));
        form.add(txtKeluhan);

        JButton btnSimpan = new JButton("Simpan Servis");
        JButton btnRefresh = new JButton("Refresh");

        btnSimpan.addActionListener(e -> simpanServis());
        btnRefresh.addActionListener(e -> {
            isiPelanggan();
            isiItem();
            tampilData();
        });

        JPanel tombol = new JPanel(new FlowLayout(FlowLayout.LEFT));
        tombol.add(btnSimpan);
        tombol.add(btnRefresh);

        JPanel bagianAtas = new JPanel(new BorderLayout(5, 10));
        bagianAtas.add(judul, BorderLayout.NORTH);
        bagianAtas.add(form, BorderLayout.CENTER);
        bagianAtas.add(tombol, BorderLayout.SOUTH);

        utama.add(bagianAtas, BorderLayout.CENTER);

        add(utama, BorderLayout.NORTH);
    }

    private void buatTabel() {

        modelServis = new DefaultTableModel(
                new String[]{
                    "ID",
                    "Kode Servis",
                    "Pelanggan",
                    "No Polisi",
                    "Merk Motor",
                    "Tipe Motor",
                    "Tanggal",
                    "Total Biaya",
                    "Status"
                }, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabelServis = new JTable(modelServis);
        tabelServis.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        modelDetail = new DefaultTableModel(
                new String[]{
                    "ID Detail",
                    "Nama Item",
                    "Jenis",
                    "Jumlah",
                    "Harga Satuan",
                    "Subtotal"
                }, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabelDetail = new JTable(modelDetail);

        JPanel panelServis = new JPanel(new BorderLayout());
        panelServis.setBorder(
                BorderFactory.createTitledBorder(
                        "Daftar Transaksi Servis - Pilih transaksi"
                )
        );
        panelServis.add(
                new JScrollPane(tabelServis),
                BorderLayout.CENTER
        );

        JPanel panelDetail = new JPanel(new BorderLayout());
        panelDetail.setBorder(
                BorderFactory.createTitledBorder(
                        "Detail Jasa dan Sparepart"
                )
        );
        panelDetail.add(
                new JScrollPane(tabelDetail),
                BorderLayout.CENTER
        );

        JSplitPane pemisah = new JSplitPane(
                JSplitPane.VERTICAL_SPLIT,
                panelServis,
                panelDetail
        );

        pemisah.setResizeWeight(0.5);

        add(pemisah, BorderLayout.CENTER);

        tabelServis.getSelectionModel().addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting()) {

                int baris = tabelServis.getSelectedRow();

                if (baris >= 0) {

                    int barisModel =
                            tabelServis.convertRowIndexToModel(baris);

                    idServisTerpilih =
                            Integer.parseInt(
                                    modelServis.getValueAt(
                                            barisModel, 0
                                    ).toString()
                            );

                    tampilDetail(idServisTerpilih);

                }
            }
        });
    }

    private void buatPanelDetail() {

        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        panel.setBorder(
                BorderFactory.createTitledBorder(
                        "Tambah Jasa / Sparepart"
                )
        );

        cmbItem = new JComboBox<>();
        cmbItem.setPreferredSize(new Dimension(330, 30));

        cmbItem.setRenderer(new DefaultListCellRenderer() {

            @Override
            public Component getListCellRendererComponent(
                    JList<?> list,
                    Object value,
                    int index,
                    boolean isSelected,
                    boolean cellHasFocus
            ) {

                super.getListCellRendererComponent(
                        list, value, index, isSelected, cellHasFocus
                );

                if (value instanceof ItemServis) {

                    ItemServis item = (ItemServis) value;

                    String teks = item.getNamaItem()
                            + " - " + item.getJenisItem()
                            + " - " + formatRupiah(item.getHarga());

                    if ("SPAREPART".equalsIgnoreCase(
                            item.getJenisItem())) {
                        teks += " - Stok: " + item.getStok();
                    }

                    setText(teks);
                }

                return this;
            }
        });

        txtJumlah = new JTextField("1", 5);

        JButton btnTambah = new JButton("Tambah Item");

        lblTotal = new JLabel("Total Biaya: Rp 0");
        lblTotal.setFont(new Font("Arial", Font.BOLD, 16));

        btnTambah.addActionListener(e -> tambahDetail());

        panel.add(new JLabel("Pilih Item:"));
        panel.add(cmbItem);

        panel.add(new JLabel("Jumlah:"));
        panel.add(txtJumlah);

        panel.add(btnTambah);
        panel.add(lblTotal);

        add(panel, BorderLayout.SOUTH);
    }

    private void buatKodeServis() {
        txtKode.setText("SRV-" + System.currentTimeMillis());
    }

    private void isiPelanggan() {

        cmbPelanggan.removeAllItems();

        try {

            for (Pelanggan p : pelangganDAO.tampilSemua()) {
                cmbPelanggan.addItem(p);
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Gagal mengambil data pelanggan: " + e.getMessage()
            );
        }
    }

    private void isiItem() {

        cmbItem.removeAllItems();

        try {

            for (ItemServis item : itemDAO.tampilSemua()) {
                cmbItem.addItem(item);
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Gagal mengambil data jasa dan sparepart: "
                    + e.getMessage()
            );
        }
    }

    private void simpanServis() {

        if (cmbPelanggan.getSelectedItem() == null
                || txtNoPolisi.getText().trim().isEmpty()
                || txtMerk.getText().trim().isEmpty()
                || txtTipe.getText().trim().isEmpty()
                || txtKeluhan.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Lengkapi semua data servis terlebih dahulu!",
                    "Peringatan",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        Pelanggan pelanggan =
                (Pelanggan) cmbPelanggan.getSelectedItem();

        String kodeBaru = txtKode.getText().trim();

        try {

            boolean berhasil = servisDAO.tambah(
                    kodeBaru,
                    pelanggan.getIdPelanggan(),
                    idPetugas,
                    txtNoPolisi.getText().trim(),
                    txtMerk.getText().trim(),
                    txtTipe.getText().trim(),
                    txtKeluhan.getText().trim()
            );

            if (berhasil) {

                JOptionPane.showMessageDialog(
                        this,
                        "Transaksi servis berhasil disimpan!\n"
                        + "Selanjutnya pilih transaksi tersebut "
                        + "untuk menambahkan jasa atau sparepart."
                );

                buatKodeServis();
                txtNoPolisi.setText("");
                txtMerk.setText("");
                txtTipe.setText("");
                txtKeluhan.setText("");

                tampilData();
                pilihKodeServis(kodeBaru);

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Gagal menyimpan transaksi servis.",
                        "Gagal",
                        JOptionPane.ERROR_MESSAGE
                );
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Kesalahan saat menyimpan transaksi:\n"
                    + e.getMessage(),
                    "Kesalahan",
                    JOptionPane.ERROR_MESSAGE
            );

            e.printStackTrace();
        }
    }

    private void tampilData() {

        int idSebelumnya = idServisTerpilih;

        modelServis.setRowCount(0);

        String sql =
                "SELECT s.id_servis, s.kode_servis, "
                + "p.nama_pelanggan, s.no_polisi, "
                + "s.merk_motor, s.tipe_motor, "
                + "s.tanggal_servis, s.total_biaya, "
                + "s.status_servis "
                + "FROM servis s "
                + "JOIN pelanggan p "
                + "ON s.id_pelanggan = p.id_pelanggan "
                + "ORDER BY s.id_servis DESC";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                modelServis.addRow(new Object[]{
                    rs.getInt("id_servis"),
                    rs.getString("kode_servis"),
                    rs.getString("nama_pelanggan"),
                    rs.getString("no_polisi"),
                    rs.getString("merk_motor"),
                    rs.getString("tipe_motor"),
                    rs.getTimestamp("tanggal_servis"),
                    formatRupiah(rs.getDouble("total_biaya")),
                    rs.getString("status_servis")
                });
            }

            boolean ditemukan = false;

            for (int i = 0; i < modelServis.getRowCount(); i++) {

                int id = Integer.parseInt(
                        modelServis.getValueAt(i, 0).toString()
                );

                if (id == idSebelumnya) {
                    tabelServis.setRowSelectionInterval(i, i);
                    ditemukan = true;
                    break;
                }
            }

            if (!ditemukan && modelServis.getRowCount() > 0) {
                tabelServis.setRowSelectionInterval(0, 0);
            }

            if (modelServis.getRowCount() == 0) {
                idServisTerpilih = -1;
                modelDetail.setRowCount(0);
                lblTotal.setText("Total Biaya: Rp 0");
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Gagal menampilkan transaksi:\n" + e.getMessage(),
                    "Kesalahan Database",
                    JOptionPane.ERROR_MESSAGE
            );

            e.printStackTrace();
        }
    }

    private void pilihKodeServis(String kode) {

        for (int i = 0; i < modelServis.getRowCount(); i++) {

            String kodeTabel =
                    modelServis.getValueAt(i, 1).toString();

            if (kode.equals(kodeTabel)) {
                tabelServis.setRowSelectionInterval(i, i);
                return;
            }
        }
    }

    private void tampilDetail(int idServis) {

        modelDetail.setRowCount(0);

        String sql =
                "SELECT d.id_detail, i.nama_item, "
                + "i.jenis_item, d.jumlah, "
                + "d.harga_satuan, d.subtotal "
                + "FROM detail_servis d "
                + "JOIN item_servis i "
                + "ON d.id_item = i.id_item "
                + "WHERE d.id_servis = ? "
                + "ORDER BY d.id_detail";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idServis);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    modelDetail.addRow(new Object[]{
                        rs.getInt("id_detail"),
                        rs.getString("nama_item"),
                        rs.getString("jenis_item"),
                        rs.getInt("jumlah"),
                        formatRupiah(rs.getDouble("harga_satuan")),
                        formatRupiah(rs.getDouble("subtotal"))
                    });
                }
            }

            double total = detailService.hitungTotal(idServis);

            lblTotal.setText(
                    "Total Biaya: " + formatRupiah(total)
            );

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Gagal menampilkan detail servis:\n"
                    + e.getMessage(),
                    "Kesalahan Database",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void tambahDetail() {

        if (idServisTerpilih <= 0) {

            JOptionPane.showMessageDialog(
                    this,
                    "Pilih transaksi servis terlebih dahulu!"
            );
            return;
        }

        ItemServis item =
                (ItemServis) cmbItem.getSelectedItem();

        if (item == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "Belum ada item jasa atau sparepart."
            );
            return;
        }

        int jumlah;

        try {

            jumlah = Integer.parseInt(txtJumlah.getText().trim());

            if (jumlah <= 0) {
                throw new NumberFormatException();
            }

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Jumlah harus berupa angka lebih dari nol!",
                    "Peringatan",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        if ("SPAREPART".equalsIgnoreCase(item.getJenisItem())
                && jumlah > item.getStok()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Stok sparepart tidak mencukupi!\n"
                    + "Stok tersedia: " + item.getStok(),
                    "Peringatan",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        boolean berhasil = detailService.tambahDetail(
                idServisTerpilih,
                item.getIdItem(),
                jumlah,
                item.getHarga()
        );

        if (berhasil) {

            JOptionPane.showMessageDialog(
                    this,
                    "Item berhasil ditambahkan ke transaksi!"
            );

            txtJumlah.setText("1");

            isiItem();
            tampilData();
            tampilDetail(idServisTerpilih);

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Gagal menambahkan item.\n"
                    + "Periksa stok sparepart dan pesan kesalahan "
                    + "di Terminal VS Code.",
                    "Gagal",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private String formatRupiah(double angka) {

        NumberFormat format =
                NumberFormat.getCurrencyInstance(
                        new Locale("id", "ID")
                );

        return format.format(angka);
    }
}
