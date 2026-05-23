package model;

public class Pelanggan {

    private static int idCounter = 1;

    private int id;
    private String nama;
    private String nomorMeja;
    private Pesanan pesananAktif;

    public Pelanggan(String nama, String nomorMeja) {
        this.id = idCounter++;
        this.nama = nama;
        this.nomorMeja = nomorMeja;
        this.pesananAktif = new Pesanan(nama, nomorMeja);
    }

    public int getId() { return id; }
    public String getNama() { return nama; }
    public String getNomorMeja() { return nomorMeja; }
    public Pesanan getPesananAktif() { return pesananAktif; }

    public void setId(int id) { this.id = id; }
    public void setNama(String nama) { this.nama = nama; }
    public void setNomorMeja(String nomorMeja) { this.nomorMeja = nomorMeja; }
    public void setPesananAktif(Pesanan pesananAktif) { this.pesananAktif = pesananAktif; }

    @Override
    public String toString() {
        return String.format("Pelanggan: %s | Meja: %s", nama, nomorMeja);
    }
}