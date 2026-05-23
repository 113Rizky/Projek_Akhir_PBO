package interfaces;

import model.MenuItem;
import java.util.List;

/**
 * Interface MenuManageable mendefinisikan kontrak operasi CRUD menu.
 *
 * Diimplementasikan oleh: MenuService
 */
public interface MenuManageable {

    boolean tambahMenu(MenuItem item);

    boolean hapusMenu(int id);

    boolean editHarga(int id, double hargaBaru);

    MenuItem cariMenuById(int id);

    List<MenuItem> getAllMenu();
}
