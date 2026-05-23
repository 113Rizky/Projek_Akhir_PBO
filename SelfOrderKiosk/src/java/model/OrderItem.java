package model;

public class OrderItem {

    private MenuItem menuItem;
    private int jumlah;
    private String catatan;

    public OrderItem(MenuItem menuItem, int jumlah) {
        this.menuItem = menuItem;
        this.jumlah = jumlah;
        this.catatan = "";
    }

    public OrderItem(MenuItem menuItem, int jumlah, String catatan) {
        this.menuItem = menuItem;
        this.jumlah = jumlah;
        this.catatan = catatan;
    }

    public MenuItem getMenuItem() { return menuItem; }
    public int getJumlah() { return jumlah; }
    public String getCatatan() { return catatan; }

    public void setMenuItem(MenuItem menuItem) { this.menuItem = menuItem; }
    public void setJumlah(int jumlah) { this.jumlah = jumlah; }
    public void setCatatan(String catatan) { this.catatan = catatan; }

    @Override
    public String toString() {
        return menuItem.getNama() + " x" + jumlah
                + (catatan.isEmpty() ? "" : " (Catatan: " + catatan + ")");
    }
}