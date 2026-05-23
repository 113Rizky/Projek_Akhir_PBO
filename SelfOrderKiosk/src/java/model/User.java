package model;

public abstract class User {
    protected String username;
    protected String password;
    protected String namaLengkap;
    protected String role;

    public User(String username, String password, String namaLengkap, String role) {
        this.username = username;
        this.password = password;
        this.namaLengkap = namaLengkap;
        this.role = role;
    }

    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public String getNamaLengkap() { return namaLengkap; }
    public String getRole() { return role; }

    public void setUsername(String username) { this.username = username; }
    public void setPassword(String password) { this.password = password; }
    public void setNamaLengkap(String namaLengkap) { this.namaLengkap = namaLengkap; }
    public void setRole(String role) { this.role = role; }

    @Override
    public String toString() {
        return String.format("[%s] %s (%s)", role, namaLengkap, username);
    }
}