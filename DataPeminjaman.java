import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class DataPeminjaman extends JFrame {

    DefaultTableModel model;
    JTable tabel;

    public DataPeminjaman() {

        setTitle("Transaksi Peminjaman - PinjamYuk");
        setSize(850, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        model = new DefaultTableModel(
            new String[]{"ID Pinjam", "NIM", "Mahasiswa",
                         "ID Barang", "Barang", "Jumlah",
                         "Tanggal", "Status"}, 0
        );

        tabel = new JTable(model);

        JButton tambah = new JButton("Pinjam Barang");

        JPanel panelTombol = new JPanel();
        panelTombol.add(tambah);

        add(new JScrollPane(tabel), BorderLayout.CENTER);
        add(panelTombol, BorderLayout.SOUTH);

        tambah.addActionListener(e -> tambahPeminjaman());

        tampilkanPeminjaman();

        setVisible(true);
    }

    private void tampilkanPeminjaman() {

        model.setRowCount(0);

        for (Peminjaman p : DataAplikasi.daftarPeminjaman) {

            model.addRow(new Object[]{
                p.getIdPeminjaman(),
                p.getMahasiswa().getNim(),
                p.getMahasiswa().getNama(),
                p.getBarang().getIdBarang(),
                p.getBarang().getNama(),
                p.getJumlah(),
                p.getTanggalPinjam(),
                p.isSudahDikembalikan()
                    ? "Dikembalikan" : "Dipinjam"
            });
        }
    }

    // Membuat ID yang belum pernah digunakan
    private String buatIdPeminjaman() {

        int nomor = 1;
        boolean ditemukan;

        do {

            ditemukan = false;

            String id = "PMJ" + String.format("%03d", nomor);

            for (Peminjaman p : DataAplikasi.daftarPeminjaman) {

                if (p.getIdPeminjaman().equalsIgnoreCase(id)) {
                    ditemukan = true;
                    nomor++;
                    break;
                }
            }

        } while (ditemukan);

        return "PMJ" + String.format("%03d", nomor);
    }

    private void tambahPeminjaman() {

        if (DataAplikasi.daftarMahasiswa.isEmpty()
                || DataAplikasi.daftarBarang.isEmpty()) {

            JOptionPane.showMessageDialog(
                this,
                "Data mahasiswa dan barang harus tersedia!"
            );
            return;
        }

        String nim = JOptionPane.showInputDialog(
            this, "Masukkan NIM mahasiswa:"
        );

        if (nim == null || nim.trim().isEmpty()) return;

        Mahasiswa mahasiswa = null;

        for (Mahasiswa m : DataAplikasi.daftarMahasiswa) {

            if (m.getNim().equalsIgnoreCase(nim.trim())) {
                mahasiswa = m;
                break;
            }
        }

        if (mahasiswa == null) {
            JOptionPane.showMessageDialog(
                this, "Mahasiswa tidak ditemukan!"
            );
            return;
        }

        String idBarang = JOptionPane.showInputDialog(
            this, "Masukkan ID barang yang ingin dipinjam:"
        );

        if (idBarang == null || idBarang.trim().isEmpty()) return;

        Barang barang = null;

        for (Barang b : DataAplikasi.daftarBarang) {

            if (b.getIdBarang().equalsIgnoreCase(idBarang.trim())) {
                barang = b;
                break;
            }
        }

        if (barang == null) {
            JOptionPane.showMessageDialog(
                this, "Barang tidak ditemukan!"
            );
            return;
        }

        String inputJumlah = JOptionPane.showInputDialog(
            this, "Masukkan jumlah yang ingin dipinjam:"
        );

        if (inputJumlah == null) return;

        try {

            int jumlah = Integer.parseInt(inputJumlah.trim());

            if (jumlah <= 0) {
                JOptionPane.showMessageDialog(
                    this, "Jumlah harus lebih dari nol!"
                );
                return;
            }

            if (jumlah > barang.getStok()) {
                JOptionPane.showMessageDialog(
                    this, "Stok barang tidak mencukupi!"
                );
                return;
            }

            // Gunakan ID yang belum pernah digunakan
            String idPinjam = buatIdPeminjaman();

            Peminjaman p = new Peminjaman(
                idPinjam, mahasiswa, barang, jumlah
            );

            DataAplikasi.daftarPeminjaman.add(p);

            // Kurangi stok barang
            barang.setStok(barang.getStok() - jumlah);

            // Simpan seluruh data secara otomatis
            DataAplikasi.simpanData();

            tampilkanPeminjaman();

            JOptionPane.showMessageDialog(
                this,
                "Peminjaman berhasil dicatat!\nID: " + idPinjam
            );

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                this, "Jumlah harus berupa angka!"
            );
        }
    }
}