public class Mahasiswa extends Pengguna {

    private String nim;

    public Mahasiswa(String nama, String identitas, String nim) {
        super(nama, identitas);
        this.nim = nim;
    }

    public String getNim() {
        return nim;
    }

    public void setNama(String nama) {
        if (nama != null && !nama.trim().isEmpty()) {
            this.nama = nama.trim();
        }
    }

    public void setIdentitas(String identitas) {
        if (identitas != null && !identitas.trim().isEmpty()) {
            this.identitas = identitas.trim();
        }
    }

    @Override
    public String getJenisPengguna() {
        return "Mahasiswa";
    }
}