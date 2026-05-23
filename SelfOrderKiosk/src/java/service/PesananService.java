package service;

import interfaces.OrderManageable;
import model.OrderItem;
import model.Pesanan;
import model.StatusPesanan;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class PesananService implements OrderManageable {

    private static PesananService instance;
    private List<Pesanan> daftarPesanan;

    private PesananService() {
        this.daftarPesanan = new ArrayList<>();
    }

    public static PesananService getInstance() {
        if (instance == null) instance = new PesananService();
        return instance;
    }

    // ITEM

    public double getSubtotalItem(OrderItem item) {
        return item.getMenuItem().getHarga() * item.getJumlah();
    }

    @Override
    public void tambahItem(Pesanan pesanan, OrderItem itemBaru) {
        for (OrderItem existing : pesanan.getItems()) {
            if (existing.getMenuItem().getId() == itemBaru.getMenuItem().getId()) {
                existing.setJumlah(existing.getJumlah() + itemBaru.getJumlah());
                return;
            }
        }
        pesanan.getItems().add(itemBaru);
    }

    @Override
    public boolean hapusItem(Pesanan pesanan, int index) {
        List<OrderItem> items = pesanan.getItems();
        if (index >= 0 && index < items.size()) {
            items.remove(index);
            return true;
        }
        return false;
    }

    // HARGA

    public double getTotalHarga(Pesanan pesanan) {
        double total = 0;
        for (OrderItem item : pesanan.getItems()) total += getSubtotalItem(item);
        return total;
    }

    public double getPajak(Pesanan pesanan) { return getTotalHarga(pesanan) * 0.10; }

    public double getGrandTotal(Pesanan pesanan) { return getTotalHarga(pesanan) + getPajak(pesanan); }

    public void updateStatusPesanan(Pesanan pesanan, StatusPesanan statusBaru) {
        pesanan.setStatus(statusBaru);
        pesanan.setWaktuUpdate(LocalDateTime.now());
    }

    @Override
    public boolean simpanPesanan(Pesanan pesanan) {
        if (pesanan == null || pesanan.getItems().isEmpty()) return false;
        daftarPesanan.add(pesanan);
        return true;
    }

    @Override
    public boolean updateStatus(int nomorPesanan, StatusPesanan statusBaru) {
        for (Pesanan pesanan : daftarPesanan) {
            if (pesanan.getNomorPesanan() == nomorPesanan) {
                updateStatusPesanan(pesanan, statusBaru);
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean batalkanPesanan(int nomorPesanan) {
        return updateStatus(nomorPesanan, StatusPesanan.DIBATALKAN);
    }

    @Override
    public Pesanan cariPesananByNomor(int nomorPesanan) {
        for (Pesanan pesanan : daftarPesanan) {
            if (pesanan.getNomorPesanan() == nomorPesanan) return pesanan;
        }
        return null;
    }

    @Override
    public List<Pesanan> getAllPesanan() {
        return new ArrayList<>(daftarPesanan);
    }

    @Override
    public List<Pesanan> getPesananByStatus(StatusPesanan status) {
        List<Pesanan> hasil = new ArrayList<>();
        for (Pesanan pesanan : daftarPesanan) {
            if (pesanan.getStatus() == status) hasil.add(pesanan);
        }
        return hasil;
    }
    
    public boolean hapusPesanan(int nomorPesanan) {
        return daftarPesanan.removeIf(p -> p.getNomorPesanan() == nomorPesanan);
    }

    public List<Pesanan> getPesananAktif() {
        List<Pesanan> hasil = new ArrayList<>();
        for (Pesanan pesanan : daftarPesanan) {
            if (pesanan.getStatus() != StatusPesanan.SELESAI &&
                    pesanan.getStatus() != StatusPesanan.DIBATALKAN) hasil.add(pesanan);
        }
        return hasil;
    }

    public List<Pesanan> getPesananSelesai() { return getPesananByStatus(StatusPesanan.SELESAI); }

    public List<Pesanan> cariPesananByNamaPelanggan(String nama) {
        List<Pesanan> hasil = new ArrayList<>();
        for (Pesanan pesanan : daftarPesanan) {
            if (pesanan.getNamaPelanggan().toLowerCase().contains(nama.toLowerCase())) hasil.add(pesanan);
        }
        return hasil;
    }

    public double getTotalPendapatan() {
        double total = 0;
        for (Pesanan pesanan : daftarPesanan) {
            if (pesanan.getStatus() == StatusPesanan.SELESAI) total += getGrandTotal(pesanan);
        }
        return total;
    }

    public double getTotalSemuaPesanan() {
        double total = 0;
        for (Pesanan pesanan : daftarPesanan) {
            if (pesanan.getStatus() != StatusPesanan.DIBATALKAN) total += getGrandTotal(pesanan);
        }
        return total;
    }

    public int countByStatus(StatusPesanan status) {
        int count = 0;
        for (Pesanan pesanan : daftarPesanan) {
            if (pesanan.getStatus() == status) count++;
        }
        return count;
    }

    public int getTotalPesanan() { return daftarPesanan.size(); }
}