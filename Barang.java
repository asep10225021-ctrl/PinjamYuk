import java.io.Serializable;

public class Barang implements Serializable {

    private static final long serialVersionUID = 1L;

    private String idBarang;
    private String nama;
    private int stok;

    public Barang(String idBarang, String nama, int stok) {
        this.idBarang = idBarang;
        this.nama = nama;
        this.stok = stok;
    }

    public String getIdBarang() {
        return idBarang;
    }

    public String getNama() {
        return nama;
    }

    public int getStok() {
        return stok;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public void setStok(int stok) {
        if (stok >= 0) {
            this.stok = stok;
        }
    }
}