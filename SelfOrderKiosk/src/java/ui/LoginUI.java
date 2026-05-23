package ui;

import interfaces.Displayable;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import model.Kitchen;
import model.Manager;
import model.User;
import service.AuthService;

public class LoginUI {

    private AuthService authService;
    private Stage stage;
    private Runnable onKembali;

    public LoginUI(AuthService authService, Stage stage, Runnable onKembali) {
        this.authService = authService;
        this.stage = stage;
        this.onKembali = onKembali;
    }

    public Scene buatScene() {
        VBox root = new VBox(0);
        root.setStyle("-fx-background-color: #f4f7f4;");
        root.setAlignment(Pos.CENTER);
        root.setMinHeight(600);

        VBox header = new VBox(8);
        header.setAlignment(Pos.CENTER);
        header.setPadding(new Insets(50, 0, 30, 0));

        Label icon = new Label("🍽");
        icon.setStyle("-fx-font-size: 52px;");

        Label appName = new Label("SELF ORDER KIOSK");
        appName.setStyle("-fx-font-size: 26px; -fx-font-weight: bold; -fx-text-fill: #3a7d44;");

        Label subtitle = new Label("Restoran Nusantara Digital");
        subtitle.setStyle("-fx-font-size: 13px; -fx-text-fill: #6b7c6b;");

        header.getChildren().addAll(icon, appName, subtitle);

        VBox card = new VBox(18);
        card.setAlignment(Pos.CENTER_LEFT);
        card.setPadding(new Insets(36, 40, 36, 40));
        card.setMaxWidth(400);
        card.setStyle(
                "-fx-background-color: #ffffff;" +
                        "-fx-background-radius: 16;" +
                        "-fx-border-color: #c8ddc8; -fx-border-radius: 16; -fx-border-width: 1;" +
                        "-fx-effect: dropshadow(gaussian, rgba(58,125,68,0.10), 18, 0, 0, 6);"
        );

        Label loginTitle = new Label("Login Staff");
        loginTitle.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #1b2e1c;");

        Label lblUser = new Label("Username");
        lblUser.setStyle("-fx-text-fill: #6b7c6b; -fx-font-size: 13px;");
        TextField tfUsername = new TextField();
        tfUsername.setPromptText("Masukkan username...");
        styleTextField(tfUsername);

        Label lblPass = new Label("Password");
        lblPass.setStyle("-fx-text-fill: #6b7c6b; -fx-font-size: 13px;");
        PasswordField pfPassword = new PasswordField();
        pfPassword.setPromptText("Masukkan password...");
        styleTextField(pfPassword);

        Label lblError = new Label("");
        lblError.setStyle("-fx-text-fill: #c62828; -fx-font-size: 12px;");
        lblError.setWrapText(true);

        Button btnLogin = new Button("LOGIN");
        btnLogin.setMaxWidth(Double.MAX_VALUE);
        String btnStyle = "-fx-background-color: #3a7d44; -fx-text-fill: white;" +
                "-fx-font-weight: bold; -fx-font-size: 14px;" +
                "-fx-background-radius: 8; -fx-padding: 12 0 12 0; -fx-cursor: hand;";
        String btnHoverStyle = "-fx-background-color: #2e6636; -fx-text-fill: white;" +
                "-fx-font-weight: bold; -fx-font-size: 14px;" +
                "-fx-background-radius: 8; -fx-padding: 12 0 12 0; -fx-cursor: hand;";
        btnLogin.setStyle(btnStyle);
        btnLogin.setOnMouseEntered(e -> btnLogin.setStyle(btnHoverStyle));
        btnLogin.setOnMouseExited(e -> btnLogin.setStyle(btnStyle));

        VBox hint = new VBox(4);
        hint.setStyle(
                "-fx-background-color: #e8f5e9;" +
                        "-fx-background-radius: 8;" +
                        "-fx-border-color: #c8ddc8; -fx-border-radius: 8; -fx-border-width: 1;" +
                        "-fx-padding: 12 14 12 14;"
        );
        Label hintTitle = new Label("Akun Demo:");
        hintTitle.setStyle("-fx-text-fill: #3a7d44; -fx-font-weight: bold; -fx-font-size: 12px;");
        Label hintK = new Label("Kitchen  → dapur1 / kitchen123");
        Label hintM = new Label("Manager  → manager / manager123");
        for (Label l : new Label[]{hintK, hintM}) {
            l.setStyle("-fx-text-fill: #4a6b4a; -fx-font-size: 11.5px; -fx-font-family: monospace;");
        }
        hint.getChildren().addAll(hintTitle, hintK, hintM);

        card.getChildren().addAll(loginTitle, lblUser, tfUsername, lblPass, pfPassword, lblError, btnLogin, hint);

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
        VBox.setMargin(btnKembali, new Insets(8, 0, 0, 0));

        Label footer = new Label("© 2024 Restoran Nusantara Digital");
        footer.setStyle("-fx-text-fill: #a0b4a0; -fx-font-size: 11px;");
        VBox.setMargin(footer, new Insets(12, 0, 20, 0));

        root.getChildren().addAll(header, card, btnKembali, footer);

        final int[] percobaan = {0};
        final int MAX = 3;

        Runnable doLogin = () -> {
            String username = tfUsername.getText().trim();
            String password = pfPassword.getText().trim();

            if (username.isEmpty() || password.isEmpty()) {
                lblError.setStyle("-fx-text-fill: #c62828; -fx-font-size: 12px;");
                lblError.setText("⚠ Username dan password tidak boleh kosong!");
                return;
            }

            User user = authService.login(username, password);

            if (user != null) {
                // ── POLYMORPHISM ─────────────────────────────────────────────

                Displayable dashboard;
                if (user instanceof Kitchen) {
                    dashboard = new KitchenUI((Kitchen) user, stage, authService, onKembali);
                } else {
                    dashboard = new ManagerUI((Manager) user, stage, authService, onKembali);
                }

                lblError.setStyle("-fx-text-fill: #2e7d32; -fx-font-size: 12px;");
                lblError.setText("✔ " + dashboard.getWelcomeMessage(user));
                stage.setScene(dashboard.buatScene()); // ← polymorphism terjadi di sini

            } else {
                percobaan[0]++;
                int sisa = MAX - percobaan[0];
                lblError.setStyle("-fx-text-fill: #c62828; -fx-font-size: 12px;");
                if (sisa > 0) {
                    lblError.setText("✘ Username atau password salah! Sisa percobaan: " + sisa);
                } else {
                    lblError.setText("✘ Terlalu banyak percobaan. Coba lagi nanti.");
                    btnLogin.setDisable(true);
                    tfUsername.setDisable(true);
                    pfPassword.setDisable(true);
                }
                pfPassword.clear();
            }
        };

        btnLogin.setOnAction(e -> doLogin.run());
        pfPassword.setOnAction(e -> doLogin.run());
        tfUsername.setOnAction(e -> pfPassword.requestFocus());

        return new Scene(root, 520, 650);
    }

    private void styleTextField(TextField tf) {
        String base = "-fx-background-color: #ffffff; -fx-text-fill: #1b2e1c;" +
                "-fx-prompt-text-fill: #a0b4a0; -fx-background-radius: 8;" +
                "-fx-padding: 10 14 10 14; -fx-font-size: 13px;" +
                "-fx-border-color: #c8ddc8; -fx-border-radius: 8; -fx-border-width: 1;";
        String focus = "-fx-background-color: #ffffff; -fx-text-fill: #1b2e1c;" +
                "-fx-prompt-text-fill: #a0b4a0; -fx-background-radius: 8;" +
                "-fx-padding: 10 14 10 14; -fx-font-size: 13px;" +
                "-fx-border-color: #3a7d44; -fx-border-radius: 8; -fx-border-width: 1.5;";
        tf.setStyle(base);
        tf.setMaxWidth(Double.MAX_VALUE);
        tf.focusedProperty().addListener((obs, o, n) -> tf.setStyle(n ? focus : base));
    }
}