import javax.swing.*;
import java.awt.*;

public class Login extends JFrame {

    private final Color NAVY = new Color(20, 38, 70);
    private final Color BLUE = new Color(39, 110, 190);
    private final Color BACKGROUND = new Color(242, 246, 252);
    private final Color WHITE = Color.WHITE;

    public Login() {

        setTitle("Login Petugas - PinjamYuk");
        setSize(500, 450);
        setMinimumSize(new Dimension(450, 400));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // HEADER
        JPanel header = new JPanel(new GridLayout(2, 1));
        header.setBackground(NAVY);
        header.setBorder(
            BorderFactory.createEmptyBorder(25, 20, 25, 20)
        );

        JLabel judul = new JLabel(
            "PINJAMYUK",
            SwingConstants.CENTER
        );

        judul.setFont(new Font("Arial", Font.BOLD, 32));
        judul.setForeground(WHITE);

        JLabel deskripsi = new JLabel(
            "Sistem Informasi Peminjaman Barang Kampus",
            SwingConstants.CENTER
        );

        deskripsi.setFont(new Font("Arial", Font.PLAIN, 13));
        deskripsi.setForeground(new Color(210, 220, 240));

        header.add(judul);
        header.add(deskripsi);

        // PANEL UTAMA
        JPanel utama = new JPanel(new BorderLayout(0, 20));
        utama.setBackground(BACKGROUND);
        utama.setBorder(
            BorderFactory.createEmptyBorder(30, 45, 30, 45)
        );

        JLabel subjudul = new JLabel(
            "LOGIN PETUGAS",
            SwingConstants.CENTER
        );

        subjudul.setFont(new Font("Arial", Font.BOLD, 22));
        subjudul.setForeground(NAVY);

        JLabel petunjuk = new JLabel(
            "Silakan masuk untuk mengakses aplikasi",
            SwingConstants.CENTER
        );

        petunjuk.setFont(new Font("Arial", Font.PLAIN, 12));
        petunjuk.setForeground(Color.GRAY);

        JPanel judulForm = new JPanel(new GridLayout(2, 1, 0, 5));
        judulForm.setOpaque(false);
        judulForm.add(subjudul);
        judulForm.add(petunjuk);

        // INPUT USERNAME DAN PASSWORD
        JTextField username = new JTextField();
        JPasswordField password = new JPasswordField();

        username.setFont(new Font("Arial", Font.PLAIN, 15));
        password.setFont(new Font("Arial", Font.PLAIN, 15));

        username.setPreferredSize(new Dimension(250, 38));
        password.setPreferredSize(new Dimension(250, 38));

        JPanel form = new JPanel(new GridLayout(4, 1, 0, 8));
        form.setOpaque(false);

        JLabel labelUsername = new JLabel("Username");
        labelUsername.setFont(new Font("Arial", Font.BOLD, 13));

        JLabel labelPassword = new JLabel("Password");
        labelPassword.setFont(new Font("Arial", Font.BOLD, 13));

        form.add(labelUsername);
        form.add(username);
        form.add(labelPassword);
        form.add(password);

        // TOMBOL LOGIN
        JButton btnLogin = new JButton("MASUK");

        btnLogin.setFont(new Font("Arial", Font.BOLD, 15));
        btnLogin.setForeground(WHITE);
        btnLogin.setBackground(BLUE);
        btnLogin.setFocusPainted(false);
        btnLogin.setBorder(
            BorderFactory.createEmptyBorder(12, 20, 12, 20)
        );

        btnLogin.setCursor(
            new Cursor(Cursor.HAND_CURSOR)
        );

        JPanel panelTombol = new JPanel(new BorderLayout());
        panelTombol.setOpaque(false);
        panelTombol.add(btnLogin, BorderLayout.CENTER);

        JPanel isiForm = new JPanel(new BorderLayout(0, 20));
        isiForm.setOpaque(false);
        isiForm.add(judulForm, BorderLayout.NORTH);
        isiForm.add(form, BorderLayout.CENTER);
        isiForm.add(panelTombol, BorderLayout.SOUTH);

        utama.add(isiForm, BorderLayout.CENTER);

        // FOOTER
        JLabel footer = new JLabel(
            "PINJAMYUK | Aplikasi Peminjaman Barang Kampus",
            SwingConstants.CENTER
        );

        footer.setFont(new Font("Arial", Font.PLAIN, 11));
        footer.setForeground(Color.GRAY);
        footer.setBorder(
            BorderFactory.createEmptyBorder(12, 10, 12, 10)
        );
        footer.setOpaque(true);
        footer.setBackground(WHITE);

        // PROSES LOGIN
        btnLogin.addActionListener(e -> {

            String user = username.getText().trim();
            String pass = new String(password.getPassword());

            if (user.equals("asep") && pass.equals("asep123")) {

                JOptionPane.showMessageDialog(
                    this,
                    "Login berhasil! Selamat datang."
                );

                new Dashboard();
                dispose();

            } else {

                JOptionPane.showMessageDialog(
                    this,
                    "Username atau password salah!",
                    "Login Gagal",
                    JOptionPane.ERROR_MESSAGE
                );

                password.setText("");
                password.requestFocus();
            }
        });

        // ENTER UNTUK LOGIN
        getRootPane().setDefaultButton(btnLogin);

        // MENAMPILKAN KOMPONEN
        add(header, BorderLayout.NORTH);
        add(utama, BorderLayout.CENTER);
        add(footer, BorderLayout.SOUTH);

        setVisible(true);
    }
}