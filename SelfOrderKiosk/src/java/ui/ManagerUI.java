package ui;

import interfaces.Displayable;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import model.Manager;
import model.User;
import model.MenuItem;
import service.AuthService;
import service.MenuService;
import service.PesananService;
import model.StatusPesanan;

import java.util.List;

// PALET: BG #f4f7f4 | SIDEBAR #ffffff | ACCENT #3a7d44 | ACCENT_LT #e8f5e9
//        TEXT #1b2e1c | TEXT_SUB #6b7c6b | BORDER #c8ddc8
public class ManagerUI implements Displayable {

    private Manager manager;
    private Stage stage;
    private AuthService authService;
    private MenuService menuService;
    private PesananService pesananService;
    private Runnable onKembali;

    private String tabAktif = "MENU";
    private VBox kontenArea;

    public ManagerUI(Manager manager, Stage stage, AuthService authService, Runnable onKembali) {
        this.manager = manager;
        this.stage = stage;
        this.authService = authService;
        this.onKembali = onKembali;
        this.menuService = MenuService.getInstance();
        this.pesananService = PesananService.getInstance();
    }

    // ── IMPLEMENTASI Displayable (POLYMORPHISM) ──────────
    @Override
    public String getWelcomeMessage(User user) {
        return "Selamat datang, " + user.getNamaLengkap() + "! Kelola menu, pesanan, dan lihat laporan penjualan.";
    }

    @Override
    public void tampilkanMenu(User user) {
        System.out.println("[Manager] Menu: Kelola Menu | Tambah Menu | Statistik | Semua Pesanan");
    }

    @Override
    public Scene buatScene() {
        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: #f4f7f4;");

        root.setLeft(buatSidebar());

        kontenArea = new VBox(16);
        kontenArea.setPadding(new Insets(24));
        kontenArea.setStyle("-fx-background-color: #f4f7f4;");

        ScrollPane scroll = new ScrollPane(kontenArea);
        scroll.setFitToWidth(true);
        scroll.setStyle("-fx-background: #f4f7f4; -fx-background-color: #f4f7f4; -fx-border-color: transparent;");
        root.setCenter(scroll);

        tampilkanKontenTab();
        Scene scene = new Scene(root, 980, 680);
        stage.setMaximized(true);
        return scene;
    }

    private VBox buatSidebar() {
        VBox sidebar = new VBox(0);
        sidebar.setPrefWidth(220);
        sidebar.setStyle("-fx-background-color: #ffffff; -fx-border-color: #c8ddc8; -fx-border-width: 0 1 0 0;");

        VBox sideHeader = new VBox(6);
        sideHeader.setPadding(new Insets(24, 16, 20, 16));
        sideHeader.setStyle("-fx-background-color: #3a7d44;");

        Label icon = new Label("👔");
        icon.setStyle("-fx-font-size: 32px;");
        Label nama = new Label(manager.getNamaLengkap());
        nama.setStyle("-fx-text-fill: #ffffff; -fx-font-weight: bold; -fx-font-size: 14px;");
        nama.setWrapText(true);
        Label role = new Label("Manager");
        role.setStyle("-fx-text-fill: #d4edda; -fx-font-size: 12px;");
        sideHeader.getChildren().addAll(icon, nama, role);

        VBox nav = new VBox(4);
        nav.setPadding(new Insets(16, 8, 16, 8));

        String[][] menus = {
                {"MENU",      "🍽",  "Kelola Menu"},
                {"TAMBAH",    "➕",  "Tambah Menu Baru"},
                {"STATISTIK", "📊",  "Statistik Pesanan"},
                {"PESANAN",   "📋",  "Semua Pesanan"},
        };

        for (String[] m : menus) {
            nav.getChildren().add(buatNavItem(m[0], m[1], m[2], nav));
        }

        Region spacer = new Region();
        VBox.setVgrow(spacer, Priority.ALWAYS);

        Button btnLogout = new Button("🚪  Logout");
        btnLogout.setMaxWidth(Double.MAX_VALUE);
        btnLogout.setStyle(
                "-fx-background-color: #fdecea; -fx-text-fill: #c62828;" +
                        "-fx-font-weight: bold; -fx-background-radius: 8;" +
                        "-fx-padding: 10; -fx-cursor: hand; -fx-font-size: 13px;" +
                        "-fx-border-color: #f5c6cb; -fx-border-radius: 8; -fx-border-width: 1;"
        );
        btnLogout.setOnAction(e -> {
            authService.logout();
            stage.setScene(new LoginUI(authService, stage, onKembali).buatScene());
        });
        VBox.setMargin(btnLogout, new Insets(0, 8, 4, 8));

        Button btnKembaliAwal = new Button("🏠  Halaman Awal");
        btnKembaliAwal.setMaxWidth(Double.MAX_VALUE);
        btnKembaliAwal.setStyle(
                "-fx-background-color: #e8f5e9; -fx-text-fill: #3a7d44;" +
                        "-fx-font-weight: bold; -fx-background-radius: 8;" +
                        "-fx-padding: 10; -fx-cursor: hand; -fx-font-size: 13px;" +
                        "-fx-border-color: #c8ddc8; -fx-border-radius: 8; -fx-border-width: 1;"
        );
        btnKembaliAwal.setOnAction(e -> {
            authService.logout();
            onKembali.run();
        });
        VBox.setMargin(btnKembaliAwal, new Insets(0, 8, 16, 8));

        sidebar.getChildren().addAll(sideHeader, nav, spacer, btnLogout, btnKembaliAwal);
        return sidebar;
    }

    private HBox buatNavItem(String key, String emoji, String label, VBox nav) {
        HBox item = new HBox(10);
        item.setAlignment(Pos.CENTER_LEFT);
        item.setPadding(new Insets(10, 14, 10, 14));
        item.setStyle("-fx-background-radius: 8; -fx-cursor: hand;");
        item.setUserData(key);

        Label emj = new Label(emoji);
        emj.setStyle("-fx-font-size: 16px;");
        Label lbl = new Label(label);
        lbl.setStyle("-fx-text-fill: " + (key.equals(tabAktif) ? "#3a7d44" : "#6b7c6b") + "; -fx-font-size: 13px;"
                + (key.equals(tabAktif) ? " -fx-font-weight: bold;" : ""));

        item.getChildren().addAll(emj, lbl);
        if (key.equals(tabAktif))
            item.setStyle("-fx-background-color: #e8f5e9; -fx-background-radius: 8; -fx-cursor: hand;" +
                    "-fx-border-color: #c8ddc8; -fx-border-radius: 8; -fx-border-width: 1;");

        item.setOnMouseClicked(e -> {
            tabAktif = key;
            nav.getChildren().forEach(node -> {
                if (node instanceof HBox hb) {
                    boolean aktif = key.equals(hb.getUserData());
                    hb.setStyle(aktif
                            ? "-fx-background-color: #e8f5e9; -fx-background-radius: 8; -fx-cursor: hand;" +
                            "-fx-border-color: #c8ddc8; -fx-border-radius: 8; -fx-border-width: 1;"
                            : "-fx-background-radius: 8; -fx-cursor: hand;");
                    hb.getChildren().stream()
                            .filter(c -> c instanceof Label && !(((Label) c).getStyle().contains("font-size: 16")))
                            .forEach(c -> ((Label) c).setStyle(
                                    "-fx-text-fill: " + (aktif ? "#3a7d44" : "#6b7c6b") +
                                            "; -fx-font-size: 13px;" + (aktif ? " -fx-font-weight: bold;" : "")));
                }
            });
            tampilkanKontenTab();
        });
        item.setOnMouseEntered(e -> { if (!key.equals(tabAktif)) item.setStyle("-fx-background-color: #e8f5e9; -fx-background-radius: 8; -fx-cursor: hand;"); });
        item.setOnMouseExited(e -> { if (!key.equals(tabAktif)) item.setStyle("-fx-background-radius: 8; -fx-cursor: hand;"); });

        return item;
    }

    private void tampilkanKontenTab() {
        kontenArea.getChildren().clear();
        switch (tabAktif) {
            case "MENU"      -> tampilkanKelolaMenu();
            case "TAMBAH"    -> tampilkanTambahMenu();
            case "STATISTIK" -> tampilkanStatistik();
            case "PESANAN"   -> tampilkanSemuaPesanan();
        }
    }

    private void tampilkanKelolaMenu() {
        kontenArea.getChildren().add(buatPageHeader("🍽 Kelola Menu", "Edit harga, hapus, atau ubah ketersediaan menu"));
        List<MenuItem> daftar = menuService.getAllMenu();
        if (daftar.isEmpty()) { kontenArea.getChildren().add(buatEmptyState("Belum ada menu", "🍽")); return; }
        daftar.forEach(item -> kontenArea.getChildren().add(buatKartuMenu(item)));
    }

    private VBox buatKartuMenu(MenuItem item) {
        VBox card = new VBox(10);
        card.setPadding(new Insets(16, 18, 16, 18));
        card.setStyle(
                "-fx-background-color: #ffffff; -fx-background-radius: 10;" +
                        "-fx-border-color: #c8ddc8; -fx-border-radius: 10; -fx-border-width: 1;" +
                        "-fx-effect: dropshadow(gaussian,rgba(58,125,68,0.07),6,0,0,2);"
        );

        HBox row = new HBox(12);
        row.setAlignment(Pos.CENTER_LEFT);

        Label id = new Label("#" + item.getId());
        id.setStyle("-fx-background-color: #e8f5e9; -fx-text-fill: #3a7d44;" +
                "-fx-background-radius: 6; -fx-padding: 4 10 4 10; -fx-font-weight: bold;");

        VBox info = new VBox(3);
        Label nama = new Label(item.getNama());
        nama.setStyle("-fx-text-fill: #1b2e1c; -fx-font-weight: bold; -fx-font-size: 14px;");
        HBox meta = new HBox(8);
        Label kat = new Label(item.getKategori());
        kat.setStyle("-fx-background-color: #e8f5e9; -fx-text-fill: #3a7d44; -fx-background-radius: 4; -fx-padding: 2 8 2 8; -fx-font-size: 11px;");
        Label harga = new Label("Rp " + String.format("%,.0f", item.getHarga()));
        harga.setStyle("-fx-text-fill: #3a7d44; -fx-font-weight: bold; -fx-font-size: 13px;");
        Label status = new Label(item.isTersedia() ? "● Tersedia" : "● Habis");
        status.setStyle("-fx-text-fill: " + (item.isTersedia() ? "#3a7d44" : "#c62828") + "; -fx-font-size: 12px;");
        meta.getChildren().addAll(kat, harga, status);
        Label desk = new Label(item.getDeskripsi());
        desk.setStyle("-fx-text-fill: #8a9e8a; -fx-font-size: 11.5px;");
        info.getChildren().addAll(nama, meta, desk);

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        HBox tombol = new HBox(8);
        tombol.setAlignment(Pos.CENTER_RIGHT);

        Button btnHarga = buatTombolKecil("✏ Edit Harga", "#2980b9");
        btnHarga.setOnAction(e -> dialogEditHarga(item));

        Button btnToggle = buatTombolKecil(item.isTersedia() ? "🚫 Nonaktif" : "✅ Aktifkan",
                item.isTersedia() ? "#e67e22" : "#3a7d44");
        btnToggle.setOnAction(e -> {
            menuService.toggleKetersediaan(item.getId());
            tampilkanKontenTab();
        });

        Button btnHapus = buatTombolKecil("🗑 Hapus", "#c62828");
        btnHapus.setOnAction(e -> {
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Konfirmasi Hapus");
            alert.setHeaderText(null);
            alert.setContentText("Hapus menu \"" + item.getNama() + "\"?");
            alert.showAndWait().ifPresent(res -> {
                if (res == ButtonType.OK) { menuService.hapusMenu(item.getId()); tampilkanKontenTab(); }
            });
        });

        tombol.getChildren().addAll(btnHarga, btnToggle, btnHapus);
        row.getChildren().addAll(id, info, spacer, tombol);
        card.getChildren().add(row);
        return card;
    }

    private void dialogEditHarga(MenuItem item) {
        Dialog<Double> dialog = new Dialog<>();
        dialog.setTitle("Edit Harga");
        dialog.setHeaderText("Edit harga: " + item.getNama());

        ButtonType simpanBtn = new ButtonType("Simpan", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(simpanBtn, ButtonType.CANCEL);

        TextField tfHarga = new TextField(String.format("%.0f", item.getHarga()));
        tfHarga.setStyle("-fx-font-size: 14px; -fx-padding: 8;");

        VBox content = new VBox(10);
        content.getChildren().addAll(new Label("Harga baru (Rp):"), tfHarga);
        content.setPadding(new Insets(10));
        dialog.getDialogPane().setContent(content);

        dialog.setResultConverter(btn -> {
            if (btn == simpanBtn) {
                try { return Double.parseDouble(tfHarga.getText().trim()); } catch (Exception ex) { return null; }
            }
            return null;
        });

        dialog.showAndWait().ifPresent(hargaBaru -> {
            if (hargaBaru != null && hargaBaru > 0) {
                menuService.editHarga(item.getId(), hargaBaru);
                tampilkanKontenTab();
            }
        });
    }

    private void tampilkanTambahMenu() {
        kontenArea.getChildren().add(buatPageHeader("➕ Tambah Menu Baru", "Isi data menu yang ingin ditambahkan"));

        VBox form = new VBox(14);
        form.setPadding(new Insets(24));
        form.setMaxWidth(520);
        form.setStyle(
                "-fx-background-color: #ffffff; -fx-background-radius: 14;" +
                        "-fx-border-color: #c8ddc8; -fx-border-radius: 14; -fx-border-width: 1;" +
                        "-fx-effect: dropshadow(gaussian,rgba(58,125,68,0.08),10,0,0,4);"
        );

        TextField tfNama      = buatFormField("Nama Menu", "Contoh: Nasi Goreng Spesial");
        TextField tfHarga     = buatFormField("Harga (Rp)", "Contoh: 25000 ");
        TextField tfDeskripsi = buatFormField("Deskripsi", "Deskripsi singkat menu");

        // ComboBox Kategori
        ComboBox<String> cbKategori = new ComboBox<>();
        cbKategori.getItems().addAll("Makanan", "Minuman", "Snack");
        cbKategori.setPromptText("-- Pilih Kategori --");
        cbKategori.setMaxWidth(Double.MAX_VALUE);
        cbKategori.setStyle(
                "-fx-background-color: #ffffff; -fx-text-fill: #1b2e1c;" +
                        "-fx-background-radius: 8; -fx-font-size: 13px;" +
                        "-fx-border-color: #c8ddc8; -fx-border-radius: 8; -fx-border-width: 1;"
        );

        Label lblStatus = new Label("");
        lblStatus.setWrapText(true);

        Button btnSimpan = new Button("➕  Tambah Menu");
        btnSimpan.setStyle(
                "-fx-background-color: #3a7d44; -fx-text-fill: white;" +
                        "-fx-font-weight: bold; -fx-background-radius: 8;" +
                        "-fx-padding: 11 24 11 24; -fx-cursor: hand; -fx-font-size: 14px;"
        );
        btnSimpan.setOnAction(e -> {
            String nama     = tfNama.getText().trim();
            String kat      = cbKategori.getValue() != null ? cbKategori.getValue() : "";
            String hargaStr = tfHarga.getText().trim();
            String desk     = tfDeskripsi.getText().trim();

            if (nama.isEmpty() || kat.isEmpty() || hargaStr.isEmpty()) {
                lblStatus.setStyle("-fx-text-fill: #c62828; -fx-font-size: 13px;");
                lblStatus.setText("✘ Nama, kategori, dan harga wajib diisi!");
                return;
            }
            double harga;
            try {
                harga = Double.parseDouble(hargaStr);
                if (harga <= 0) throw new NumberFormatException();
            } catch (NumberFormatException ex) {
                lblStatus.setStyle("-fx-text-fill: #c62828; -fx-font-size: 13px;");
                lblStatus.setText("✘ Harga tidak valid! Masukkan angka lebih dari 0.");
                return;
            }
            if (harga > 100_000_000) {
                lblStatus.setStyle("-fx-text-fill: #c62828; -fx-font-size: 13px;");
                lblStatus.setText("✘ Harga maksimal Rp 100.000.000!");
                return;
            }

            int id = menuService.generateId();
            menuService.tambahMenu(new MenuItem(id, nama, kat, harga, desk));

            lblStatus.setStyle("-fx-text-fill: #3a7d44; -fx-font-size: 13px;");
            lblStatus.setText("✔ Menu \"" + nama + "\" berhasil ditambahkan!");

            tfNama.clear(); cbKategori.setValue(null); tfHarga.clear(); tfDeskripsi.clear();
        });

        form.getChildren().addAll(
                buatFormLabel("Nama Menu"), tfNama,
                buatFormLabel("Kategori"), cbKategori,
                buatFormLabel("Harga (Rp)"), tfHarga,
                buatFormLabel("Deskripsi"), tfDeskripsi,
                btnSimpan, lblStatus
        );

        kontenArea.getChildren().add(form);
    }

    // ── TAB: STATISTIK ───────────────────────────────────
    private void tampilkanStatistik() {
        kontenArea.getChildren().add(buatPageHeader("📊 Statistik Pesanan", "Ringkasan data pesanan restoran"));

        int total      = pesananService.getTotalPesanan();
        int menunggu   = pesananService.countByStatus(StatusPesanan.MENUNGGU);
        int diproses   = pesananService.countByStatus(StatusPesanan.DIPROSES);
        int siap       = pesananService.countByStatus(StatusPesanan.SIAP);
        int selesai    = pesananService.countByStatus(StatusPesanan.SELESAI);
        int dibatalkan = pesananService.countByStatus(StatusPesanan.DIBATALKAN);
        double pendapatan = pesananService.getTotalPendapatan();

        HBox row1 = new HBox(12);
        row1.getChildren().addAll(
                buatStatCard("📋 Total Pesanan",    String.valueOf(total),                          "#2980b9"),
                buatStatCard("💰 Total Pendapatan", String.format("Rp %,.0f", pendapatan),         "#3a7d44")
        );

        HBox row2 = new HBox(12);
        row2.getChildren().addAll(
                buatStatCard("⏳ Menunggu",   String.valueOf(menunggu),   "#e67e22"),
                buatStatCard("🔄 Diproses",   String.valueOf(diproses),   "#2980b9"),
                buatStatCard("✅ Siap",        String.valueOf(siap),       "#3a7d44"),
                buatStatCard("🎉 Selesai",    String.valueOf(selesai),    "#7b68ee"),
                buatStatCard("❌ Dibatalkan", String.valueOf(dibatalkan), "#c62828")
        );

        VBox infoMenu = new VBox(8);
        infoMenu.setPadding(new Insets(18));
        infoMenu.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 10;" +
                "-fx-border-color: #c8ddc8; -fx-border-radius: 10; -fx-border-width: 1;");
        Label hdrMenu = new Label("🍽 Info Menu");
        hdrMenu.setStyle("-fx-text-fill: #1b2e1c; -fx-font-weight: bold; -fx-font-size: 15px;");
        long tersedia = menuService.getAllMenu().stream().filter(MenuItem::isTersedia).count();
        long habis    = menuService.getAllMenu().stream().filter(m -> !m.isTersedia()).count();
        Label infoMenuLbl = new Label(
                "Total menu: " + menuService.getTotalMenu() +
                        "  •  Tersedia: " + tersedia +
                        "  •  Tidak tersedia: " + habis
        );
        infoMenuLbl.setStyle("-fx-text-fill: #6b7c6b; -fx-font-size: 13px;");
        infoMenu.getChildren().addAll(hdrMenu, infoMenuLbl);

        kontenArea.getChildren().addAll(row1, row2, infoMenu);
    }

    // ── TAB: SEMUA PESANAN ───────────────────────────────
    private void tampilkanSemuaPesanan() {
        kontenArea.getChildren().add(buatPageHeader("📋 Semua Pesanan", "Daftar seluruh pesanan"));

        var semua = pesananService.getAllPesanan();
        if (semua.isEmpty()) { kontenArea.getChildren().add(buatEmptyState("Belum ada pesanan", "📋")); return; }

        HBox hdr = new HBox();
        hdr.setPadding(new Insets(8, 14, 8, 14));
        hdr.setStyle("-fx-background-color: #e8f5e9; -fx-background-radius: 8 8 0 0;" +
                "-fx-border-color: #c8ddc8; -fx-border-width: 1 1 0 1; -fx-border-radius: 8 8 0 0;");
        for (String[] col : new String[][]{{"No", "60"}, {"Pelanggan", "160"}, {"Meja", "70"},
                {"Status", "180"}, {"Waktu", "160"}, {"Total", "130"}}) {
            Label l = new Label(col[0]);
            l.setStyle("-fx-text-fill: #3a7d44; -fx-font-weight: bold; -fx-font-size: 12px;");
            l.setMinWidth(Double.parseDouble(col[1]));
            hdr.getChildren().add(l);
        }

        VBox tabel = new VBox(0);
        tabel.getChildren().add(hdr);

        for (int i = 0; i < semua.size(); i++) {
            var p = semua.get(i);
            HBox row = new HBox();
            row.setPadding(new Insets(9, 14, 9, 14));
            row.setStyle("-fx-background-color: " + (i % 2 == 0 ? "#ffffff" : "#f4f7f4") + ";" +
                    "-fx-border-color: #c8ddc8; -fx-border-width: 0 1 1 1;");

            for (String[] col : new String[][]{
                    {"#" + String.format("%03d", p.getNomorPesanan()), "60"},
                    {p.getNamaPelanggan(), "160"},
                    {p.getNomorMeja(), "70"},
                    {p.getStatus().getLabel(), "180"},
                    {p.getWaktuPesanFormatted(), "160"},
                    {"Rp " + String.format("%,.0f", pesananService.getGrandTotal(p)), "130"}
            }) {
                Label l = new Label(col[0]);
                l.setStyle("-fx-text-fill: #1b2e1c; -fx-font-size: 12px;");
                l.setMinWidth(Double.parseDouble(col[1]));
                row.getChildren().add(l);
            }
            tabel.getChildren().add(row);
        }
        tabel.setStyle("-fx-border-radius: 0 0 8 8;" +
                "-fx-effect: dropshadow(gaussian,rgba(58,125,68,0.07),6,0,0,2);");
        kontenArea.getChildren().add(tabel);
    }

    private VBox buatPageHeader(String judul, String sub) {
        VBox h = new VBox(4);
        Label j = new Label(judul);
        j.setStyle("-fx-text-fill: #1b2e1c; -fx-font-size: 22px; -fx-font-weight: bold;");
        Label s = new Label(sub);
        s.setStyle("-fx-text-fill: #6b7c6b; -fx-font-size: 13px;");
        h.getChildren().addAll(j, s);
        return h;
    }

    private VBox buatEmptyState(String pesan, String emoji) {
        VBox v = new VBox(12);
        v.setAlignment(Pos.CENTER);
        v.setPadding(new Insets(60));
        Label em = new Label(emoji);
        em.setStyle("-fx-font-size: 48px;");
        Label lbl = new Label(pesan);
        lbl.setStyle("-fx-text-fill: #a0b4a0; -fx-font-size: 15px;");
        v.getChildren().addAll(em, lbl);
        return v;
    }

    private VBox buatStatCard(String label, String value, String color) {
        VBox card = new VBox(4);
        card.setPadding(new Insets(14, 18, 14, 18));
        card.setStyle(
                "-fx-background-color: #ffffff; -fx-background-radius: 10;" +
                        "-fx-border-color: " + color + "44; -fx-border-radius: 10; -fx-border-width: 1;"
        );
        HBox.setHgrow(card, Priority.ALWAYS);
        Label lbl = new Label(label);
        lbl.setStyle("-fx-text-fill: #6b7c6b; -fx-font-size: 12px;");
        Label val = new Label(value);
        val.setStyle("-fx-text-fill: " + color + "; -fx-font-weight: bold; -fx-font-size: 18px;");
        card.getChildren().addAll(lbl, val);
        return card;
    }

    private TextField buatFormField(String id, String prompt) {
        TextField tf = new TextField();
        tf.setPromptText(prompt);
        tf.setStyle(
                "-fx-background-color: #ffffff; -fx-text-fill: #1b2e1c;" +
                        "-fx-prompt-text-fill: #a0b4a0; -fx-background-radius: 8;" +
                        "-fx-padding: 10 14 10 14; -fx-font-size: 13px;" +
                        "-fx-border-color: #c8ddc8; -fx-border-radius: 8; -fx-border-width: 1;"
        );
        return tf;
    }

    private Label buatFormLabel(String text) {
        Label l = new Label(text);
        l.setStyle("-fx-text-fill: #6b7c6b; -fx-font-size: 12px;");
        return l;
    }

    private Button buatTombolKecil(String teks, String warna) {
        Button b = new Button(teks);
        b.setStyle(
                "-fx-background-color: " + warna + "18;" +
                        "-fx-text-fill: " + warna + "; -fx-font-weight: bold;" +
                        "-fx-background-radius: 6; -fx-padding: 5 12 5 12;" +
                        "-fx-cursor: hand; -fx-font-size: 12px;" +
                        "-fx-border-color: " + warna + "44; -fx-border-radius: 6; -fx-border-width: 1;"
        );
        return b;
    }
}