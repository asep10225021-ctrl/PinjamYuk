import java.io.Serializable;
import java.time.LocalDate;

public class Peminjaman implements Serializable {

    private static final long serialVersionUID = 1L;

    private String idPeminjaman;
    private Mahasiswa mahasiswa;
    private Barang barang;
    private int jumlah;
    private LocalDate tanggalPinjam;
    private boolean sudahDikembalikan;

    public Peminjaman(String idPeminjaman, Mahasiswa mahasiswa,
                      Barang barang, int jumlah) {

        this.idPeminjaman = idPeminjaman;
        this.mahasiswa = mahasiswa;
        this.barang = barang;
        this.jumlah = jumlah;
        this.tanggalPinjam = LocalDate.now();
        this.sudahDikembalikan = false;
    }

    public String getIdPeminjaman() {
        return idPeminjaman;
    }

    public Mahasiswa getMahasiswa() {
        return mahasiswa;
    }

    public Barang getBarang() {
        return barang;
    }

    public int getJumlah() {
        return jumlah;
    }

    public LocalDate getTanggalPinjam() {
        return tanggalPinjam;
    }

    public boolean isSudahDikembalikan() {
        return sudahDikembalikan;
    }

    public void setSudahDikembalikan(boolean status) {
        this.sudahDikembalikan = status;
    }
}