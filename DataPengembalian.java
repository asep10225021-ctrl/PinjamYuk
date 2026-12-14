import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class DataPengembalian extends JFrame {

    DefaultTableModel model;
    JTable tabel;

    public DataPengembalian() {

        setTitle("Pengembalian Barang - PinjamYuk");
        setSize(850, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        model = new DefaultTableModel(
            new String[]{"ID Pinjam", "NIM", "Mahasiswa",
                         "Barang", "Jumlah", "Status"}, 0
        );

        tabel = new JTable(model);

        JButton btnKembalikan =
            new JButton("Kembalikan Barang");

        JPanel panel = new JPanel();
        panel.add(btnKembalikan);

        add(new JScrollPane(tabel), BorderLayout.CENTER);
        add(panel, BorderLayout.SOUTH);

        btnKembalikan.addActionListener(
            e -> kembalikanBarang()
        );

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
                p.getBarang().getNama(),
                p.getJumlah(),
                p.isSudahDikembalikan()
                    ? "Dikembalikan" : "Dipinjam"
            });
        }
    }

    private void kembalikanBarang() {

        int baris = tabel.getSelectedRow();

        if (baris == -1) {

            JOptionPane.showMessageDialog(
                this, "Pilih transaksi terlebih dahulu!"
            );

            return;
        }

        Peminjaman p =
            DataAplikasi.daftarPeminjaman.get(baris);

        if (p.isSudahDikembalikan()) {

            JOptionPane.showMessageDialog(
                this, "Barang sudah dikembalikan!"
            );

            return;
        }

        int konfirmasi = JOptionPane.showConfirmDialog(
            this,
            "Konfirmasi pengembalian barang?",
            "Pengembalian",
            JOptionPane.YES_NO_OPTION
        );

        if (konfirmasi == JOptionPane.YES_OPTION) {

            Barang barang = p.getBarang();

            // Kembalikan stok barang
            barang.setStok(
                barang.getStok() + p.getJumlah()
            );

            // Ubah status peminjaman
            p.setSudahDikembalikan(true);

            // Simpan seluruh data secara otomatis
            DataAplikasi.simpanData();

            tampilkanPeminjaman();

            JOptionPane.showMessageDialog(
                this, "Barang berhasil dikembalikan!"
            );
        }
    }
}