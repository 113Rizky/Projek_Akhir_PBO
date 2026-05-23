package model;

public class Kitchen extends User {

    public Kitchen(String username, String password, String namaLengkap) {
        super(username, password, namaLengkap, "KITCHEN");
    }

    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public String getNamaLengkap() { return namaLengkap; }
    public String getRole() { return role; }

    public void setUsername(String username) { this.username = username; }
    public void setPassword(String password) { this.password = password; }
    public void setNamaLengkap(String namaLengkap) { this.namaLengkap = namaLengkap; }
}