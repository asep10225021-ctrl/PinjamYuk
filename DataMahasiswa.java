import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class DataMahasiswa extends JFrame {

    DefaultTableModel model;
    JTable tabel;

    public DataMahasiswa() {

        setTitle("Data Mahasiswa - PinjamYuk");
        setSize(700, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        model = new DefaultTableModel(
            new String[]{"NIM", "Nama", "Identitas"}, 0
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

        tambah.addActionListener(e -> tambahMahasiswa());
        ubah.addActionListener(e -> ubahMahasiswa());
        hapus.addActionListener(e -> hapusMahasiswa());

        tampilkanMahasiswa();

        setVisible(true);
    }

    private void tampilkanMahasiswa() {

        model.setRowCount(0);

        for (Mahasiswa m : DataAplikasi.daftarMahasiswa) {

            model.addRow(new Object[]{
                m.getNim(),
                m.getNama(),
                m.getIdentitas()
            });
        }
    }

    private void tambahMahasiswa() {

        String nim = JOptionPane.showInputDialog(
            this, "Masukkan NIM:"
        );

        if (nim == null) return;

        nim = nim.trim();

        if (nim.isEmpty()) {
            JOptionPane.showMessageDialog(
                this, "NIM tidak boleh kosong!"
            );
            return;
        }

        for (Mahasiswa m : DataAplikasi.daftarMahasiswa) {

            if (m.getNim().equalsIgnoreCase(nim)) {
                JOptionPane.showMessageDialog(
                    this, "NIM sudah terdaftar!"
                );
                return;
            }
        }

        String nama = JOptionPane.showInputDialog(
            this, "Masukkan Nama:"
        );

        if (nama == null) return;

        nama = nama.trim();

        if (nama.isEmpty()) {
            JOptionPane.showMessageDialog(
                this, "Nama tidak boleh kosong!"
            );
            return;
        }

        String identitas = JOptionPane.showInputDialog(
            this, "Masukkan Identitas:"
        );

        if (identitas == null) return;

        identitas = identitas.trim();

        if (identitas.isEmpty()) {
            JOptionPane.showMessageDialog(
                this, "Identitas tidak boleh kosong!"
            );
            return;
        }

        Mahasiswa m = new Mahasiswa(
            nama, identitas, nim
        );

        DataAplikasi.daftarMahasiswa.add(m);

        DataAplikasi.simpanData();

        tampilkanMahasiswa();

        JOptionPane.showMessageDialog(
            this, "Mahasiswa berhasil ditambahkan!"
        );
    }

    private void ubahMahasiswa() {

        int baris = tabel.getSelectedRow();

        if (baris == -1) {
            JOptionPane.showMessageDialog(
                this, "Pilih mahasiswa terlebih dahulu!"
            );
            return;
        }

        baris = tabel.convertRowIndexToModel(baris);

        Mahasiswa m = DataAplikasi.daftarMahasiswa.get(baris);

        String nama = JOptionPane.showInputDialog(
            this, "Nama baru:", m.getNama()
        );

        if (nama == null) return;

        nama = nama.trim();

        if (nama.isEmpty()) {
            JOptionPane.showMessageDialog(
                this, "Nama tidak boleh kosong!"
            );
            return;
        }

        String identitas = JOptionPane.showInputDialog(
            this, "Identitas baru:", m.getIdentitas()
        );

        if (identitas == null) return;

        identitas = identitas.trim();

        if (identitas.isEmpty()) {
            JOptionPane.showMessageDialog(
                this, "Identitas tidak boleh kosong!"
            );
            return;
        }

        // Perbarui objek mahasiswa yang sama
        m.setNama(nama);
        m.setIdentitas(identitas);

        DataAplikasi.simpanData();

        tampilkanMahasiswa();

        JOptionPane.showMessageDialog(
            this, "Data mahasiswa berhasil diubah!"
        );
    }

    private void hapusMahasiswa() {

        int baris = tabel.getSelectedRow();

        if (baris == -1) {
            JOptionPane.showMessageDialog(
                this, "Pilih mahasiswa terlebih dahulu!"
            );
            return;
        }

        baris = tabel.convertRowIndexToModel(baris);

        Mahasiswa m = DataAplikasi.daftarMahasiswa.get(baris);

        // Periksa riwayat peminjaman
        for (Peminjaman p : DataAplikasi.daftarPeminjaman) {

            if (p.getMahasiswa().getNim()
                    .equalsIgnoreCase(m.getNim())) {

                JOptionPane.showMessageDialog(
                    this,
                    "Mahasiswa tidak dapat dihapus karena " +
                    "sudah memiliki riwayat peminjaman!"
                );

                return;
            }
        }

        int konfirmasi = JOptionPane.showConfirmDialog(
            this,
            "Yakin ingin menghapus mahasiswa ini?",
            "Konfirmasi",
            JOptionPane.YES_NO_OPTION
        );

        if (konfirmasi == JOptionPane.YES_OPTION) {

            DataAplikasi.daftarMahasiswa.remove(baris);

            DataAplikasi.simpanData();

            tampilkanMahasiswa();

            JOptionPane.showMessageDialog(
                this, "Mahasiswa berhasil dihapus!"
            );
        }
    }
}