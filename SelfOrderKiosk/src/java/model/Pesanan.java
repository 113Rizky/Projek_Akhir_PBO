package model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class Pesanan {

    private static int nomorCounter = 1;
    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

    private int nomorPesanan;
    private String namaPelanggan;
    private String nomorMeja;
    private List<OrderItem> items;
    private StatusPesanan status;
    private LocalDateTime waktuPesan;
    private LocalDateTime waktuUpdate;
    private String catatanKhusus;

    public Pesanan(String namaPelanggan, String nomorMeja) {
        this.nomorPesanan = nomorCounter++;
        this.namaPelanggan = namaPelanggan;
        this.nomorMeja = nomorMeja;
        this.items = new ArrayList<>();
        this.status = StatusPesanan.MENUNGGU;
        this.waktuPesan = LocalDateTime.now();
        this.waktuUpdate = LocalDateTime.now();
        this.catatanKhusus = "";
    }

    public int getNomorPesanan() { return nomorPesanan; }
    public String getNamaPelanggan() { return namaPelanggan; }
    public String getNomorMeja() { return nomorMeja; }
    public List<OrderItem> getItems() { return items; }
    public StatusPesanan getStatus() { return status; }
    public LocalDateTime getWaktuPesan() { return waktuPesan; }
    public LocalDateTime getWaktuUpdate() { return waktuUpdate; }
    public String getCatatanKhusus() { return catatanKhusus; }

    public void setNomorPesanan(int nomorPesanan) { this.nomorPesanan = nomorPesanan; }
    public void setNamaPelanggan(String namaPelanggan) { this.namaPelanggan = namaPelanggan; }
    public void setNomorMeja(String nomorMeja) { this.nomorMeja = nomorMeja; }
    public void setItems(List<OrderItem> items) { this.items = items; }
    public void setStatus(StatusPesanan status) { this.status = status; }
    public void setWaktuPesan(LocalDateTime waktuPesan) { this.waktuPesan = waktuPesan; }
    public void setWaktuUpdate(LocalDateTime waktuUpdate) { this.waktuUpdate = waktuUpdate; }
    public void setCatatanKhusus(String catatanKhusus) { this.catatanKhusus = catatanKhusus; }

    public String getWaktuPesanFormatted() { return waktuPesan.format(FORMATTER); }
    public String getWaktuUpdateFormatted() { return waktuUpdate.format(FORMATTER); }

    public static void resetCounter() { nomorCounter = 1; }

    @Override
    public String toString() {
        return String.format("Pesanan #%03d | %s | Meja %s | %s",
                nomorPesanan, namaPelanggan, nomorMeja, status);
    }
}