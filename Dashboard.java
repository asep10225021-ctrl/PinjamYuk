import javax.swing.*;
import java.awt.*;

public class Dashboard extends JFrame {

    private final Color NAVY = new Color(20, 38, 70);
    private final Color BLUE = new Color(39, 110, 190);
    private final Color BACKGROUND = new Color(242, 246, 252);
    private final Color WHITE = Color.WHITE;

    public Dashboard() {

        setTitle("PinjamYuk - Dashboard");
        setSize(1000, 650);
        setMinimumSize(new Dimension(850, 550));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // HEADER
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(NAVY);
        header.setBorder(
            BorderFactory.createEmptyBorder(25, 35, 25, 35)
        );

        JPanel identitas = new JPanel(new GridLayout(2, 1));
        identitas.setOpaque(false);

        JLabel judul = new JLabel("PINJAMYUK");
        judul.setFont(new Font("Arial", Font.BOLD, 32));
        judul.setForeground(WHITE);

        JLabel deskripsi = new JLabel(
            "Sistem Informasi Peminjaman Barang Kampus"
        );
        deskripsi.setFont(new Font("Arial", Font.PLAIN, 14));
        deskripsi.setForeground(new Color(210, 220, 240));

        identitas.add(judul);
        identitas.add(deskripsi);

        JLabel status = new JLabel("SISTEM AKTIF");
        status.setFont(new Font("Arial", Font.BOLD, 12));
        status.setForeground(new Color(120, 230, 170));

        header.add(identitas, BorderLayout.WEST);
        header.add(status, BorderLayout.EAST);

        // PANEL UTAMA
        JPanel utama = new JPanel(new BorderLayout(0, 20));
        utama.setBackground(BACKGROUND);
        utama.setBorder(
            BorderFactory.createEmptyBorder(25, 35, 25, 35)
        );

        JLabel subjudul = new JLabel("Dashboard Utama");
        subjudul.setFont(new Font("Arial", Font.BOLD, 23));
        subjudul.setForeground(NAVY);

        JLabel petunjuk = new JLabel(
            "Pilih menu untuk mengelola sistem peminjaman barang."
        );
        petunjuk.setFont(new Font("Arial", Font.PLAIN, 13));
        petunjuk.setForeground(Color.GRAY);

        JPanel informasi = new JPanel(new GridLayout(2, 1, 0, 5));
        informasi.setOpaque(false);
        informasi.add(subjudul);
        informasi.add(petunjuk);

        // KARTU MENU
        JPanel menu = new JPanel(new GridLayout(2, 3, 18, 18));
        menu.setOpaque(false);

        RoundedMenuButton btnBarang = new RoundedMenuButton(
            "01", "DATA BARANG", "Kelola inventaris", BLUE
        );

        RoundedMenuButton btnMahasiswa = new RoundedMenuButton(
            "02", "DATA MAHASISWA", "Kelola data mahasiswa", NAVY
        );

        RoundedMenuButton btnPeminjaman = new RoundedMenuButton(
            "03", "PEMINJAMAN", "Catat peminjaman barang",
            new Color(35, 130, 150)
        );

        RoundedMenuButton btnPengembalian = new RoundedMenuButton(
            "04", "PENGEMBALIAN", "Proses pengembalian barang",
            new Color(75, 105, 175)
        );

        RoundedMenuButton btnRiwayat = new RoundedMenuButton(
            "05", "RIWAYAT TRANSAKSI", "Lihat transaksi",
            new Color(75, 85, 115)
        );

        btnBarang.addActionListener(e -> new DataBarang());
        btnMahasiswa.addActionListener(e -> new DataMahasiswa());
        btnPeminjaman.addActionListener(e -> new DataPeminjaman());
        btnPengembalian.addActionListener(e -> new DataPengembalian());
        btnRiwayat.addActionListener(e -> new RiwayatTransaksi());

        menu.add(btnBarang);
        menu.add(btnMahasiswa);
        menu.add(btnPeminjaman);
        menu.add(btnPengembalian);
        menu.add(btnRiwayat);

        // KARTU INFORMASI
        JPanel kartuInfo = new JPanel(new GridBagLayout());
        kartuInfo.setBackground(WHITE);
        kartuInfo.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                    new Color(220, 228, 240)
                ),
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
            )
        );

        JLabel infoText = new JLabel(
            "<html><center>" +
            "<font color='#142646' size='5'><b>PINJAMYUK</b></font>" +
            "<br><br>" +
            "<font color='#667085' size='3'>" +
            "Kelola peminjaman barang kampus<br>" +
            "dengan mudah dan terorganisasi." +
            "</font></center></html>"
        );

        kartuInfo.add(infoText);
        menu.add(kartuInfo);

        JPanel konten = new JPanel(new BorderLayout(0, 22));
        konten.setOpaque(false);
        konten.add(informasi, BorderLayout.NORTH);
        konten.add(menu, BorderLayout.CENTER);

        utama.add(konten, BorderLayout.CENTER);

        // FOOTER
        JLabel footer = new JLabel(
            "PINJAMYUK  |  Sistem Peminjaman Barang Kampus",
            SwingConstants.CENTER
        );

        footer.setFont(new Font("Arial", Font.PLAIN, 12));
        footer.setForeground(Color.GRAY);
        footer.setBorder(
            BorderFactory.createEmptyBorder(12, 10, 12, 10)
        );
        footer.setBackground(WHITE);
        footer.setOpaque(true);

        add(header, BorderLayout.NORTH);
        add(utama, BorderLayout.CENTER);
        add(footer, BorderLayout.SOUTH);

        setVisible(true);
    }

    // KOMPONEN TOMBOL KARTU
    private class RoundedMenuButton extends JButton {

        private Color warna;
        private Color warnaHover;

        public RoundedMenuButton(
            String nomor,
            String nama,
            String keterangan,
            Color warna
        ) {

            this.warna = warna;
            this.warnaHover = warna.brighter();

            setText(
                "<html><center>" +
                "<font size='5' color='white'><b>" +
                nomor +
                "</b></font><br><br>" +
                "<font size='4' color='white'><b>" +
                nama +
                "</b></font><br><br>" +
                "<font size='3' color='white'>" +
                keterangan +
                "</font></center></html>"
            );

            setFont(new Font("Arial", Font.PLAIN, 14));
            setForeground(Color.WHITE);
            setFocusPainted(false);
            setBorderPainted(false);
            setContentAreaFilled(false);
            setOpaque(false);
            setCursor(new Cursor(Cursor.HAND_CURSOR));

            addMouseListener(new java.awt.event.MouseAdapter() {

                @Override
                public void mouseEntered(
                    java.awt.event.MouseEvent e
                ) {
                    repaint();
                }

                @Override
                public void mouseExited(
                    java.awt.event.MouseEvent e
                ) {
                    repaint();
                }
            });
        }

        @Override
        protected void paintComponent(Graphics g) {

            Graphics2D g2 = (Graphics2D) g.create();

            g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
            );

            Color warnaTampil = getModel().isRollover()
                ? warnaHover : warna;

            g2.setColor(warnaTampil);

            g2.fillRoundRect(
                0, 0, getWidth(), getHeight(), 25, 25
            );

            g2.dispose();

            super.paintComponent(g);
        }
    }
}