package service;

import model.Kitchen;
import model.Manager;
import model.User;

import java.util.ArrayList;
import java.util.List;

public class AuthService {

    private List<User> daftarUser;
    private User userAktif;

    public AuthService() {
        this.daftarUser = new ArrayList<>();
        this.userAktif = null;
        inisialisasiUserDefault();
    }

    private void inisialisasiUserDefault() {
        daftarUser.add(new Kitchen("dapur1",   "kitchen123", "Budi Santoso"));
        daftarUser.add(new Kitchen("dapur2",   "kitchen456", "Sari Dewi"));
        daftarUser.add(new Manager("manager",  "manager123", "Ahmad Fauzi"));
        daftarUser.add(new Manager("admin",    "admin123",   "Rina Permata"));
    }

    // AUTENTIKASI


    public boolean verifikasiPassword(User user, String inputPassword) {
        return user.getPassword().equals(inputPassword);
    }

    public User login(String username, String password) {
        for (User user : daftarUser) {
            if (user.getUsername().equals(username)
                    && verifikasiPassword(user, password)) {  // fix: bukan user.verifikasiPassword()
                userAktif = user;
                return user;
            }
        }
        return null;
    }

    public void logout() {
        userAktif = null;
    }

    // CEK STATUS LOGIN

    public boolean isLoggedIn() {
        return userAktif != null;
    }

    public boolean isKitchen() {
        return userAktif != null && userAktif.getRole().equals("KITCHEN");
    }

    public boolean isManager() {
        return userAktif != null && userAktif.getRole().equals("MANAGER");
    }

    // GETTER
    public User getUserAktif() {
        return userAktif;
    }

    public List<User> getAllUser() {
        return new ArrayList<>(daftarUser);
    }

    // MANAJEMEN USER

    public boolean tambahUser(User user) {
        for (User existing : daftarUser) {
            if (existing.getUsername().equals(user.getUsername())) {
                return false;
            }
        }
        daftarUser.add(user);
        return true;
    }
}