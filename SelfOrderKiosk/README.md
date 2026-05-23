# Self Order Kiosk
**Project Akhir — Pemrograman Berorientasi Objek (OOP)**

---

## Deskripsi

Self Order Kiosk adalah aplikasi simulasi sistem pemesanan mandiri restoran berbasis **JavaFX GUI**. Dibangun menggunakan Java 21 dengan menerapkan 4 pilar Pemrograman Berorientasi Objek (OOP). Tampilan antarmuka dirancang sepenuhnya secara **hardcode di kode Java** tanpa menggunakan Scene Builder atau file `.fxml`.

---

## Konsep OOP yang diterapkan

| Konsep | Implementasi |
|--------|-------------|
| **Abstraction** | `User` adalah `abstract class`. Interface `Displayable`, `MenuManageable`, dan `OrderManageable` mendefinisikan kontrak tanpa implementasi |
| **Inheritance** | `Manager` dan `Kitchen` mewarisi `abstract class User` beserta field `protected`-nya |
| **Encapsulation** | Semua field di `model/` menggunakan akses `private` dengan getter/setter. Logika bisnis dipisahkan ke layer `service/` |
| **Polymorphism** | Variabel bertipe `Displayable` di `LoginUI` menampung `KitchenUI` atau `ManagerUI` — `dashboard.buatScene()` menghasilkan tampilan berbeda tergantung role yang login |
| **Enum** | `StatusPesanan` menggunakan enum untuk type safety status pesanan |

---

## Struktur project

```
SelfOrderKiosk/
├── src/java/
│   ├── KioskApp.java                  ← Main class (Entry Point, extends Application)
│   │
│   ├── interfaces/                    ← Kontrak abstraksi (OOP: Abstraction)
│   │   ├── Displayable.java           ← Kontrak buatScene() & getWelcomeMessage()
│   │   ├── MenuManageable.java        ← Kontrak CRUD menu
│   │   └── OrderManageable.java       ← Kontrak manajemen pesanan
│   │
│   ├── model/                         ← Layer data / entity
│   │   ├── User.java                  ← Abstract base class
│   │   ├── Kitchen.java               ← extends User
│   │   ├── Manager.java               ← extends User
│   │   ├── Pelanggan.java             ← Entity pelanggan
│   │   ├── MenuItem.java              ← Entity item menu
│   │   ├── OrderItem.java             ← Entity item dalam pesanan
│   │   ├── Pesanan.java               ← Entity pesanan
│   │   └── StatusPesanan.java         ← Enum status pesanan
│   │
│   ├── service/                       ← Layer logika bisnis
│   │   ├── AuthService.java           ← Autentikasi login/logout
│   │   ├── MenuService.java           ← CRUD menu (implements MenuManageable)
│   │   ├── PesananService.java        ← Manajemen pesanan (implements OrderManageable)
│   │   └── NotaService.java           ← Cetak nota & struk dapur
│   │
│   └── ui/                            ← Layer antarmuka JavaFX (hardcode, tanpa FXML)
│       ├── KioskApp.java              ← Scene awal & navigasi utama
│       ├── LoginUI.java               ← Halaman login staff
│       ├── PelangganUI.java           ← Halaman pemesanan pelanggan
│       ├── KitchenUI.java             ← Dashboard dapur (implements Displayable)
│       └── ManagerUI.java             ← Dashboard manager (implements Displayable)
│
├── pom.xml                            ← Konfigurasi Maven + JavaFX 21
├── compile.sh                         ← Script kompilasi (Linux/Mac)
├── run.sh                             ← Script menjalankan (Linux/Mac)
└── README.md
```

---

## Fitur

### Pelanggan (tanpa login)
- Masukkan nama dan nomor meja
- Lihat daftar menu berdasarkan kategori (Semua / Makanan / Minuman / Snack)
- Tambah item ke keranjang dengan kontrol jumlah (+/-)
- Hapus item dari keranjang
- Tambah catatan khusus pada pesanan
- Konfirmasi pesanan dengan ringkasan total + pajak 10%
- Cek status pesanan berdasarkan nomor pesanan

### Kitchen Staff (login required)
- Akun demo: `dapur1` / `kitchen123` atau `dapur2` / `kitchen456`
- Lihat pesanan masuk (status Menunggu) — terima atau tolak
- Update status pesanan: Menunggu → Diproses → Siap → Selesai
- Tab pesanan: Masuk / Sedang Diproses / Siap Diambil / Semua Aktif / Riwayat
- Badge notifikasi jumlah pesanan per tab (auto-refresh setiap 3 detik)
- Lihat total pendapatan dari pesanan selesai

### Manager (login required)
- Akun demo: `manager` / `manager123` atau `admin` / `admin123`
- Kelola menu: edit harga, toggle ketersediaan, hapus menu
- Tambah menu baru (nama, kategori, harga, deskripsi)
- Lihat statistik: total pesanan, pendapatan, jumlah per status
- Lihat semua pesanan dalam tabel lengkap

---

## Cara menjalankan

### Menggunakan Maven (direkomendasikan):
```bash
mvn javafx:run
```

### Kompilasi manual dengan Maven:
```bash
mvn clean compile
mvn javafx:run
```

### Menggunakan script (Linux/Mac):
```bash
bash compile.sh
bash run.sh
```

---

## Akun demo

| Role    | Username | Password   |
|---------|----------|------------|
| Kitchen | dapur1   | kitchen123 |
| Kitchen | dapur2   | kitchen456 |
| Manager | manager  | manager123 |
| Manager | admin    | admin123   |

---

## Persyaratan sistem

- Java JDK 21 atau lebih baru
- Maven 3.6+
- JavaFX 21 (sudah dikonfigurasi di `pom.xml`)

---

## Alur penggunaan

```
[Halaman Awal]
    ├── Pemesanan (Pelanggan)
    │       ↓
    │   Isi nama & nomor meja
    │       ↓
    │   Pilih menu → Tambah ke keranjang
    │       ↓
    │   Konfirmasi pesanan → Cek status
    │
    └── Login Staff
            ↓
        ┌── Kitchen Dashboard
        │   └── Terima/proses/selesaikan pesanan
        │
        └── Manager Dashboard
            └── Kelola menu & lihat statistik
```

---

*Dibuat untuk Project Akhir Mata Kuliah Pemrograman Berorientasi Objek*
