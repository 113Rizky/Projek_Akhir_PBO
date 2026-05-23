package ui;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import model.*;
import model.MenuItem;
import service.MenuService;
import service.NotaService;
import service.PesananService;

import java.util.List;

// PALET: BG #f4f7f4 | CARD #fff | ACCENT #3a7d44 | ACCENT_LT #e8f5e9
//        TEXT #1b2e1c | TEXT_SUB #6b7c6b | BORDER #c8ddc8
public class PelangganUI {

    private Stage stage;
    private PesananService pesananService;
    private MenuService menuService;
    private NotaService notaService;
    private Runnable onKembali;

    private Pelanggan pelanggan;
    private String tabAktif = "MENU";
    private VBox kontenArea;

    public PelangganUI(Stage stage, Runnable onKembali) {
        this.stage = stage;
        this.onKembali = onKembali;
        this.pesananService = PesananService.getInstance();
        this.menuService    = MenuService.getInstance();
        this.notaService    = new NotaService(pesananService);
    }

    // ── LAYAR PILIHAN PELANGGAN
    public Scene buatScenePilihan() {
        VBox root = new VBox(0);
        root.setStyle("-fx-background-color: #f4f7f4;");
        root.setAlignment(Pos.CENTER);
        root.setMinHeight(600);

        VBox header = new VBox(8);
        header.setAlignment(Pos.CENTER);
        header.setPadding(new Insets(50, 0, 30, 0));
        Label icon = new Label("🍽");
        icon.setStyle("-fx-font-size: 60px;");
        Label title = new Label("SELF ORDER KIOSK");
        title.setStyle("-fx-font-size: 28px; -fx-font-weight: bold; -fx-text-fill: #3a7d44;");
        Label sub = new Label("Restoran Nusantara Digital");
        sub.setStyle("-fx-font-size: 14px; -fx-text-fill: #6b7c6b;");
        header.getChildren().addAll(icon, title, sub);

        VBox card = new VBox(16);
        card.setPadding(new Insets(36, 40, 36, 40));
        card.setMaxWidth(420);
        card.setAlignment(Pos.CENTER);
        card.setStyle(
                "-fx-background-color: #ffffff; -fx-background-radius: 16;" +
                        "-fx-border-color: #c8ddc8; -fx-border-radius: 16; -fx-border-width: 1;" +
                        "-fx-effect: dropshadow(gaussian, rgba(58,125,68,0.10), 18, 0, 0, 6);"
        );

        Label cardTitle = new Label("Apa yang ingin Anda lakukan?");
        cardTitle.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-text-fill: #1b2e1c;");

        Button btnBaru = new Button("🛒  Buat Pesanan Baru");
        btnBaru.setMaxWidth(Double.MAX_VALUE);
        btnBaru.setStyle(
                "-fx-background-color: #3a7d44; -fx-text-fill: white;" +
                        "-fx-font-weight: bold; -fx-font-size: 14px;" +
                        "-fx-background-radius: 8; -fx-padding: 14 0 14 0; -fx-cursor: hand;"
        );
        btnBaru.setOnAction(e -> stage.setScene(buatSceneSambutan()));

        Button btnLihat = new Button("🔍  Lihat Status Pesanan");
        btnLihat.setMaxWidth(Double.MAX_VALUE);
        btnLihat.setStyle(
                "-fx-background-color: #e8f5e9; -fx-text-fill: #3a7d44;" +
                        "-fx-font-weight: bold; -fx-font-size: 14px;" +
                        "-fx-background-radius: 8; -fx-padding: 14 0 14 0; -fx-cursor: hand;" +
                        "-fx-border-color: #c8ddc8; -fx-border-radius: 8; -fx-border-width: 1;"
        );
        btnLihat.setOnAction(e -> stage.setScene(buatSceneLihatPesanan()));

        card.getChildren().addAll(cardTitle, btnBaru, btnLihat);

        Button btnKembali = new Button("← Kembali ke Halaman Awal");
        btnKembali.setStyle(
                "-fx-background-color: transparent; -fx-text-fill: #6b7c6b;" +
                        "-fx-font-size: 12px; -fx-cursor: hand; -fx-underline: true;" +
                        "-fx-border-color: transparent;"
        );
        btnKembali.setOnMouseEntered(e -> btnKembali.setStyle(
                "-fx-background-color: transparent; -fx-text-fill: #3a7d44;" +
                        "-fx-font-size: 12px; -fx-cursor: hand; -fx-underline: true;" +
                        "-fx-border-color: transparent;"
        ));
        btnKembali.setOnMouseExited(e -> btnKembali.setStyle(
                "-fx-background-color: transparent; -fx-text-fill: #6b7c6b;" +
                        "-fx-font-size: 12px; -fx-cursor: hand; -fx-underline: true;" +
                        "-fx-border-color: transparent;"
        ));
        btnKembali.setOnAction(e -> onKembali.run());
        VBox.setMargin(btnKembali, new Insets(10, 0, 0, 0));

        root.getChildren().addAll(header, card, btnKembali);
        return new Scene(root, 520, 500);
    }

    // ── LAYAR LIHAT PESANAN
    public Scene buatSceneLihatPesanan() {
        VBox root = new VBox(0);
        root.setStyle("-fx-background-color: #f4f7f4;");
        root.setAlignment(Pos.CENTER);
        root.setMinHeight(600);

        VBox header = new VBox(8);
        header.setAlignment(Pos.CENTER);
        header.setPadding(new Insets(40, 0, 24, 0));
        Label icon = new Label("🔍");
        icon.setStyle("-fx-font-size: 48px;");
        Label title = new Label("Cek Status Pesanan");
        title.setStyle("-fx-font-size: 22px; -fx-font-weight: bold; -fx-text-fill: #3a7d44;");
        header.getChildren().addAll(icon, title);

        VBox card = new VBox(14);
        card.setPadding(new Insets(28, 36, 28, 36));
        card.setMaxWidth(440);
        card.setStyle(
                "-fx-background-color: #ffffff; -fx-background-radius: 16;" +
                        "-fx-border-color: #c8ddc8; -fx-border-radius: 16; -fx-border-width: 1;" +
                        "-fx-effect: dropshadow(gaussian, rgba(58,125,68,0.10), 18, 0, 0, 6);"
        );

        Label lbl = new Label("Nomor Pesanan");
        lbl.setStyle("-fx-text-fill: #6b7c6b; -fx-font-size: 13px;");

        HBox inputRow = new HBox(8);
        inputRow.setAlignment(Pos.CENTER_LEFT);
        TextField tfNomor = new TextField();
        tfNomor.setPromptText("Contoh: 1");
        styleInput(tfNomor);
        HBox.setHgrow(tfNomor, Priority.ALWAYS);

        Button btnCek = new Button("Cek");
        btnCek.setStyle(
                "-fx-background-color: #3a7d44; -fx-text-fill: white;" +
                        "-fx-font-weight: bold; -fx-background-radius: 8;" +
                        "-fx-padding: 10 20 10 20; -fx-cursor: hand; -fx-font-size: 13px;"
        );
        inputRow.getChildren().addAll(tfNomor, btnCek);

        VBox hasilBox = new VBox(8);

        btnCek.setOnAction(e -> {
            hasilBox.getChildren().clear();
            String input = tfNomor.getText().trim();
            if (input.isEmpty()) {
                Label err = new Label("⚠ Masukkan nomor pesanan!");
                err.setStyle("-fx-text-fill: #c62828; -fx-font-size: 12px;");
                hasilBox.getChildren().add(err);
                return;
            }
            try {
                int nomor = Integer.parseInt(input);
                Pesanan p = pesananService.cariPesananByNomor(nomor);
                if (p == null) {
                    Label notFound = new Label("✘ Pesanan #" + String.format("%03d", nomor) + " tidak ditemukan.");
                    notFound.setStyle("-fx-text-fill: #c62828; -fx-font-size: 12px;");
                    hasilBox.getChildren().add(notFound);
                } else {
                    hasilBox.getChildren().add(buatInfoStatusPesanan(p));
                }
            } catch (NumberFormatException ex) {
                Label err = new Label("⚠ Nomor pesanan harus berupa angka!");
                err.setStyle("-fx-text-fill: #c62828; -fx-font-size: 12px;");
                hasilBox.getChildren().add(err);
            }
        });
        tfNomor.setOnAction(e -> btnCek.fire());

        card.getChildren().addAll(lbl, inputRow, hasilBox);

        Button btnKembali = new Button("← Kembali");
        btnKembali.setStyle(
                "-fx-background-color: transparent; -fx-text-fill: #6b7c6b;" +
                        "-fx-font-size: 12px; -fx-cursor: hand; -fx-underline: true;" +
                        "-fx-border-color: transparent;"
        );
        btnKembali.setOnMouseEntered(e -> btnKembali.setStyle(
                "-fx-background-color: transparent; -fx-text-fill: #3a7d44;" +
                        "-fx-font-size: 12px; -fx-cursor: hand; -fx-underline: true;" +
                        "-fx-border-color: transparent;"
        ));
        btnKembali.setOnMouseExited(e -> btnKembali.setStyle(
                "-fx-background-color: transparent; -fx-text-fill: #6b7c6b;" +
                        "-fx-font-size: 12px; -fx-cursor: hand; -fx-underline: true;" +
                        "-fx-border-color: transparent;"
        ));
        btnKembali.setOnAction(e -> stage.setScene(buatScenePilihan()));
        VBox.setMargin(btnKembali, new Insets(10, 0, 0, 0));

        root.getChildren().addAll(header, card, btnKembali);
        return new Scene(root, 520, 560);
    }

    // ── LAYAR SAMBUTAN (Form nama & meja)
    public Scene buatSceneSambutan() {
        VBox root = new VBox(0);
        root.setStyle("-fx-background-color: #f4f7f4;");
        root.setAlignment(Pos.CENTER);
        root.setMinHeight(600);

        VBox header = new VBox(8);
        header.setAlignment(Pos.CENTER);
        header.setPadding(new Insets(50, 0, 30, 0));
        Label icon = new Label("🍽");
        icon.setStyle("-fx-font-size: 60px;");
        Label title = new Label("SELF ORDER KIOSK");
        title.setStyle("-fx-font-size: 28px; -fx-font-weight: bold; -fx-text-fill: #3a7d44;");
        Label sub = new Label("Restoran Nusantara Digital");
        sub.setStyle("-fx-font-size: 14px; -fx-text-fill: #6b7c6b;");
        header.getChildren().addAll(icon, title, sub);

        VBox card = new VBox(16);
        card.setPadding(new Insets(36, 40, 36, 40));
        card.setMaxWidth(420);
        card.setStyle(
                "-fx-background-color: #ffffff; -fx-background-radius: 16;" +
                        "-fx-border-color: #c8ddc8; -fx-border-radius: 16; -fx-border-width: 1;" +
                        "-fx-effect: dropshadow(gaussian, rgba(58,125,68,0.10), 18, 0, 0, 6);"
        );

        Label cardTitle = new Label("Selamat Datang! 👋");
        cardTitle.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #1b2e1c;");
        Label cardSub = new Label("Silakan isi data untuk memulai pemesanan");
        cardSub.setStyle("-fx-text-fill: #6b7c6b; -fx-font-size: 13px;");

        Label lblNama = new Label("Nama Anda");
        lblNama.setStyle("-fx-text-fill: #6b7c6b; -fx-font-size: 13px;");
        TextField tfNama = new TextField();
        tfNama.setPromptText("Masukkan nama lengkap...");
        styleInput(tfNama);

        Label lblMeja = new Label("Nomor Meja");
        lblMeja.setStyle("-fx-text-fill: #6b7c6b; -fx-font-size: 13px;");
        TextField tfMeja = new TextField();
        tfMeja.setPromptText("Contoh: 1, 2, 3...");
        styleInput(tfMeja);
        // Hanya boleh angka, maksimal 2 digit
        tfMeja.textProperty().addListener((obs, oldVal, newVal) -> {
            if (!newVal.matches("\\d*") || newVal.length() > 2) {
                tfMeja.setText(oldVal);
            }
        });

        Label lblError = new Label("");
        lblError.setStyle("-fx-text-fill: #c62828; -fx-font-size: 12px;");

        Button btnMulai = new Button("🛒  Mulai Pesan");
        btnMulai.setMaxWidth(Double.MAX_VALUE);
        btnMulai.setStyle(
                "-fx-background-color: #3a7d44; -fx-text-fill: white;" +
                        "-fx-font-weight: bold; -fx-font-size: 14px;" +
                        "-fx-background-radius: 8; -fx-padding: 13 0 13 0; -fx-cursor: hand;"
        );

        btnMulai.setOnAction(e -> {
            String nama = tfNama.getText().trim();
            String meja = tfMeja.getText().trim();
            if (nama.isEmpty() || meja.isEmpty()) {
                lblError.setText("⚠ Nama dan nomor meja tidak boleh kosong!");
                return;
            }
            pelanggan = new Pelanggan(nama, meja);
            stage.setScene(buatScenePesan());
        });
        tfMeja.setOnAction(e -> btnMulai.fire());

        Button btnKembali = new Button("← Kembali");
        btnKembali.setStyle(
                "-fx-background-color: transparent; -fx-text-fill: #6b7c6b;" +
                        "-fx-font-size: 12px; -fx-cursor: hand; -fx-underline: true;" +
                        "-fx-border-color: transparent;"
        );
        btnKembali.setOnMouseEntered(e -> btnKembali.setStyle(
                "-fx-background-color: transparent; -fx-text-fill: #3a7d44;" +
                        "-fx-font-size: 12px; -fx-cursor: hand; -fx-underline: true;" +
                        "-fx-border-color: transparent;"
        ));
        btnKembali.setOnMouseExited(e -> btnKembali.setStyle(
                "-fx-background-color: transparent; -fx-text-fill: #6b7c6b;" +
                        "-fx-font-size: 12px; -fx-cursor: hand; -fx-underline: true;" +
                        "-fx-border-color: transparent;"
        ));
        // Kembali ke layar pilihan, bukan halaman awal
        btnKembali.setOnAction(e -> stage.setScene(buatScenePilihan()));
        VBox.setMargin(btnKembali, new Insets(10, 0, 0, 0));

        card.getChildren().addAll(cardTitle, cardSub, lblNama, tfNama, lblMeja, tfMeja, lblError, btnMulai);
        root.getChildren().addAll(header, card, btnKembali);
        return new Scene(root, 520, 700);
    }

    // ── LAYAR PESAN UTAMA
    public Scene buatScenePesan() {
        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: #f4f7f4;");

        root.setTop(buatTopBar());
        root.setLeft(buatPanelMenu());

        kontenArea = new VBox(12);
        kontenArea.setPadding(new Insets(20));
        kontenArea.setStyle("-fx-background-color: #f4f7f4;");

        ScrollPane scrollMenu = new ScrollPane(kontenArea);
        scrollMenu.setFitToWidth(true);
        scrollMenu.setStyle("-fx-background: #f4f7f4; -fx-background-color: #f4f7f4; -fx-border-color: transparent;");
        root.setCenter(scrollMenu);

        root.setRight(buatPanelKeranjang());
        tampilkanMenuKategori("Semua");

        return new Scene(root, 1100, 700);
    }

    // ── TOP BAR
    private HBox buatTopBar() {
        HBox bar = new HBox(16);
        bar.setPadding(new Insets(14, 20, 14, 20));
        bar.setAlignment(Pos.CENTER_LEFT);
        bar.setStyle("-fx-background-color: #3a7d44;");

        Label icon = new Label("🍽");
        icon.setStyle("-fx-font-size: 22px;");
        Label title = new Label("Self Order Kiosk");
        title.setStyle("-fx-text-fill: #ffffff; -fx-font-weight: bold; -fx-font-size: 16px;");

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Label info = new Label("👤 " + pelanggan.getNama() + "  •  🪑 Meja " + pelanggan.getNomorMeja());
        info.setStyle("-fx-text-fill: #d4edda; -fx-font-size: 13px;");

        Button btnKembali = new Button("← Keluar");
        btnKembali.setStyle(
                "-fx-background-color: rgba(255,255,255,0.15); -fx-text-fill: #ffffff;" +
                        "-fx-font-size: 12px; -fx-cursor: hand; -fx-background-radius: 6;" +
                        "-fx-padding: 6 12 6 12; -fx-border-color: rgba(255,255,255,0.3);" +
                        "-fx-border-radius: 6; -fx-border-width: 1;"
        );
        btnKembali.setOnMouseEntered(e -> btnKembali.setStyle(
                "-fx-background-color: rgba(255,255,255,0.25); -fx-text-fill: #ffffff;" +
                        "-fx-font-size: 12px; -fx-cursor: hand; -fx-background-radius: 6;" +
                        "-fx-padding: 6 12 6 12; -fx-border-color: rgba(255,255,255,0.5);" +
                        "-fx-border-radius: 6; -fx-border-width: 1;"
        ));
        btnKembali.setOnMouseExited(e -> btnKembali.setStyle(
                "-fx-background-color: rgba(255,255,255,0.15); -fx-text-fill: #ffffff;" +
                        "-fx-font-size: 12px; -fx-cursor: hand; -fx-background-radius: 6;" +
                        "-fx-padding: 6 12 6 12; -fx-border-color: rgba(255,255,255,0.3);" +
                        "-fx-border-radius: 6; -fx-border-width: 1;"
        ));
        btnKembali.setOnAction(e -> stage.setScene(buatScenePilihan()));

        bar.getChildren().addAll(icon, title, spacer, info, btnKembali);
        return bar;
    }

    // ── PANEL KATEGORI (KIRI)
    private VBox buatPanelMenu() {
        VBox panel = new VBox(4);
        panel.setPrefWidth(160);
        panel.setPadding(new Insets(16, 8, 16, 8));
        panel.setStyle("-fx-background-color: #ffffff; -fx-border-color: #c8ddc8; -fx-border-width: 0 1 0 0;");

        Label title = new Label("Kategori");
        title.setStyle("-fx-text-fill: #3a7d44; -fx-font-weight: bold; -fx-font-size: 13px; -fx-padding: 0 0 8 6;");
        panel.getChildren().add(title);

        String[] kategoriList = {"Semua", "Makanan", "Minuman", "Snack"};
        String styleNormal = "-fx-background-color: transparent; -fx-text-fill: #6b7c6b;" +
                "-fx-background-radius: 8; -fx-padding: 9 14 9 14;" +
                "-fx-cursor: hand; -fx-font-size: 13px; -fx-alignment: center-left;";
        String styleAktif = "-fx-background-color: #e8f5e9; -fx-text-fill: #3a7d44;" +
                "-fx-background-radius: 8; -fx-padding: 9 14 9 14;" +
                "-fx-cursor: hand; -fx-font-size: 13px; -fx-font-weight: bold; -fx-alignment: center-left;";

        for (String kat : kategoriList) {
            Button btn = new Button(kat);
            btn.setMaxWidth(Double.MAX_VALUE);
            btn.setStyle(styleNormal);
            btn.setOnAction(e -> {
                panel.getChildren().stream()
                        .filter(n -> n instanceof Button)
                        .forEach(n -> ((Button) n).setStyle(styleNormal));
                btn.setStyle(styleAktif);
                tampilkanMenuKategori(kat);
            });
            panel.getChildren().add(btn);
        }

        return panel;
    }

    // ── TAMPILKAN MENU
    private void tampilkanMenuKategori(String kategori) {
        kontenArea.getChildren().clear();

        Label hdr = new Label(kategori.equals("Semua") ? "🍽 Semua Menu" : "  " + kategori);
        hdr.setStyle("-fx-text-fill: #1b2e1c; -fx-font-size: 18px; -fx-font-weight: bold;");
        kontenArea.getChildren().add(hdr);

        List<MenuItem> list = kategori.equals("Semua")
                ? menuService.getAllMenu()
                : menuService.getMenuByKategori(kategori);

        if (list.isEmpty()) {
            Label empty = new Label("Tidak ada menu tersedia");
            empty.setStyle("-fx-text-fill: #a0b4a0; -fx-font-size: 14px; -fx-padding: 30 0 0 0;");
            kontenArea.getChildren().add(empty);
            return;
        }

        GridPane grid = new GridPane();
        grid.setHgap(12);
        grid.setVgap(12);

        int col = 0, row = 0;
        for (MenuItem item : list) {
            grid.add(buatKartuMenu(item), col, row);
            col++;
            if (col == 3) { col = 0; row++; }
        }
        kontenArea.getChildren().add(grid);
    }

    // ── KARTU MENU
    private VBox buatKartuMenu(MenuItem item) {
        VBox card = new VBox(10);
        card.setPrefWidth(220);
        card.setPadding(new Insets(16));
        card.setStyle(
                "-fx-background-color: #ffffff; -fx-background-radius: 12;" +
                        "-fx-border-color: #c8ddc8; -fx-border-radius: 12; -fx-border-width: 1;" +
                        "-fx-effect: dropshadow(gaussian,rgba(58,125,68,0.08),8,0,0,2);" +
                        (item.isTersedia() ? "" : "-fx-opacity: 0.55;")
        );

        Label nama = new Label(item.getNama());
        nama.setStyle("-fx-text-fill: #1b2e1c; -fx-font-weight: bold; -fx-font-size: 14px;");
        nama.setWrapText(true);

        Label kat = new Label(item.getKategori());
        kat.setStyle("-fx-background-color: #e8f5e9; -fx-text-fill: #3a7d44;" +
                "-fx-background-radius: 4; -fx-padding: 2 8 2 8; -fx-font-size: 11px;");

        Label desk = new Label(item.getDeskripsi());
        desk.setStyle("-fx-text-fill: #8a9e8a; -fx-font-size: 11.5px;");
        desk.setWrapText(true);

        Region spacer = new Region();
        VBox.setVgrow(spacer, Priority.ALWAYS);

        Label harga = new Label("Rp " + String.format("%,.0f", item.getHarga()));
        harga.setStyle("-fx-text-fill: #3a7d44; -fx-font-weight: bold; -fx-font-size: 15px;");

        if (!item.isTersedia()) {
            Label habis = new Label("❌ Tidak Tersedia");
            habis.setStyle("-fx-text-fill: #c62828; -fx-font-size: 12px;");
            card.getChildren().addAll(nama, kat, desk, spacer, harga, habis);
            return card;
        }

        HBox kontrolQty = new HBox(6);
        kontrolQty.setAlignment(Pos.CENTER_LEFT);

        Button btnMinus = buatTombolQty("-");
        Label lblQty = new Label("1");
        lblQty.setStyle("-fx-text-fill: #1b2e1c; -fx-font-weight: bold; -fx-font-size: 14px; -fx-min-width: 26; -fx-alignment: center;");
        Button btnPlus = buatTombolQty("+");

        final int[] qty = {1};
        btnMinus.setOnAction(e -> {
            if (qty[0] > 1) { qty[0]--; lblQty.setText(String.valueOf(qty[0])); }
        });
        btnPlus.setOnAction(e -> {
            qty[0]++;
            lblQty.setText(String.valueOf(qty[0]));
        });

        kontrolQty.getChildren().addAll(btnMinus, lblQty, btnPlus);

        Button btnTambah = new Button("Tambah");
        btnTambah.setStyle(
                "-fx-background-color: #3a7d44; -fx-text-fill: white;" +
                        "-fx-font-weight: bold; -fx-background-radius: 7;" +
                        "-fx-padding: 6 14 6 14; -fx-cursor: hand; -fx-font-size: 12px;"
        );
        btnTambah.setOnAction(e -> {
            OrderItem oi = new OrderItem(item, qty[0]);
            pesananService.tambahItem(pelanggan.getPesananAktif(), oi);
            qty[0] = 1;
            lblQty.setText("1");
            refreshKeranjang();
        });

        HBox bawah = new HBox(8);
        bawah.setAlignment(Pos.CENTER_LEFT);
        bawah.getChildren().addAll(kontrolQty, btnTambah);

        card.getChildren().addAll(nama, kat, desk, spacer, harga, bawah);
        return card;
    }

    // ── PANEL KERANJANG (KANAN)
    private VBox panelKeranjang;

    private VBox buatPanelKeranjang() {
        panelKeranjang = new VBox(0);
        panelKeranjang.setPrefWidth(280);
        panelKeranjang.setStyle("-fx-background-color: #ffffff; -fx-border-color: #c8ddc8; -fx-border-width: 0 0 0 1;");
        refreshKeranjang();
        return panelKeranjang;
    }

    private void refreshKeranjang() {
        panelKeranjang.getChildren().clear();

        // Header keranjang
        HBox hdr = new HBox(8);
        hdr.setPadding(new Insets(16, 16, 14, 16));
        hdr.setAlignment(Pos.CENTER_LEFT);
        hdr.setStyle("-fx-background-color: #e8f5e9; -fx-border-color: #c8ddc8; -fx-border-width: 0 0 1 0;");
        Label icon = new Label("🛒");
        icon.setStyle("-fx-font-size: 18px;");
        Label title = new Label("Keranjang");
        title.setStyle("-fx-text-fill: #1b2e1c; -fx-font-weight: bold; -fx-font-size: 15px;");
        int jumlahItem = pelanggan.getPesananAktif().getItems().size();
        Label badge = new Label(String.valueOf(jumlahItem));
        badge.setStyle("-fx-background-color: #3a7d44; -fx-text-fill: white; -fx-background-radius: 10; -fx-padding: 1 7 1 7; -fx-font-size: 11px;");
        badge.setVisible(jumlahItem > 0);
        hdr.getChildren().addAll(icon, title, badge);
        panelKeranjang.getChildren().add(hdr);

        // Daftar item
        ScrollPane scroll = new ScrollPane();
        scroll.setFitToWidth(true);
        scroll.setPrefHeight(350);
        scroll.setStyle("-fx-background: #ffffff; -fx-background-color: #ffffff; -fx-border-color: transparent;");

        VBox itemList = new VBox(4);
        itemList.setPadding(new Insets(10));

        Pesanan pesanan = pelanggan.getPesananAktif();
        List<OrderItem> items = pesanan.getItems();

        if (items.isEmpty()) {
            VBox empty = new VBox(8);
            empty.setAlignment(Pos.CENTER);
            empty.setPadding(new Insets(30));
            Label emj = new Label("🛒");
            emj.setStyle("-fx-font-size: 36px;");
            Label lbl = new Label("Keranjang kosong");
            lbl.setStyle("-fx-text-fill: #a0b4a0; -fx-font-size: 13px;");
            empty.getChildren().addAll(emj, lbl);
            itemList.getChildren().add(empty);
        } else {
            for (int i = 0; i < items.size(); i++) {
                final int idx = i;
                OrderItem oi = items.get(i);

                HBox row = new HBox(8);
                row.setPadding(new Insets(8, 6, 8, 6));
                row.setAlignment(Pos.CENTER_LEFT);
                row.setStyle("-fx-background-color: #f4f7f4; -fx-background-radius: 8;" +
                        "-fx-border-color: #c8ddc8; -fx-border-radius: 8; -fx-border-width: 1;");

                VBox info = new VBox(2);
                HBox.setHgrow(info, Priority.ALWAYS);
                Label namamenu = new Label(oi.getMenuItem().getNama());
                namamenu.setStyle("-fx-text-fill: #1b2e1c; -fx-font-size: 12px; -fx-font-weight: bold;");
                namamenu.setWrapText(true);
                Label subLbl = new Label(oi.getJumlah() + "x  Rp " + String.format("%,.0f", pesananService.getSubtotalItem(oi)));
                subLbl.setStyle("-fx-text-fill: #3a7d44; -fx-font-size: 11.5px;");
                info.getChildren().addAll(namamenu, subLbl);

                Button btnDel = new Button("✕");
                btnDel.setStyle(
                        "-fx-background-color: #fdecea; -fx-text-fill: #c62828;" +
                                "-fx-background-radius: 5; -fx-cursor: hand; -fx-padding: 2 6 2 6;"
                );
                btnDel.setOnAction(e -> {
                    pesananService.hapusItem(pesanan, idx);
                    refreshKeranjang();
                });

                row.getChildren().addAll(info, btnDel);
                itemList.getChildren().add(row);
            }
        }
        scroll.setContent(itemList);
        panelKeranjang.getChildren().add(scroll);

        VBox ringkasan = new VBox(6);
        ringkasan.setPadding(new Insets(14, 16, 8, 16));
        ringkasan.setStyle("-fx-background-color: #f4f7f4; -fx-border-color: #c8ddc8; -fx-border-width: 1 0 0 0;");

        double subtotal   = pesananService.getTotalHarga(pesanan);
        double pajak      = pesananService.getPajak(pesanan);
        double grandTotal = pesananService.getGrandTotal(pesanan);

        for (String[] r : new String[][]{
                {"Subtotal",    "Rp " + String.format("%,.0f", subtotal)},
                {"Pajak (10%)", "Rp " + String.format("%,.0f", pajak)},
        }) {
            HBox row = new HBox();
            row.setAlignment(Pos.CENTER_LEFT);
            Label k = new Label(r[0]);
            k.setStyle("-fx-text-fill: #6b7c6b; -fx-font-size: 12px;");
            Region sp = new Region();
            HBox.setHgrow(sp, Priority.ALWAYS);
            Label v = new Label(r[1]);
            v.setStyle("-fx-text-fill: #1b2e1c; -fx-font-size: 12px;");
            row.getChildren().addAll(k, sp, v);
            ringkasan.getChildren().add(row);
        }

        Separator sep = new Separator();
        sep.setStyle("-fx-background-color: #c8ddc8;");

        HBox rowTotal = new HBox();
        rowTotal.setAlignment(Pos.CENTER_LEFT);
        Label kTotal = new Label("TOTAL");
        kTotal.setStyle("-fx-text-fill: #1b2e1c; -fx-font-weight: bold; -fx-font-size: 14px;");
        Region sp2 = new Region();
        HBox.setHgrow(sp2, Priority.ALWAYS);
        Label vTotal = new Label("Rp " + String.format("%,.0f", grandTotal));
        vTotal.setStyle("-fx-text-fill: #3a7d44; -fx-font-weight: bold; -fx-font-size: 15px;");
        rowTotal.getChildren().addAll(kTotal, sp2, vTotal);

        ringkasan.getChildren().addAll(sep, rowTotal);
        panelKeranjang.getChildren().add(ringkasan);

        // Catatan & tombol order
        VBox bawah = new VBox(8);
        bawah.setPadding(new Insets(10, 12, 16, 12));
        bawah.setStyle("-fx-background-color: #f4f7f4;");

        TextField tfCatatan = new TextField(pesanan.getCatatanKhusus());
        tfCatatan.setPromptText("Catatan khusus (opsional)...");
        tfCatatan.setStyle(
                "-fx-background-color: #ffffff; -fx-text-fill: #1b2e1c;" +
                        "-fx-prompt-text-fill: #a0b4a0; -fx-background-radius: 7;" +
                        "-fx-padding: 8 10 8 10; -fx-font-size: 12px; -fx-border-color: #c8ddc8;" +
                        "-fx-border-radius: 7; -fx-border-width: 1;"
        );
        tfCatatan.textProperty().addListener((o, ov, nv) -> pesanan.setCatatanKhusus(nv));

        Button btnOrder = new Button("🛒  Konfirmasi Pesanan");
        btnOrder.setMaxWidth(Double.MAX_VALUE);
        btnOrder.setDisable(items.isEmpty());
        btnOrder.setStyle(
                "-fx-background-color: " + (items.isEmpty() ? "#c8ddc8" : "#3a7d44") + ";" +
                        "-fx-text-fill: " + (items.isEmpty() ? "#6b7c6b" : "white") + ";" +
                        "-fx-font-weight: bold; -fx-font-size: 13px;" +
                        "-fx-background-radius: 8; -fx-padding: 11; -fx-cursor: hand;"
        );
        btnOrder.setOnAction(e -> konfirmasiPesanan());

        bawah.getChildren().addAll(tfCatatan, btnOrder);
        panelKeranjang.getChildren().add(bawah);
    }

    // ── KONFIRMASI PESANAN
    private void konfirmasiPesanan() {
        Pesanan pesanan = pelanggan.getPesananAktif();
        if (pesanan.getItems().isEmpty()) return;

        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Konfirmasi Pesanan");
        alert.setHeaderText("Konfirmasi Pesanan #" + String.format("%03d", pesanan.getNomorPesanan()));

        StringBuilder sb = new StringBuilder();
        sb.append("Pelanggan : ").append(pesanan.getNamaPelanggan()).append("\n");
        sb.append("Meja      : ").append(pesanan.getNomorMeja()).append("\n\n");
        for (OrderItem oi : pesanan.getItems()) {
            sb.append("• ").append(oi.getMenuItem().getNama())
                    .append(" x").append(oi.getJumlah())
                    .append("  Rp ").append(String.format("%,.0f", pesananService.getSubtotalItem(oi)))
                    .append("\n");
        }
        sb.append("\nTotal Bayar : Rp ").append(String.format("%,.0f", pesananService.getGrandTotal(pesanan)));
        alert.setContentText(sb.toString());

        alert.showAndWait().ifPresent(res -> {
            if (res == ButtonType.OK) {
                boolean ok = pesananService.simpanPesanan(pesanan);
                if (ok) tampilkanSukses(pesanan);
            }
        });
    }

    private void tampilkanSukses(Pesanan pesanan) {
        VBox root = new VBox(16);
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-background-color: #f4f7f4;");
        root.setPadding(new Insets(40, 60, 40, 60));

        Label icon = new Label("🎉");
        icon.setStyle("-fx-font-size: 64px;");

        Label title = new Label("Pesanan Berhasil Dikirim!");
        title.setStyle("-fx-text-fill: #3a7d44; -fx-font-size: 24px; -fx-font-weight: bold;");

        Label no = new Label("No. Pesanan: #" + String.format("%03d", pesanan.getNomorPesanan()));
        no.setStyle("-fx-text-fill: #1b2e1c; -fx-font-size: 16px;");

        Label info = new Label("Silakan tunggu, pesanan Anda sedang diproses oleh dapur.");
        info.setStyle("-fx-text-fill: #6b7c6b; -fx-font-size: 13px;");
        info.setWrapText(true);
        info.setTextAlignment(javafx.scene.text.TextAlignment.CENTER);

        // ── Panel Cek Status Pesanan
        VBox panelStatus = new VBox(12);
        panelStatus.setPadding(new Insets(20));
        panelStatus.setMaxWidth(440);
        panelStatus.setStyle(
                "-fx-background-color: #ffffff; -fx-background-radius: 14;" +
                        "-fx-border-color: #c8ddc8; -fx-border-radius: 14; -fx-border-width: 1;" +
                        "-fx-effect: dropshadow(gaussian, rgba(58,125,68,0.10), 12, 0, 0, 4);"
        );

        Label statusTitle = new Label("🔍 Cek Status Pesanan");
        statusTitle.setStyle("-fx-text-fill: #1b2e1c; -fx-font-weight: bold; -fx-font-size: 15px;");

        Label statusSub = new Label("Masukkan nomor pesanan untuk melihat statusnya");
        statusSub.setStyle("-fx-text-fill: #6b7c6b; -fx-font-size: 12px;");

        HBox inputArea = new HBox(8);
        inputArea.setAlignment(Pos.CENTER_LEFT);

        TextField tfNomor = new TextField();
        tfNomor.setPromptText("Contoh: 1");
        tfNomor.setText(String.valueOf(pesanan.getNomorPesanan()));
        tfNomor.setStyle(
                "-fx-background-color: #f4f7f4; -fx-text-fill: #1b2e1c;" +
                        "-fx-prompt-text-fill: #a0b4a0; -fx-background-radius: 8;" +
                        "-fx-padding: 9 12 9 12; -fx-font-size: 13px;" +
                        "-fx-border-color: #c8ddc8; -fx-border-radius: 8; -fx-border-width: 1;"
        );
        HBox.setHgrow(tfNomor, Priority.ALWAYS);

        Button btnCek = new Button("Cek Status");
        btnCek.setStyle(
                "-fx-background-color: #3a7d44; -fx-text-fill: white;" +
                        "-fx-font-weight: bold; -fx-background-radius: 8;" +
                        "-fx-padding: 9 18 9 18; -fx-cursor: hand; -fx-font-size: 13px;"
        );
        inputArea.getChildren().addAll(tfNomor, btnCek);

        VBox hasilStatus = new VBox(8);
        hasilStatus.setPadding(new Insets(0));

        VBox lblHasil = buatInfoStatusPesanan(pesanan);
        hasilStatus.getChildren().add(lblHasil);

        btnCek.setOnAction(e -> {
            hasilStatus.getChildren().clear();
            String input = tfNomor.getText().trim();
            if (input.isEmpty()) {
                Label err = new Label("⚠ Masukkan nomor pesanan!");
                err.setStyle("-fx-text-fill: #c62828; -fx-font-size: 12px;");
                hasilStatus.getChildren().add(err);
                return;
            }
            try {
                int nomor = Integer.parseInt(input);
                Pesanan p = pesananService.cariPesananByNomor(nomor);
                if (p == null) {
                    Label notFound = new Label("✘ Pesanan #" + String.format("%03d", nomor) + " tidak ditemukan.");
                    notFound.setStyle("-fx-text-fill: #c62828; -fx-font-size: 12px;");
                    hasilStatus.getChildren().add(notFound);
                } else {
                    hasilStatus.getChildren().add(buatInfoStatusPesanan(p));
                }
            } catch (NumberFormatException ex) {
                Label err = new Label("⚠ Nomor pesanan harus berupa angka!");
                err.setStyle("-fx-text-fill: #c62828; -fx-font-size: 12px;");
                hasilStatus.getChildren().add(err);
            }
        });
        tfNomor.setOnAction(e -> btnCek.fire());

        panelStatus.getChildren().addAll(statusTitle, statusSub, inputArea, hasilStatus);

        // ── Tombol Aksi
        HBox tombolArea = new HBox(12);
        tombolArea.setAlignment(Pos.CENTER);

        Button btnBaru = new Button("🛒  Pesan Lagi");
        btnBaru.setStyle(
                "-fx-background-color: #3a7d44; -fx-text-fill: white;" +
                        "-fx-font-weight: bold; -fx-background-radius: 8;" +
                        "-fx-padding: 11 28 11 28; -fx-cursor: hand; -fx-font-size: 14px;"
        );
        btnBaru.setOnAction(e -> stage.setScene(buatScenePilihan()));

        Button btnAwal = new Button("🏠  Halaman Awal");
        btnAwal.setStyle(
                "-fx-background-color: #e8f5e9; -fx-text-fill: #3a7d44;" +
                        "-fx-font-weight: bold; -fx-background-radius: 8;" +
                        "-fx-padding: 11 28 11 28; -fx-cursor: hand; -fx-font-size: 14px;" +
                        "-fx-border-color: #c8ddc8; -fx-border-radius: 8; -fx-border-width: 1;"
        );
        btnAwal.setOnAction(e -> onKembali.run());

        tombolArea.getChildren().addAll(btnBaru, btnAwal);

        root.getChildren().addAll(icon, title, no, info, panelStatus, tombolArea);
        stage.setScene(new Scene(root, 560, 620));
    }

    private VBox buatInfoStatusPesanan(Pesanan p) {
        VBox box = new VBox(8);
        box.setPadding(new Insets(12));
        box.setStyle(
                "-fx-background-color: #e8f5e9; -fx-background-radius: 10;" +
                        "-fx-border-color: #c8ddc8; -fx-border-radius: 10; -fx-border-width: 1;"
        );

        HBox topRow = new HBox(10);
        topRow.setAlignment(Pos.CENTER_LEFT);
        Label noPesanan = new Label("#" + String.format("%03d", p.getNomorPesanan()));
        noPesanan.setStyle("-fx-text-fill: #3a7d44; -fx-font-weight: bold; -fx-font-size: 16px;");

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        String statusColor = switch (p.getStatus()) {
            case MENUNGGU   -> "#e67e22";
            case DIPROSES   -> "#2980b9";
            case SIAP       -> "#3a7d44";
            case SELESAI    -> "#7b68ee";
            case DIBATALKAN -> "#c62828";
        };
        Label statusBadge = new Label(p.getStatus().getIcon() + " " + p.getStatus().getLabel());
        statusBadge.setStyle(
                "-fx-background-color: " + statusColor + "18;" +
                        "-fx-text-fill: " + statusColor + ";" +
                        "-fx-border-color: " + statusColor + "44; -fx-border-radius: 6; -fx-border-width: 1;" +
                        "-fx-background-radius: 6; -fx-padding: 4 10 4 10;" +
                        "-fx-font-size: 12px; -fx-font-weight: bold;"
        );
        topRow.getChildren().addAll(noPesanan, spacer, statusBadge);

        Label namaMeja = new Label("👤 " + p.getNamaPelanggan() + "  •  🪑 Meja " + p.getNomorMeja());
        namaMeja.setStyle("-fx-text-fill: #1b2e1c; -fx-font-size: 12px;");

        Label waktu = new Label("🕐 " + p.getWaktuPesanFormatted());
        waktu.setStyle("-fx-text-fill: #6b7c6b; -fx-font-size: 11px;");

        String pesanStatus = switch (p.getStatus()) {
            case MENUNGGU   -> "⏳ Pesanan Anda sedang menunggu konfirmasi dari dapur.";
            case DIPROSES   -> "🍳 Pesanan Anda sedang dimasak oleh dapur.";
            case SIAP       -> "✅ Pesanan Anda sudah siap! Silakan ambil di kasir.";
            case SELESAI    -> "🎉 Pesanan selesai. Terima kasih sudah memesan!";
            case DIBATALKAN -> "❌ Pesanan ini telah dibatalkan.";
        };
        Label lblPesan = new Label(pesanStatus);
        lblPesan.setStyle("-fx-text-fill: " + statusColor + "; -fx-font-size: 12px; -fx-font-weight: bold;");
        lblPesan.setWrapText(true);

        box.getChildren().addAll(topRow, namaMeja, waktu, lblPesan);
        return box;
    }

    // ── HELPER
    private void styleInput(TextField tf) {
        String base = "-fx-background-color: #ffffff; -fx-text-fill: #1b2e1c;" +
                "-fx-prompt-text-fill: #a0b4a0; -fx-background-radius: 8;" +
                "-fx-padding: 10 14 10 14; -fx-font-size: 13px;" +
                "-fx-border-color: #c8ddc8; -fx-border-radius: 8; -fx-border-width: 1;";
        String focus = "-fx-background-color: #ffffff; -fx-text-fill: #1b2e1c;" +
                "-fx-prompt-text-fill: #a0b4a0; -fx-background-radius: 8;" +
                "-fx-padding: 10 14 10 14; -fx-font-size: 13px;" +
                "-fx-border-color: #3a7d44; -fx-border-radius: 8; -fx-border-width: 1.5;";
        tf.setStyle(base);
        tf.focusedProperty().addListener((obs, o, n) -> tf.setStyle(n ? focus : base));
    }

    private Button buatTombolQty(String label) {
        Button b = new Button(label);
        b.setStyle(
                "-fx-background-color: #e8f5e9; -fx-text-fill: #3a7d44;" +
                        "-fx-font-weight: bold; -fx-background-radius: 5;" +
                        "-fx-padding: 2 9 2 9; -fx-cursor: hand; -fx-font-size: 14px;" +
                        "-fx-border-color: #c8ddc8; -fx-border-radius: 5; -fx-border-width: 1;"
        );
        return b;
    }
}