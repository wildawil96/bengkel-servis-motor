package id.ac.umk.bengkel.view;

import id.ac.umk.bengkel.service.LoginService;

import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {

    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JButton btnLogin;

    private final LoginService loginService;

    public LoginFrame() {

        loginService = new LoginService();

        setTitle("Login - Bengkel Servis Motor");
        setSize(450, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(240, 244, 248));

        JLabel lblJudul = new JLabel("BENGKEL SERVIS MOTOR");
        lblJudul.setFont(new Font("Arial", Font.BOLD, 22));
        lblJudul.setForeground(new Color(25, 55, 90));
        lblJudul.setBounds(65, 30, 330, 35);
        lblJudul.setHorizontalAlignment(SwingConstants.CENTER);

        JLabel lblSubjudul = new JLabel("Silakan Login untuk Melanjutkan");
        lblSubjudul.setFont(new Font("Arial", Font.PLAIN, 13));
        lblSubjudul.setBounds(80, 70, 290, 25);
        lblSubjudul.setHorizontalAlignment(SwingConstants.CENTER);

        JLabel lblUsername = new JLabel("Username");
        lblUsername.setBounds(65, 120, 120, 25);

        txtUsername = new JTextField();
        txtUsername.setBounds(65, 145, 320, 35);

        JLabel lblPassword = new JLabel("Password");
        lblPassword.setBounds(65, 190, 120, 25);

        txtPassword = new JPasswordField();
        txtPassword.setBounds(65, 215, 320, 35);

        btnLogin = new JButton("LOGIN");
        btnLogin.setBounds(65, 265, 320, 35);
        btnLogin.setBackground(new Color(25, 55, 90));
        btnLogin.setForeground(Color.WHITE);
        btnLogin.setFont(new Font("Arial", Font.BOLD, 14));
        btnLogin.setFocusPainted(false);

        btnLogin.addActionListener(e -> prosesLogin());

        panel.add(lblJudul);
        panel.add(lblSubjudul);
        panel.add(lblUsername);
        panel.add(txtUsername);
        panel.add(lblPassword);
        panel.add(txtPassword);
        panel.add(btnLogin);

        add(panel);
    }

    private void prosesLogin() {

        String username = txtUsername.getText().trim();
        String password = new String(txtPassword.getPassword());

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Username dan password harus diisi!",
                    "Peringatan",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        if (loginService.login(username, password)) {

            String nama = loginService.getNamaPetugas(username);

            JOptionPane.showMessageDialog(
                    this,
                    "Selamat datang, " + nama + "!"
            );

            new MenuUtamaFrame(
                    loginService.getIdPetugas(username),
                    nama
            ).setVisible(true);

            dispose();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Username atau password salah!",
                    "Login Gagal",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}
