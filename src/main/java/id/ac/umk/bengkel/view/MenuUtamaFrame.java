
package id.ac.umk.bengkel.view;

import javax.swing.*;
import java.awt.*;

public class MenuUtamaFrame extends JFrame {

    private int idPetugas;
    private String namaPetugas;

    public MenuUtamaFrame(int idPetugas, String namaPetugas) {

        this.idPetugas = idPetugas;
        this.namaPetugas = namaPetugas;

        setTitle("Menu Utama - Bengkel Servis Motor");
        setSize(800, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(240, 244, 248));

        JLabel lblJudul = new JLabel("BENGKEL SERVIS MOTOR");
        lblJudul.setFont(new Font("Arial", Font.BOLD, 26));
        lblJudul.setForeground(new Color(25, 55, 90));
        lblJudul.setBounds(150, 30, 500, 40);
        lblJudul.setHorizontalAlignment(SwingConstants.CENTER);

        JLabel lblSelamat = new JLabel(
                "Selamat datang, " + namaPetugas
        );
        lblSelamat.setFont(new Font("Arial", Font.PLAIN, 16));
        lblSelamat.setBounds(250, 85, 300, 30);
        lblSelamat.setHorizontalAlignment(SwingConstants.CENTER);

        JButton btnPelanggan = buatTombol(
                "Data Pelanggan", 150, 170
        );

        JButton btnItem = buatTombol(
                "Data Jasa & Sparepart", 420, 170
        );

        JButton btnServis = buatTombol(
                "Transaksi Servis", 150, 260
        );

        JButton btnLaporan = buatTombol(
                "Laporan", 420, 260
        );

        JButton btnLogout = buatTombol(
                "Logout", 285, 370
        );

        btnLogout.setBackground(new Color(180, 50, 50));

        // Tombol Data Pelanggan
        btnPelanggan.addActionListener(e -> {
            new PelangganFrame().setVisible(true);
        });

        // Tombol Data Jasa dan Sparepart
        btnItem.addActionListener(e -> {
            new ItemServisFrame().setVisible(true);
        });

        // Tombol Transaksi Servis
        btnServis.addActionListener(e -> {
            new TransaksiServisFrame(idPetugas).setVisible(true);
        });

        // Tombol Laporan
        btnLaporan.addActionListener(e -> {
            new LaporanFrame().setVisible(true);
        });

        // Tombol Logout
        btnLogout.addActionListener(e -> {

            int pilihan = JOptionPane.showConfirmDialog(
                    this,
                    "Apakah Anda yakin ingin logout?",
                    "Konfirmasi Logout",
                    JOptionPane.YES_NO_OPTION
            );

            if (pilihan == JOptionPane.YES_OPTION) {
                new LoginFrame().setVisible(true);
                dispose();
            }
        });

        panel.add(lblJudul);
        panel.add(lblSelamat);
        panel.add(btnPelanggan);
        panel.add(btnItem);
        panel.add(btnServis);
        panel.add(btnLaporan);
        panel.add(btnLogout);

        add(panel);
    }

    private JButton buatTombol(String teks, int x, int y) {

        JButton tombol = new JButton(teks);

        tombol.setBounds(x, y, 230, 55);
        tombol.setFont(new Font("Arial", Font.BOLD, 15));
        tombol.setBackground(new Color(25, 55, 90));
        tombol.setForeground(Color.WHITE);
        tombol.setFocusPainted(false);

        return tombol;
    }
}
