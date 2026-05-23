import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.*;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import service.AuthService;
import ui.LoginUI;
import ui.PelangganUI;

public class KioskApp extends Application {

    private AuthService authService = new AuthService();

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("🍽 Self Order Kiosk - Restoran Nusantara Digital");
        primaryStage.setResizable(true);
        primaryStage.setMinWidth(500);
        primaryStage.setMinHeight(500);

        Scene sceneAwal = buatSceneAwal(primaryStage);
        primaryStage.setScene(sceneAwal);
        primaryStage.centerOnScreen();
        primaryStage.show();
    }

    private Scene buatSceneAwal(Stage stage) {
        VBox root = new VBox(0);
        root.setStyle("-fx-background-color: #f4f7f4;");
        root.setAlignment(Pos.CENTER);

        // ── Header ────────────────────────────────────────
        VBox header = new VBox(10);
        header.setAlignment(Pos.CENTER);
        header.setPadding(new Insets(60, 0, 40, 0));

        Label icon = new Label("🍽");
        icon.setStyle("-fx-font-size: 64px;");

        Label title = new Label("SELF ORDER KIOSK");
        title.setStyle("-fx-font-size: 30px; -fx-font-weight: bold; -fx-text-fill: #3a7d44;");

        Label sub = new Label("Restoran Nusantara Digital");
        sub.setStyle("-fx-font-size: 14px; -fx-text-fill: #6b7c6b;");

        header.getChildren().addAll(icon, title, sub);

        // ── Pilihan Mode ──────────────────────────────────
        Label pilihLabel = new Label("Silakan pilih mode:");
        pilihLabel.setStyle("-fx-text-fill: #6b7c6b; -fx-font-size: 13px;");
        VBox.setMargin(pilihLabel, new Insets(0, 0, 12, 0));

        HBox buttons = new HBox(20);
        buttons.setAlignment(Pos.CENTER);
        buttons.setPadding(new Insets(0, 40, 0, 40));

        // Runnable untuk kembali ke halaman awal — diteruskan ke semua UI
        Runnable kembaliKeAwal = () -> stage.setScene(buatSceneAwal(stage));

        // Tombol Pelanggan
        VBox btnPelangganBox = buatModeCard(
                "🛒", "Pemesanan",
                "Lihat menu & pesan makanan",
                "#3a7d44"
        );
        btnPelangganBox.setOnMouseClicked(e -> {
            PelangganUI pelangganUI = new PelangganUI(stage, kembaliKeAwal);
            stage.setScene(pelangganUI.buatScenePilihan()); // ← diubah ke buatScenePilihan()
        });

        // Tombol Staff
        VBox btnStaffBox = buatModeCard(
                "👔", "Login Staff",
                "Login dapur / manager",
                "#2e6636"
        );
        btnStaffBox.setOnMouseClicked(e -> {
            LoginUI loginUI = new LoginUI(authService, stage, kembaliKeAwal);
            stage.setScene(loginUI.buatScene());
        });

        buttons.getChildren().addAll(btnPelangganBox, btnStaffBox);

        // ── Footer
        Label footer = new Label("© 2026 Restoran Nusantara Digital");
        footer.setStyle("-fx-text-fill: #a0b4a0; -fx-font-size: 11px;");
        VBox.setMargin(footer, new Insets(40, 0, 20, 0));

        root.getChildren().addAll(header, pilihLabel, buttons, footer);
        return new Scene(root, 600, 580);
    }

    private VBox buatModeCard(String emoji, String title, String sub, String color) {
        VBox card = new VBox(12);
        card.setAlignment(Pos.CENTER);
        card.setPadding(new Insets(36, 36, 36, 36));
        card.setPrefWidth(220);
        card.setStyle(
                "-fx-background-color: #ffffff;" +
                        "-fx-background-radius: 16;" +
                        "-fx-border-color: #c8ddc8;" +
                        "-fx-border-radius: 16;" +
                        "-fx-border-width: 1.5;" +
                        "-fx-cursor: hand;" +
                        "-fx-effect: dropshadow(gaussian, rgba(58,125,68,0.10), 18, 0, 0, 6);"
        );

        Label em = new Label(emoji);
        em.setStyle("-fx-font-size: 40px;");

        Label t = new Label(title);
        t.setStyle("-fx-text-fill: #1b2e1c; -fx-font-weight: bold; -fx-font-size: 15px;");
        t.setWrapText(true);
        t.setTextAlignment(javafx.scene.text.TextAlignment.CENTER);

        Label s = new Label(sub);
        s.setStyle("-fx-text-fill: #6b7c6b; -fx-font-size: 12px;");
        s.setWrapText(true);
        s.setTextAlignment(javafx.scene.text.TextAlignment.CENTER);

        card.getChildren().addAll(em, t, s);

        card.setOnMouseEntered(e -> card.setStyle(
                "-fx-background-color: #e8f5e9;" +
                        "-fx-background-radius: 16;" +
                        "-fx-border-color: " + color + ";" +
                        "-fx-border-radius: 16;" +
                        "-fx-border-width: 2;" +
                        "-fx-cursor: hand;" +
                        "-fx-effect: dropshadow(gaussian, rgba(58,125,68,0.20), 20, 0, 0, 8);"
        ));
        card.setOnMouseExited(e -> card.setStyle(
                "-fx-background-color: #ffffff;" +
                        "-fx-background-radius: 16;" +
                        "-fx-border-color: #c8ddc8;" +
                        "-fx-border-radius: 16;" +
                        "-fx-border-width: 1.5;" +
                        "-fx-cursor: hand;" +
                        "-fx-effect: dropshadow(gaussian, rgba(58,125,68,0.10), 18, 0, 0, 6);"
        ));

        return card;
    }

    public static void main(String[] args) {
        launch(args);
    }
}