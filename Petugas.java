public class Petugas extends Pengguna {

    private String username;

    public Petugas(String nama, String identitas, String username) {
        super(nama, identitas);
        this.username = username;
    }

    public String getUsername() {
        return username;
    }

    @Override
    public String getJenisPengguna() {
        return "Petugas";
    }
}