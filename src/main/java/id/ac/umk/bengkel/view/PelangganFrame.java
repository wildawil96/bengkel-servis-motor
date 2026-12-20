
package id.ac.umk.bengkel.view;

import id.ac.umk.bengkel.dao.PelangganDAO;
import id.ac.umk.bengkel.model.Pelanggan;
import id.ac.umk.bengkel.model.Reguler;
import id.ac.umk.bengkel.model.Member;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class PelangganFrame extends JFrame {

    private JTextField txtNama;
    private JTextField txtNoHp;
    private JTextField txtAlamat;
    private JTextField txtCari;

    private JComboBox<String> cmbJenis;

    private JTable tabel;
    private DefaultTableModel model;

    private PelangganDAO pelangganDAO;
    private int idTerpilih = -1;

    public PelangganFrame() {

        pelangganDAO = new PelangganDAO();

        setTitle("Data Pelanggan");
        setSize(850, 600);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(null);
        panel.setBackground(new Color(240, 244, 248));

        JLabel judul = new JLabel("DATA PELANGGAN");
        judul.setFont(new Font("Arial", Font.BOLD, 23));
        judul.setBounds(300, 15, 300, 35);

        JLabel lblNama = new JLabel("Nama Pelanggan");
        lblNama.setBounds(30, 75, 130, 25);

        txtNama = new JTextField();
        txtNama.setBounds(160, 75, 230, 30);

        JLabel lblNoHp = new JLabel("No. HP");
        lblNoHp.setBounds(30, 115, 130, 25);

        txtNoHp = new JTextField();
        txtNoHp.setBounds(160, 115, 230, 30);

        JLabel lblAlamat = new JLabel("Alamat");
        lblAlamat.setBounds(30, 155, 130, 25);

        txtAlamat = new JTextField();
        txtAlamat.setBounds(160, 155, 230, 30);

        JLabel lblJenis = new JLabel("Jenis Pelanggan");
        lblJenis.setBounds(30, 195, 130, 25);

        cmbJenis = new JComboBox<>(
                new String[]{"REGULER", "MEMBER"}
        );
        cmbJenis.setBounds(160, 195, 230, 30);

        JButton btnTambah = new JButton("Tambah");
        btnTambah.setBounds(30, 245, 100, 35);

        JButton btnUbah = new JButton("Ubah");
        btnUbah.setBounds(140, 245, 100, 35);

        JButton btnHapus = new JButton("Hapus");
        btnHapus.setBounds(250, 245, 100, 35);

        JButton btnReset = new JButton("Reset");
        btnReset.setBounds(360, 245, 100, 35);

        txtCari = new JTextField();
        txtCari.setBounds(500, 245, 190, 35);

        JButton btnCari = new JButton("Cari");
        btnCari.setBounds(700, 245, 100, 35);

        model = new DefaultTableModel(
                new String[]{
                    "ID", "Nama", "No. HP",
                    "Alamat", "Jenis"
                }, 0
        );

        tabel = new JTable(model);

        JScrollPane scroll = new JScrollPane(tabel);
        scroll.setBounds(30, 300, 770, 220);

        tabel.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()
                    && tabel.getSelectedRow() != -1) {

                int baris = tabel.getSelectedRow();

                idTerpilih = Integer.parseInt(
                        model.getValueAt(baris, 0).toString()
                );

                txtNama.setText(
                        model.getValueAt(baris, 1).toString()
                );

                txtNoHp.setText(
                        model.getValueAt(baris, 2).toString()
                );

                txtAlamat.setText(
                        model.getValueAt(baris, 3).toString()
                );

                cmbJenis.setSelectedItem(
                        model.getValueAt(baris, 4).toString()
                );
            }
        });

        btnTambah.addActionListener(e -> tambahPelanggan());
        btnUbah.addActionListener(e -> ubahPelanggan());
        btnHapus.addActionListener(e -> hapusPelanggan());
        btnReset.addActionListener(e -> resetForm());
        btnCari.addActionListener(e -> cariPelanggan());

        panel.add(judul);
        panel.add(lblNama);
        panel.add(txtNama);
        panel.add(lblNoHp);
        panel.add(txtNoHp);
        panel.add(lblAlamat);
        panel.add(txtAlamat);
        panel.add(lblJenis);
        panel.add(cmbJenis);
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

    private Pelanggan buatObjekPelanggan(int id) {

        String nama = txtNama.getText().trim();
        String noHp = txtNoHp.getText().trim();
        String alamat = txtAlamat.getText().trim();

        if ("MEMBER".equals(cmbJenis.getSelectedItem())) {
            return new Member(id, nama, noHp, alamat);
        }

        return new Reguler(id, nama, noHp, alamat);
    }

    private boolean validasi() {

        if (txtNama.getText().trim().isEmpty()
                || txtNoHp.getText().trim().isEmpty()
                || txtAlamat.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Semua kolom harus diisi!"
            );

            return false;
        }

        return true;
    }

    private void tambahPelanggan() {

        if (!validasi()) return;

        if (pelangganDAO.tambah(buatObjekPelanggan(0))) {
            JOptionPane.showMessageDialog(this, "Pelanggan berhasil ditambahkan!");
            resetForm();
            tampilData();
        } else {
            JOptionPane.showMessageDialog(this, "Gagal menambahkan pelanggan!");
        }
    }

    private void ubahPelanggan() {

        if (idTerpilih == -1) {
            JOptionPane.showMessageDialog(this, "Pilih data terlebih dahulu!");
            return;
        }

        if (!validasi()) return;

        if (pelangganDAO.ubah(buatObjekPelanggan(idTerpilih))) {
            JOptionPane.showMessageDialog(this, "Data berhasil diubah!");
            resetForm();
            tampilData();
        } else {
            JOptionPane.showMessageDialog(this, "Gagal mengubah data!");
        }
    }

    private void hapusPelanggan() {

        if (idTerpilih == -1) {
            JOptionPane.showMessageDialog(this, "Pilih data terlebih dahulu!");
            return;
        }

        int pilihan = JOptionPane.showConfirmDialog(
                this,
                "Yakin ingin menghapus pelanggan ini?",
                "Konfirmasi",
                JOptionPane.YES_NO_OPTION
        );

        if (pilihan == JOptionPane.YES_OPTION) {
            if (pelangganDAO.hapus(idTerpilih)) {
                JOptionPane.showMessageDialog(this, "Data berhasil dihapus!");
                resetForm();
                tampilData();
            } else {
                JOptionPane.showMessageDialog(this, "Gagal menghapus data!");
            }
        }
    }

    private void cariPelanggan() {

        model.setRowCount(0);

        for (Pelanggan p : pelangganDAO.cari(txtCari.getText())) {
            model.addRow(new Object[]{
                p.getIdPelanggan(),
                p.getNamaPelanggan(),
                p.getNoHp(),
                p.getAlamat(),
                p.getJenisPelanggan()
            });
        }
    }

    private void tampilData() {

        model.setRowCount(0);

        for (Pelanggan p : pelangganDAO.tampilSemua()) {
            model.addRow(new Object[]{
                p.getIdPelanggan(),
                p.getNamaPelanggan(),
                p.getNoHp(),
                p.getAlamat(),
                p.getJenisPelanggan()
            });
        }
    }

    private void resetForm() {

        txtNama.setText("");
        txtNoHp.setText("");
        txtAlamat.setText("");
        txtCari.setText("");

        cmbJenis.setSelectedIndex(0);

        idTerpilih = -1;
        tabel.clearSelection();
    }
}
