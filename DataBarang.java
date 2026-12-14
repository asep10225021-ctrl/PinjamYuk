import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class DataBarang extends JFrame {

    DefaultTableModel model;
    JTable tabel;

    public DataBarang() {

        setTitle("Data Barang - PinjamYuk");
        setSize(700, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        model = new DefaultTableModel(
            new String[]{"ID Barang", "Nama Barang", "Stok"}, 0
        );

        tabel = new JTable(model);

        JButton tambah = new JButton("Tambah");
        JButton ubah = new JButton("Ubah");
        JButton hapus = new JButton("Hapus");

        JPanel panelTombol = new JPanel();

        panelTombol.add(tambah);
        panelTombol.add(ubah);
        panelTombol.add(hapus);

        add(new JScrollPane(tabel), BorderLayout.CENTER);
        add(panelTombol, BorderLayout.SOUTH);

        tambah.addActionListener(e -> tambahBarang());
        ubah.addActionListener(e -> ubahBarang());
        hapus.addActionListener(e -> hapusBarang());

        tampilkanBarang();

        setVisible(true);
    }

    private void tampilkanBarang() {

        model.setRowCount(0);

        for (Barang barang : DataAplikasi.daftarBarang) {

            model.addRow(new Object[]{
                barang.getIdBarang(),
                barang.getNama(),
                barang.getStok()
            });
        }
    }

    private void tambahBarang() {

        String id = JOptionPane.showInputDialog(
            this, "Masukkan ID Barang:"
        );

        if (id == null) return;

        id = id.trim();

        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(
                this, "ID barang tidak boleh kosong!"
            );
            return;
        }

        for (Barang barang : DataAplikasi.daftarBarang) {

            if (barang.getIdBarang().equalsIgnoreCase(id)) {
                JOptionPane.showMessageDialog(
                    this, "ID barang sudah digunakan!"
                );
                return;
            }
        }

        String nama = JOptionPane.showInputDialog(
            this, "Masukkan Nama Barang:"
        );

        if (nama == null) return;

        nama = nama.trim();

        if (nama.isEmpty()) {
            JOptionPane.showMessageDialog(
                this, "Nama barang tidak boleh kosong!"
            );
            return;
        }

        String inputStok = JOptionPane.showInputDialog(
            this, "Masukkan Stok:"
        );

        if (inputStok == null) return;

        try {

            int stok = Integer.parseInt(inputStok.trim());

            if (stok < 0) {
                JOptionPane.showMessageDialog(
                    this, "Stok tidak boleh negatif!"
                );
                return;
            }

            Barang barang = new Barang(id, nama, stok);

            DataAplikasi.daftarBarang.add(barang);

            DataAplikasi.simpanData();

            tampilkanBarang();

            JOptionPane.showMessageDialog(
                this, "Barang berhasil ditambahkan!"
            );

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                this, "Stok harus berupa bilangan bulat!"
            );
        }
    }

    private void ubahBarang() {

        int baris = tabel.getSelectedRow();

        if (baris == -1) {
            JOptionPane.showMessageDialog(
                this, "Pilih barang terlebih dahulu!"
            );
            return;
        }

        baris = tabel.convertRowIndexToModel(baris);

        Barang barang = DataAplikasi.daftarBarang.get(baris);

        String nama = JOptionPane.showInputDialog(
            this, "Nama baru:", barang.getNama()
        );

        if (nama == null) return;

        nama = nama.trim();

        if (nama.isEmpty()) {
            JOptionPane.showMessageDialog(
                this, "Nama barang tidak boleh kosong!"
            );
            return;
        }

        String inputStok = JOptionPane.showInputDialog(
            this, "Stok baru:", barang.getStok()
        );

        if (inputStok == null) return;

        try {

            int stok = Integer.parseInt(inputStok.trim());

            if (stok < 0) {
                JOptionPane.showMessageDialog(
                    this, "Stok tidak boleh negatif!"
                );
                return;
            }

            barang.setNama(nama);
            barang.setStok(stok);

            DataAplikasi.simpanData();

            tampilkanBarang();

            JOptionPane.showMessageDialog(
                this, "Barang berhasil diubah!"
            );

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                this, "Stok harus berupa bilangan bulat!"
            );
        }
    }

    private void hapusBarang() {

        int baris = tabel.getSelectedRow();

        if (baris == -1) {
            JOptionPane.showMessageDialog(
                this, "Pilih barang terlebih dahulu!"
            );
            return;
        }

        baris = tabel.convertRowIndexToModel(baris);

        Barang barang = DataAplikasi.daftarBarang.get(baris);

        for (Peminjaman p : DataAplikasi.daftarPeminjaman) {

            if (p.getBarang().getIdBarang()
                    .equalsIgnoreCase(barang.getIdBarang())) {

                JOptionPane.showMessageDialog(
                    this,
                    "Barang tidak dapat dihapus karena sudah tercatat " +
                    "dalam riwayat peminjaman!"
                );
                return;
            }
        }

        int konfirmasi = JOptionPane.showConfirmDialog(
            this,
            "Yakin ingin menghapus barang ini?",
            "Konfirmasi",
            JOptionPane.YES_NO_OPTION
        );

        if (konfirmasi == JOptionPane.YES_OPTION) {

            DataAplikasi.daftarBarang.remove(baris);

            DataAplikasi.simpanData();

            tampilkanBarang();

            JOptionPane.showMessageDialog(
                this, "Barang berhasil dihapus!"
            );
        }
    }
}