package service;

import interfaces.MenuManageable;
import model.MenuItem;
import java.util.ArrayList;
import java.util.List;

public class MenuService implements MenuManageable {

    private static MenuService instance;
    private List<MenuItem> daftarMenu;

    private MenuService() {
        daftarMenu = new ArrayList<>();
        inisialisasiMenuDefault();
    }

    public static MenuService getInstance() {
        if (instance == null) {
            instance = new MenuService();
        }
        return instance;
    }

    private void inisialisasiMenuDefault() {
        tambahMenu(new MenuItem(1, "Nasi Goreng Spesial",  "Makanan", 25000, "Nasi goreng dengan telur dan ayam"));
        tambahMenu(new MenuItem(2, "Mie Goreng Jumbo",     "Makanan", 22000, "Mie goreng porsi besar"));
        tambahMenu(new MenuItem(3, "Ayam Bakar Madu",      "Makanan", 35000, "Ayam bakar saus madu"));
        tambahMenu(new MenuItem(4, "Es Teh Manis",         "Minuman",  8000, "Teh manis dingin segar"));
        tambahMenu(new MenuItem(5, "Jus Alpukat",          "Minuman", 15000, "Jus alpukat segar"));
        tambahMenu(new MenuItem(6, "Kentang Goreng Crispy","Snack",   12000, "Kentang goreng crispy"));
    }

    public int generateId() {
        return daftarMenu.stream().mapToInt(MenuItem::getId).max().orElse(0) + 1;
    }

    @Override
    public boolean tambahMenu(MenuItem item) {
        daftarMenu.add(item);
        return true;
    }

    @Override
    public boolean hapusMenu(int id) {
        return daftarMenu.removeIf(item -> item.getId() == id);
    }

    @Override
    public boolean editHarga(int id, double hargaBaru) {
        for (MenuItem item : daftarMenu) {
            if (item.getId() == id) {
                item.setHarga(hargaBaru);
                return true;
            }
        }
        return false;
    }

    @Override
    public MenuItem cariMenuById(int id) {
        for (MenuItem item : daftarMenu) {
            if (item.getId() == id) return item;
        }
        return null;
    }

    @Override
    public List<MenuItem> getAllMenu() {
        return daftarMenu;
    }

    public boolean editNama(int id, String namaBaru) {
        for (MenuItem item : daftarMenu) {
            if (item.getId() == id) {
                item.setNama(namaBaru);
                return true;
            }
        }
        return false;
    }

    public List<MenuItem> cariMenuByNama(String keyword) {
        List<MenuItem> hasil = new ArrayList<>();
        for (MenuItem item : daftarMenu) {
            if (item.getNama().toLowerCase().contains(keyword.toLowerCase())) hasil.add(item);
        }
        return hasil;
    }

    public List<MenuItem> getMenuByKategori(String kategori) {
        List<MenuItem> hasil = new ArrayList<>();
        for (MenuItem item : daftarMenu) {
            if (item.getKategori().equalsIgnoreCase(kategori) && item.isTersedia()) hasil.add(item);
        }
        return hasil;
    }

    public int getTotalMenu() { return daftarMenu.size(); }

    public boolean toggleKetersediaan(int id) {
        for (MenuItem item : daftarMenu) {
            if (item.getId() == id) {
                item.setTersedia(!item.isTersedia());
                return true;
            }
        }
        return false;
    }
}