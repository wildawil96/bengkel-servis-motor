
package id.ac.umk.bengkel.view;

import id.ac.umk.bengkel.dao.ItemServisDAO;
import id.ac.umk.bengkel.model.ItemServis;
import id.ac.umk.bengkel.model.Jasa;
import id.ac.umk.bengkel.model.Sparepart;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class ItemServisFrame extends JFrame {

    private JTextField txtNama;
    private JTextField txtHarga;
    private JTextField txtStok;
    private JTextField txtSatuan;
    private JTextField txtKeterangan;
    private JTextField txtCari;

    private JComboBox<String> cmbJenis;

    private JTable tabel;
    private DefaultTableModel model;

    private ItemServisDAO itemDAO;
    private int idTerpilih = -1;

    public ItemServisFrame() {

        itemDAO = new ItemServisDAO();

        setTitle("Data Jasa dan Sparepart");
        setSize(900, 650);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(null);
        panel.setBackground(new Color(240, 244, 248));

        JLabel judul = new JLabel("DATA JASA & SPAREPART");
        judul.setFont(new Font("Arial", Font.BOLD, 23));
        judul.setBounds(280, 15, 400, 35);

        JLabel lblNama = new JLabel("Nama Item");
        lblNama.setBounds(30, 70, 120, 25);

        txtNama = new JTextField();
        txtNama.setBounds(150, 70, 230, 30);

        JLabel lblJenis = new JLabel("Jenis Item");
        lblJenis.setBounds(30, 110, 120, 25);

        cmbJenis = new JComboBox<>(
                new String[]{"JASA", "SPAREPART"}
        );
        cmbJenis.setBounds(150, 110, 230, 30);

        JLabel lblHarga = new JLabel("Harga");
        lblHarga.setBounds(30, 150, 120, 25);

        txtHarga = new JTextField();
        txtHarga.setBounds(150, 150, 230, 30);

        JLabel lblStok = new JLabel("Stok");
        lblStok.setBounds(30, 190, 120, 25);

        txtStok = new JTextField();
        txtStok.setBounds(150, 190, 230, 30);

        JLabel lblSatuan = new JLabel("Satuan");
        lblSatuan.setBounds(450, 70, 120, 25);

        txtSatuan = new JTextField();
        txtSatuan.setBounds(570, 70, 230, 30);

        JLabel lblKeterangan = new JLabel("Keterangan");
        lblKeterangan.setBounds(450, 110, 120, 25);

        txtKeterangan = new JTextField();
        txtKeterangan.setBounds(570, 110, 230, 30);

        JButton btnTambah = new JButton("Tambah");
        btnTambah.setBounds(450, 165, 100, 35);

        JButton btnUbah = new JButton("Ubah");
        btnUbah.setBounds(560, 165, 100, 35);

        JButton btnHapus = new JButton("Hapus");
        btnHapus.setBounds(670, 165, 100, 35);

        JButton btnReset = new JButton("Reset");
        btnReset.setBounds(780, 165, 80, 35);

        txtCari = new JTextField();
        txtCari.setBounds(570, 220, 200, 30);

        JButton btnCari = new JButton("Cari");
        btnCari.setBounds(780, 220, 80, 30);

        model = new DefaultTableModel(
                new String[]{
                    "ID", "Nama Item", "Jenis",
                    "Harga", "Stok", "Satuan", "Keterangan"
                }, 0
        );

        tabel = new JTable(model);

        JScrollPane scroll = new JScrollPane(tabel);
        scroll.setBounds(30, 270, 830, 300);

        tabel.getSelectionModel().addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting()
                    && tabel.getSelectedRow() != -1) {

                int baris = tabel.getSelectedRow();

                idTerpilih = Integer.parseInt(
                        model.getValueAt(baris, 0).toString()
                );

                txtNama.setText(model.getValueAt(baris, 1).toString());
                cmbJenis.setSelectedItem(model.getValueAt(baris, 2));
                txtHarga.setText(model.getValueAt(baris, 3).toString());
                txtStok.setText(model.getValueAt(baris, 4).toString());
                txtSatuan.setText(model.getValueAt(baris, 5).toString());
                txtKeterangan.setText(model.getValueAt(baris, 6).toString());
            }
        });

        btnTambah.addActionListener(e -> tambahItem());
        btnUbah.addActionListener(e -> ubahItem());
        btnHapus.addActionListener(e -> hapusItem());
        btnReset.addActionListener(e -> resetForm());
        btnCari.addActionListener(e -> cariItem());

        panel.add(judul);
        panel.add(lblNama);
        panel.add(txtNama);
        panel.add(lblJenis);
        panel.add(cmbJenis);
        panel.add(lblHarga);
        panel.add(txtHarga);
        panel.add(lblStok);
        panel.add(txtStok);
        panel.add(lblSatuan);
        panel.add(txtSatuan);
        panel.add(lblKeterangan);
        panel.add(txtKeterangan);
        panel.add(btnTambah);
        panel.add(btnUbah);
        panel.add(btnHapus);
        panel.add(btnReset);
        panel.add(txtCari);
        panel.add(btnCari);
        panel.add(scroll);

        add(panel);

        tampilData();
    }

    private ItemServis buatObjekItem(int id) {

        String nama = txtNama.getText().trim();
        double harga = Double.parseDouble(txtHarga.getText().trim());
        int stok = Integer.parseInt(txtStok.getText().trim());
        String satuan = txtSatuan.getText().trim();
        String keterangan = txtKeterangan.getText().trim();

        if ("SPAREPART".equals(cmbJenis.getSelectedItem())) {
            return new Sparepart(
                    id, nama, harga, stok, satuan, keterangan
            );
        }

        return new Jasa(
                id, nama, harga, stok, satuan, keterangan
        );
    }

    private boolean validasi() {

        try {
            if (txtNama.getText().trim().isEmpty()
                    || txtHarga.getText().trim().isEmpty()
                    || txtStok.getText().trim().isEmpty()
                    || txtSatuan.getText().trim().isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Lengkapi semua kolom terlebih dahulu!"
                );

                return false;
            }

            double harga = Double.parseDouble(txtHarga.getText());
            int stok = Integer.parseInt(txtStok.getText());

            if (harga <= 0 || stok < 0) {
                JOptionPane.showMessageDialog(
                        this,
                        "Harga harus lebih dari 0 dan stok tidak boleh negatif!"
                );
                return false;
            }

            return true;

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(
                    this,
                    "Harga dan stok harus berupa angka!"
            );
            return false;
        }
    }

    private void tambahItem() {

        if (!validasi()) return;

        if (itemDAO.tambah(buatObjekItem(0))) {
            JOptionPane.showMessageDialog(this, "Item berhasil ditambahkan!");
            resetForm();
            tampilData();
        } else {
            JOptionPane.showMessageDialog(this, "Gagal menambahkan item!");
        }
    }

    private void ubahItem() {

        if (idTerpilih == -1) {
            JOptionPane.showMessageDialog(this, "Pilih item terlebih dahulu!");
            return;
        }

        if (!validasi()) return;

        if (itemDAO.ubah(buatObjekItem(idTerpilih))) {
            JOptionPane.showMessageDialog(this, "Item berhasil diubah!");
            resetForm();
            tampilData();
        } else {
            JOptionPane.showMessageDialog(this, "Gagal mengubah item!");
        }
    }

    private void hapusItem() {

        if (idTerpilih == -1) {
            JOptionPane.showMessageDialog(this, "Pilih item terlebih dahulu!");
            return;
        }

        int pilihan = JOptionPane.showConfirmDialog(
                this,
                "Yakin ingin menghapus item ini?",
                "Konfirmasi",
                JOptionPane.YES_NO_OPTION
        );

        if (pilihan == JOptionPane.YES_OPTION) {

            if (itemDAO.hapus(idTerpilih)) {
                JOptionPane.showMessageDialog(this, "Item berhasil dihapus!");
                resetForm();
                tampilData();
            } else {
                JOptionPane.showMessageDialog(this, "Gagal menghapus item!");
            }
        }
    }

    private void cariItem() {

        model.setRowCount(0);

        for (ItemServis item : itemDAO.cari(txtCari.getText())) {
            tambahBaris(item);
        }
    }

    private void tampilData() {

        model.setRowCount(0);

        for (ItemServis item : itemDAO.tampilSemua()) {
            tambahBaris(item);
        }
    }

    private void tambahBaris(ItemServis item) {

        model.addRow(new Object[]{
            item.getIdItem(),
            item.getNamaItem(),
            item.getJenisItem(),
            item.getHarga(),
            item.getStok(),
            item.getSatuan(),
            item.getKeterangan()
        });
    }

    private void resetForm() {

        txtNama.setText("");
        txtHarga.setText("");
        txtStok.setText("");
        txtSatuan.setText("");
        txtKeterangan.setText("");
        txtCari.setText("");

        cmbJenis.setSelectedIndex(0);

        idTerpilih = -1;
        tabel.clearSelection();
    }
}
