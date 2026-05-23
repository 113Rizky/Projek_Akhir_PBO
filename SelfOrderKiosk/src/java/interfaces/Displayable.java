package interfaces;

import javafx.scene.Scene;
import model.User;

/**
 POLYMORPHISM: Diimplementasikan berbeda oleh KitchenUI dan ManagerUI.
 Dengan interface ini, LoginUI tidak perlu tahu apakah user itu
 Kitchen atau Manager — cukup panggil buatScene() dan getWelcomeMessage().
 */
public interface Displayable {

    /** Mengembalikan pesan sambutan sesuai role user */
    String getWelcomeMessage(User user);

    /** Menampilkan menu pilihan sesuai role user */
    void tampilkanMenu(User user);

    /**
     * Membuat Scene JavaFX sesuai role user.
     * Inilah inti polymorphism: satu pemanggilan, dua perilaku berbeda.
     */
    Scene buatScene();
}