public abstract class Anggota {
    protected String nama;

    protected String id;

    public Anggota(String nama, String id) {
        this.nama = nama;
        this.id = id;
    }
    public String getNama() {
        return nama;
    }
    public String getId() {
        return id;
    }
    public abstract String getJenis();

    @Override
    public String toString() {
        return getJenis() + ";" + nama + ";" + id;
    }
}