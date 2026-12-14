import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class RiwayatTransaksi extends JFrame {

    DefaultTableModel model;
    JTable tabel;

    public RiwayatTransaksi() {

        setTitle("Riwayat Transaksi - PinjamYuk");
        setSize(900, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        model = new DefaultTableModel(
            new String[]{
                "ID Pinjam", "NIM", "Mahasiswa",
                "Barang", "Jumlah", "Tanggal", "Status"
            }, 0
        );

        tabel = new JTable(model);

        add(new JScrollPane(tabel), BorderLayout.CENTER);

        tampilkanRiwayat();

        setVisible(true);
    }

    private void tampilkanRiwayat() {

        model.setRowCount(0);

        for (Peminjaman p : DataAplikasi.daftarPeminjaman) {

            model.addRow(new Object[]{
                p.getIdPeminjaman(),
                p.getMahasiswa().getNim(),
                p.getMahasiswa().getNama(),
                p.getBarang().getNama(),
                p.getJumlah(),
                p.getTanggalPinjam(),
                p.isSudahDikembalikan()
                    ? "Dikembalikan" : "Dipinjam"
            });
        }
    }
}