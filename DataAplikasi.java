import java.util.ArrayList;
import java.io.*;

public class DataAplikasi {

    public static ArrayList<Barang> daftarBarang = new ArrayList<>();

    public static ArrayList<Mahasiswa> daftarMahasiswa = new ArrayList<>();

    public static ArrayList<Petugas> daftarPetugas = new ArrayList<>();

    public static ArrayList<Peminjaman> daftarPeminjaman = new ArrayList<>();

    private static final String FILE_DATA = "data-pinjamyuk.dat";

    static {
        muatData();
    }

    public static void simpanData() {

        try (ObjectOutputStream output =
                new ObjectOutputStream(
                    new FileOutputStream(FILE_DATA))) {

            output.writeObject(daftarBarang);
            output.writeObject(daftarMahasiswa);
            output.writeObject(daftarPetugas);
            output.writeObject(daftarPeminjaman);

            System.out.println("Data berhasil disimpan!");

        } catch (IOException e) {

            System.out.println("Gagal menyimpan data: " + e.getMessage());

        }
    }

    @SuppressWarnings("unchecked")
    public static void muatData() {

        File file = new File(FILE_DATA);

        if (!file.exists()) {
            System.out.println("Belum ada data tersimpan.");
            return;
        }

        try (ObjectInputStream input =
                new ObjectInputStream(
                    new FileInputStream(FILE_DATA))) {

            daftarBarang =
                (ArrayList<Barang>) input.readObject();

            daftarMahasiswa =
                (ArrayList<Mahasiswa>) input.readObject();

            daftarPetugas =
                (ArrayList<Petugas>) input.readObject();

            daftarPeminjaman =
                (ArrayList<Peminjaman>) input.readObject();

            System.out.println("Data berhasil dimuat!");

        } catch (IOException | ClassNotFoundException e) {

            System.out.println("Gagal memuat data: " + e.getMessage());

        }
    }
}