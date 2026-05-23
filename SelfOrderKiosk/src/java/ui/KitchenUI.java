package ui;

import interfaces.Displayable;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import javafx.util.Duration;
import model.Kitchen;
import model.User;
import model.OrderItem;
import model.Pesanan;
import model.StatusPesanan;
import service.AuthService;
import service.NotaService;
import service.PesananService;

import java.util.List;

public class KitchenUI implements Displayable {

    private Kitchen kitchen;
    private Stage stage;
    private AuthService authService;
    private PesananService pesananService;
    private NotaService notaService;
    private Runnable onKembali;

    private String tabAktif = "MASUK";
    private VBox kontenArea;
    private Label badgeMasuk, badgeDiproses, badgeSiap;

    public KitchenUI(Kitchen kitchen, Stage stage, AuthService authService, Runnable onKembali) {
        this.kitchen = kitchen;
        this.stage = stage;
        this.authService = authService;
        this.onKembali = onKembali;
        this.pesananService = PesananService.getInstance();
        this.notaService = new NotaService(pesananService);
    }

    //  (POLYMORPHISM)
    @Override
    public String getWelcomeMessage(User user) {
        return "Selamat datang, " + user.getNamaLengkap() + "! Pantau dan update status pesanan masuk.";
    }

    @Override
    public void tampilkanMenu(User user) {
        System.out.println("[Kitchen] Menu: Pesanan Masuk | Diproses | Siap | Semua Aktif | Riwayat");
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

        Timeline refresh = new Timeline(new KeyFrame(Duration.seconds(3), e -> {
            updateBadge();
            tampilkanKontenTab();
        }));
        refresh.setCycleCount(Timeline.INDEFINITE);
        refresh.play();

        tampilkanKontenTab();
        return new Scene(root, 980, 680);
    }

    private VBox buatSidebar() {
        VBox sidebar = new VBox(0);
        sidebar.setPrefWidth(220);
        sidebar.setStyle("-fx-background-color: #ffffff; -fx-border-color: #c8ddc8; -fx-border-width: 0 1 0 0;");

        VBox sideHeader = new VBox(6);
        sideHeader.setPadding(new Insets(24, 16, 20, 16));
        sideHeader.setStyle("-fx-background-color: #3a7d44;");

        Label icon = new Label("👨‍🍳");
        icon.setStyle("-fx-font-size: 32px;");
        Label nama = new Label(kitchen.getNamaLengkap());
        nama.setStyle("-fx-text-fill: #ffffff; -fx-font-weight: bold; -fx-font-size: 14px;");
        nama.setWrapText(true);
        Label role = new Label("Kitchen Staff");
        role.setStyle("-fx-text-fill: #d4edda; -fx-font-size: 12px;");

        sideHeader.getChildren().addAll(icon, nama, role);

        VBox nav = new VBox(4);
        nav.setPadding(new Insets(16, 8, 16, 8));

        String[][] menus = {
                {"MASUK",    "📥", "Pesanan Masuk"},
                {"DIPROSES", "🔄", "Sedang Diproses"},
                {"SIAP",     "✅", "Siap Diambil"},
                {"AKTIF",    "📋", "Semua Aktif"},
                {"RIWAYAT",  "📜", "Riwayat"},
        };

        for (String[] m : menus) {
            nav.getChildren().add(buatNavItem(m[0], m[1], m[2]));
        }

        badgeMasuk    = cariLabel(nav, "MASUK");
        badgeDiproses = cariLabel(nav, "DIPROSES");
        badgeSiap     = cariLabel(nav, "SIAP");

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

    private HBox buatNavItem(String key, String emoji, String label) {
        HBox item = new HBox(10);
        item.setAlignment(Pos.CENTER_LEFT);
        item.setPadding(new Insets(10, 14, 10, 14));
        item.setStyle("-fx-background-radius: 8; -fx-cursor: hand;");
        item.setUserData(key);

        Label emj = new Label(emoji);
        emj.setStyle("-fx-font-size: 16px;");
        Label lbl = new Label(label);
        lbl.setStyle("-fx-text-fill: #6b7c6b; -fx-font-size: 13px;");

        Label badge = new Label("");
        badge.setStyle(
                "-fx-background-color: #3a7d44; -fx-text-fill: white;" +
                        "-fx-background-radius: 10; -fx-padding: 1 7 1 7;" +
                        "-fx-font-size: 11px; -fx-font-weight: bold;"
        );
        badge.setVisible(false);
        badge.setUserData("badge_" + key);

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        item.getChildren().addAll(emj, lbl, spacer, badge);
        updateGayaNavItem(item, key.equals(tabAktif));

        item.setOnMouseClicked(e -> {
            tabAktif = key;
            item.getParent().getChildrenUnmodifiable().forEach(node -> {
                if (node instanceof HBox && node.getUserData() != null) {
                    updateGayaNavItem((HBox) node, node.getUserData().equals(tabAktif));
                }
            });
            tampilkanKontenTab();
        });
        item.setOnMouseEntered(e -> {
            if (!key.equals(tabAktif)) item.setStyle("-fx-background-color: #e8f5e9; -fx-background-radius: 8; -fx-cursor: hand;");
        });
        item.setOnMouseExited(e -> updateGayaNavItem(item, key.equals(tabAktif)));

        return item;
    }

    private void updateGayaNavItem(HBox item, boolean aktif) {
        if (aktif) {
            item.setStyle("-fx-background-color: #e8f5e9; -fx-background-radius: 8; -fx-cursor: hand;" +
                    "-fx-border-color: #c8ddc8; -fx-border-radius: 8; -fx-border-width: 1;");
            item.getChildren().filtered(n -> n instanceof Label && ((Label) n).getStyle().contains("#6b7c6b"))
                    .forEach(n -> ((Label) n).setStyle("-fx-text-fill: #3a7d44; -fx-font-size: 13px; -fx-font-weight: bold;"));
        } else {
            item.setStyle("-fx-background-radius: 8; -fx-cursor: hand;");
            item.getChildren().filtered(n -> n instanceof Label && ((Label) n).getStyle().contains("#3a7d44") && !((Label) n).getStyle().contains("font-size: 16"))
                    .forEach(n -> ((Label) n).setStyle("-fx-text-fill: #6b7c6b; -fx-font-size: 13px;"));
        }
    }

    private Label cariLabel(VBox nav, String key) {
        for (var node : nav.getChildren()) {
            if (node instanceof HBox hb && key.equals(hb.getUserData())) {
                for (var child : hb.getChildren()) {
                    if (child instanceof Label l && l.getUserData() != null
                            && l.getUserData().equals("badge_" + key)) {
                        return l;
                    }
                }
            }
        }
        return new Label();
    }

    private void updateBadge() {
        setBadge(badgeMasuk,    pesananService.countByStatus(StatusPesanan.MENUNGGU));
        setBadge(badgeDiproses, pesananService.countByStatus(StatusPesanan.DIPROSES));
        setBadge(badgeSiap,     pesananService.countByStatus(StatusPesanan.SIAP));
    }

    private void setBadge(Label badge, int count) {
        if (count > 0) { badge.setText(String.valueOf(count)); badge.setVisible(true); }
        else badge.setVisible(false);
    }

    private void tampilkanKontenTab() {
        updateBadge();
        kontenArea.getChildren().clear();
        switch (tabAktif) {
            case "MASUK"    -> tampilkanPesananMasuk();
            case "DIPROSES" -> tampilkanPesananDiproses();
            case "SIAP"     -> tampilkanPesananSiap();
            case "AKTIF"    -> tampilkanSemuaAktif();
            case "RIWAYAT"  -> tampilkanRiwayat();
        }
    }

    private void tampilkanPesananMasuk() {
        kontenArea.getChildren().add(buatPageHeader("📥 Pesanan Masuk", "Konfirmasi atau tolak pesanan baru"));
        List<Pesanan> list = pesananService.getPesananByStatus(StatusPesanan.MENUNGGU);
        if (list.isEmpty()) kontenArea.getChildren().add(buatEmptyState("Tidak ada pesanan menunggu konfirmasi", "⏳"));
        else list.forEach(p -> kontenArea.getChildren().add(buatKartuPesananKitchen(p, "MASUK")));
    }

    private void tampilkanPesananDiproses() {
        kontenArea.getChildren().add(buatPageHeader("🔄 Sedang Diproses", "Pesanan yang sedang dimasak"));
        List<Pesanan> list = pesananService.getPesananByStatus(StatusPesanan.DIPROSES);
        if (list.isEmpty()) kontenArea.getChildren().add(buatEmptyState("Tidak ada pesanan yang sedang dimasak", "🍳"));
        else list.forEach(p -> kontenArea.getChildren().add(buatKartuPesananKitchen(p, "DIPROSES")));
    }

    private void tampilkanPesananSiap() {
        kontenArea.getChildren().add(buatPageHeader("✅ Pesanan Siap", "Tandai pesanan yang sudah diambil"));
        List<Pesanan> list = pesananService.getPesananByStatus(StatusPesanan.SIAP);
        if (list.isEmpty()) kontenArea.getChildren().add(buatEmptyState("Tidak ada pesanan siap diambil", "✅"));
        else list.forEach(p -> kontenArea.getChildren().add(buatKartuPesananKitchen(p, "SIAP")));
    }

    private void tampilkanSemuaAktif() {
        kontenArea.getChildren().add(buatPageHeader("📋 Semua Pesanan Aktif", "Semua pesanan yang belum selesai"));
        List<Pesanan> list = pesananService.getPesananAktif();
        if (list.isEmpty()) kontenArea.getChildren().add(buatEmptyState("Tidak ada pesanan aktif saat ini", "📋"));
        else list.forEach(p -> kontenArea.getChildren().add(buatKartuPesananInfo(p)));
    }

    private void tampilkanRiwayat() {
        kontenArea.getChildren().add(buatPageHeader("📜 Riwayat Pesanan", "Pesanan selesai & dibatalkan"));
        List<Pesanan> selesai    = pesananService.getPesananByStatus(StatusPesanan.SELESAI);
        List<Pesanan> dibatalkan = pesananService.getPesananByStatus(StatusPesanan.DIBATALKAN);

        HBox stats = new HBox(12);
        stats.getChildren().addAll(
                buatStatCard("🎉 Selesai",    String.valueOf(selesai.size()),    "#3a7d44"),
                buatStatCard("❌ Dibatalkan", String.valueOf(dibatalkan.size()), "#c62828"),
                buatStatCard("💰 Pendapatan", String.format("Rp %,.0f", pesananService.getTotalPendapatan()), "#e67e22")
        );
        kontenArea.getChildren().add(stats);

        if (!selesai.isEmpty()) {
            kontenArea.getChildren().add(buatSectionLabel("Pesanan Selesai"));
            selesai.forEach(p -> kontenArea.getChildren().add(buatKartuPesananInfo(p)));
        }
        if (!dibatalkan.isEmpty()) {
            kontenArea.getChildren().add(buatSectionLabel("Pesanan Dibatalkan"));
            dibatalkan.forEach(p -> kontenArea.getChildren().add(buatKartuPesananInfo(p)));
        }
        if (selesai.isEmpty() && dibatalkan.isEmpty())
            kontenArea.getChildren().add(buatEmptyState("Belum ada riwayat pesanan", "📜"));
    }

    private VBox buatKartuPesananKitchen(Pesanan p, String mode) {
        VBox card = new VBox(12);
        card.setPadding(new Insets(18));
        card.setStyle(
                "-fx-background-color: #ffffff; -fx-background-radius: 12;" +
                        "-fx-border-color: #c8ddc8; -fx-border-radius: 12; -fx-border-width: 1;" +
                        "-fx-effect: dropshadow(gaussian,rgba(58,125,68,0.08),8,0,0,3);"
        );

        HBox header = new HBox(12);
        header.setAlignment(Pos.CENTER_LEFT);

        Label noPesanan = new Label("#" + String.format("%03d", p.getNomorPesanan()));
        noPesanan.setStyle("-fx-text-fill: #3a7d44; -fx-font-weight: bold; -fx-font-size: 18px;");

        VBox info = new VBox(2);
        Label pelanggan = new Label("👤 " + p.getNamaPelanggan());
        pelanggan.setStyle("-fx-text-fill: #1b2e1c; -fx-font-weight: bold; -fx-font-size: 14px;");
        Label meja = new Label("🪑 Meja " + p.getNomorMeja() + "  •  🕐 " + p.getWaktuPesanFormatted());
        meja.setStyle("-fx-text-fill: #6b7c6b; -fx-font-size: 12px;");
        info.getChildren().addAll(pelanggan, meja);

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Label statusBadge = buatStatusBadge(p.getStatus());
        header.getChildren().addAll(noPesanan, info, spacer, statusBadge);

        VBox items = new VBox(4);
        items.setStyle(
                "-fx-background-color: #e8f5e9; -fx-background-radius: 8;" +
                        "-fx-border-color: #c8ddc8; -fx-border-radius: 8; -fx-border-width: 1;" +
                        "-fx-padding: 10 14 10 14;"
        );
        for (OrderItem item : p.getItems()) {
            HBox row = new HBox(8);
            Label qty = new Label("[" + item.getJumlah() + "x]");
            qty.setStyle("-fx-text-fill: #3a7d44; -fx-font-weight: bold; -fx-font-size: 13px; -fx-min-width: 40;");
            Label nama = new Label(item.getMenuItem().getNama());
            nama.setStyle("-fx-text-fill: #1b2e1c; -fx-font-size: 13px;");
            row.getChildren().addAll(qty, nama);
            items.getChildren().add(row);
            if (!item.getCatatan().isEmpty()) {
                Label cat = new Label("   📝 " + item.getCatatan());
                cat.setStyle("-fx-text-fill: #e67e22; -fx-font-size: 11px;");
                items.getChildren().add(cat);
            }
        }
        if (!p.getCatatanKhusus().isEmpty()) {
            Label catKhusus = new Label("📌 Catatan: " + p.getCatatanKhusus());
            catKhusus.setStyle("-fx-text-fill: #e67e22; -fx-font-size: 12px;");
            items.getChildren().add(catKhusus);
        }

        Label total = new Label("Total: Rp " + String.format("%,.0f", pesananService.getGrandTotal(p)));
        total.setStyle("-fx-text-fill: #3a7d44; -fx-font-weight: bold; -fx-font-size: 13px;");

        HBox tombolArea = new HBox(10);
        tombolArea.setAlignment(Pos.CENTER_RIGHT);

        if (mode.equals("MASUK")) {
            Button btnTerima = buatTombol("✔ Terima", "#3a7d44");
            Button btnTolak  = buatTombol("✘ Tolak",  "#c62828");
            btnTerima.setOnAction(e -> {
                pesananService.updateStatus(p.getNomorPesanan(), StatusPesanan.DIPROSES);
                tampilkanKontenTab();
            });
            btnTolak.setOnAction(e -> {
                Alert alert = buatKonfirmasi("Batalkan pesanan #" + String.format("%03d", p.getNomorPesanan()) + "?");
                alert.showAndWait().ifPresent(res -> {
                    if (res == ButtonType.OK) {
                        pesananService.batalkanPesanan(p.getNomorPesanan());
                        tampilkanKontenTab();
                    }
                });
            });
            tombolArea.getChildren().addAll(btnTolak, btnTerima);
        } else if (mode.equals("DIPROSES")) {
            Button btnSiap = buatTombol("✅ Tandai Siap", "#3a7d44");
            btnSiap.setOnAction(e -> {
                pesananService.updateStatus(p.getNomorPesanan(), StatusPesanan.SIAP);
                tampilkanKontenTab();
            });
            tombolArea.getChildren().add(btnSiap);
        } else if (mode.equals("SIAP")) {
            Button btnSelesai = buatTombol("🎉 Diambil / Selesai", "#7b68ee");
            btnSelesai.setOnAction(e -> {
                pesananService.updateStatus(p.getNomorPesanan(), StatusPesanan.SELESAI);
                tampilkanKontenTab();
            });
            tombolArea.getChildren().add(btnSelesai);
        }

        card.getChildren().addAll(header, items, total, tombolArea);
        return card;
    }

    private VBox buatKartuPesananInfo(Pesanan p) {
        VBox card = new VBox(10);
        card.setPadding(new Insets(14, 18, 14, 18));
        card.setStyle(
                "-fx-background-color: #ffffff; -fx-background-radius: 10;" +
                        "-fx-border-color: #c8ddc8; -fx-border-radius: 10; -fx-border-width: 1;" +
                        "-fx-effect: dropshadow(gaussian,rgba(58,125,68,0.06),6,0,0,2);"
        );

        HBox header = new HBox(12);
        header.setAlignment(Pos.CENTER_LEFT);

        Label no = new Label("#" + String.format("%03d", p.getNomorPesanan()));
        no.setStyle("-fx-text-fill: #3a7d44; -fx-font-weight: bold; -fx-font-size: 16px;");

        VBox info = new VBox(2);
        Label pelanggan = new Label(p.getNamaPelanggan() + " • Meja " + p.getNomorMeja());
        pelanggan.setStyle("-fx-text-fill: #1b2e1c; -fx-font-size: 13px; -fx-font-weight: bold;");
        Label waktu = new Label(p.getWaktuPesanFormatted());
        waktu.setStyle("-fx-text-fill: #6b7c6b; -fx-font-size: 11px;");
        info.getChildren().addAll(pelanggan, waktu);

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Label statusBadge = buatStatusBadge(p.getStatus());
        Label totalLbl = new Label("Rp " + String.format("%,.0f", pesananService.getGrandTotal(p)));
        totalLbl.setStyle("-fx-text-fill: #3a7d44; -fx-font-weight: bold; -fx-font-size: 13px;");

        header.getChildren().addAll(no, info, spacer, totalLbl, statusBadge);
        card.getChildren().add(header);

        StringBuilder sb = new StringBuilder();
        for (OrderItem oi : p.getItems())
            sb.append(oi.getJumlah()).append("x ").append(oi.getMenuItem().getNama()).append("  ");
        Label itemList = new Label(sb.toString().trim());
        itemList.setStyle("-fx-text-fill: #6b7c6b; -fx-font-size: 12px;");
        card.getChildren().add(itemList);

        return card;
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

    private Label buatSectionLabel(String text) {
        Label l = new Label(text);
        l.setStyle("-fx-text-fill: #3a7d44; -fx-font-size: 14px; -fx-font-weight: bold; -fx-padding: 8 0 0 0;");
        return l;
    }

    private Label buatStatusBadge(StatusPesanan status) {
        Label l = new Label(status.getIcon() + " " + status.getLabel());
        String color = switch (status) {
            case MENUNGGU   -> "#e67e22";
            case DIPROSES   -> "#2980b9";
            case SIAP       -> "#3a7d44";
            case SELESAI    -> "#7b68ee";
            case DIBATALKAN -> "#c62828";
        };
        l.setStyle(
                "-fx-background-color: " + color + "18;" +
                        "-fx-text-fill: " + color + ";" +
                        "-fx-border-color: " + color + "44; -fx-border-radius: 6; -fx-border-width: 1;" +
                        "-fx-background-radius: 6; -fx-padding: 4 10 4 10;" +
                        "-fx-font-size: 12px; -fx-font-weight: bold;"
        );
        return l;
    }

    private Button buatTombol(String teks, String warna) {
        Button b = new Button(teks);
        b.setStyle(
                "-fx-background-color: " + warna + "; -fx-text-fill: white; -fx-font-weight: bold;" +
                        "-fx-background-radius: 8; -fx-padding: 8 18 8 18; -fx-cursor: hand; -fx-font-size: 13px;"
        );
        return b;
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

    private Alert buatKonfirmasi(String pesan) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Konfirmasi");
        alert.setHeaderText(null);
        alert.setContentText(pesan);
        return alert;
    }
}