import java.io.Serializable;

public abstract class Pengguna implements Serializable {

    private static final long serialVersionUID = 1L;

    protected String nama;
    protected String identitas;

    public Pengguna(String nama, String identitas) {
        this.nama = nama;
        this.identitas = identitas;
    }

    public String getNama() {
        return nama;
    }

    public String getIdentitas() {
        return identitas;
    }

    public abstract String getJenisPengguna();
}