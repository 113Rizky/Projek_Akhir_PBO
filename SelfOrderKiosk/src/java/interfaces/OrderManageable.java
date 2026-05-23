package interfaces;

import model.OrderItem;
import model.Pesanan;
import model.StatusPesanan;
import java.util.List;

/**
 * Interface OrderManageable mendefinisikan kontrak operasi pesanan.
 *
 * Diimplementasikan oleh: PesananService
 */
public interface OrderManageable {

    boolean simpanPesanan(Pesanan pesanan);

    boolean updateStatus(int nomorPesanan, StatusPesanan statusBaru);

    boolean batalkanPesanan(int nomorPesanan);

    Pesanan cariPesananByNomor(int nomorPesanan);

    List<Pesanan> getAllPesanan();

    List<Pesanan> getPesananByStatus(StatusPesanan status);

    void tambahItem(Pesanan pesanan, OrderItem item);

    boolean hapusItem(Pesanan pesanan, int index);
}
