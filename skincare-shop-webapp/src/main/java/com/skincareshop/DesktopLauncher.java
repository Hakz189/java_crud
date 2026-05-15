package com.skincareshop;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.scene.web.WebView;
import javafx.stage.Stage;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.context.ConfigurableApplicationContext;

import java.util.concurrent.CompletableFuture;

public class DesktopLauncher extends Application {

    private ConfigurableApplicationContext springContext;
    private WebView webView;

    @Override
    public void init() {
        // Start Spring Boot in a background thread
        CompletableFuture.runAsync(() -> {
            springContext = new SpringApplicationBuilder(SkincareShopApplication.class)
                    .headless(false)
                    .run();
        });
    }

    @Override
    public void start(Stage stage) {
        webView = new WebView();
        // Set a custom user agent so we can detect desktop mode in CSS/JS
        webView.getEngine().setUserAgent(webView.getEngine().getUserAgent() + " SkincareDesktopApp");

        BorderPane root = new BorderPane();
        
        // --- NATIVE SIDEBAR ---
        VBox sidebar = new VBox(20);
        sidebar.setPadding(new Insets(30, 15, 30, 15));
        sidebar.setPrefWidth(250);
        sidebar.setStyle("-fx-background-color: #3b2f2f;"); // Dark Brown matching brand

        Label titleLabel = new Label("Skincare✨ Admin");
        titleLabel.setStyle("-fx-text-fill: #f5f5dc; -fx-font-size: 22px; -fx-font-weight: bold;");
        titleLabel.setPadding(new Insets(0, 0, 20, 0));

        Button btnDashboard = createSidebarButton("📊 Dashboard", "/dashboard");
        Button btnProducts = createSidebarButton("📦 Products", "/products");
        Button btnServices = createSidebarButton("🌿 Services", "/services");
        Button btnAddProduct = createSidebarButton("➕ Add Product", "/products/add");
        Button btnLogout = createSidebarButton("🚪 Logout", "/logout");
        btnLogout.setStyle("-fx-background-color: #8b5a2b; -fx-text-fill: white; -fx-cursor: hand; -fx-font-weight: bold;");

        sidebar.getChildren().addAll(titleLabel, btnDashboard, btnProducts, btnServices, btnAddProduct, btnLogout);
        sidebar.setAlignment(Pos.TOP_CENTER);

        root.setLeft(sidebar);
        root.setCenter(webView);
        
        // Polling to check if the server is up
        pollServer(webView);

        Scene scene = new Scene(root, 1200, 800);
        stage.setTitle("Skincare Shop - Professional Admin Desktop");
        stage.setScene(scene);
        stage.setMaximized(true);
        stage.show();
    }

    private Button createSidebarButton(String text, String route) {
        Button btn = new Button(text);
        btn.setMaxWidth(Double.MAX_VALUE);
        btn.setPadding(new Insets(12, 20, 12, 20));
        btn.setStyle("-fx-background-color: transparent; -fx-text-fill: #c3b091; -fx-font-size: 14px; -fx-cursor: hand; -fx-alignment: CENTER-LEFT;");
        
        btn.setOnMouseEntered(e -> btn.setStyle("-fx-background-color: #4a3c3c; -fx-text-fill: #f5f5dc; -fx-font-size: 14px; -fx-cursor: hand; -fx-alignment: CENTER-LEFT;"));
        btn.setOnMouseExited(e -> btn.setStyle("-fx-background-color: transparent; -fx-text-fill: #c3b091; -fx-font-size: 14px; -fx-cursor: hand; -fx-alignment: CENTER-LEFT;"));
        
        btn.setOnAction(e -> {
            Platform.runLater(() -> webView.getEngine().load("http://localhost:8080" + route));
        });
        
        return btn;
    }

    private void pollServer(WebView webView) {
        new Thread(() -> {
            boolean ready = false;
            while (!ready) {
                try {
                    java.net.URL url = new java.net.URL("http://localhost:8080/login");
                    java.net.HttpURLConnection conn = (java.net.HttpURLConnection) url.openConnection();
                    conn.setRequestMethod("GET");
                    conn.connect();
                    if (conn.getResponseCode() == 200) {
                        ready = true;
                    }
                } catch (Exception e) {
                    try { Thread.sleep(1000); } catch (InterruptedException ignored) {}
                }
            }
            // Once ready, load the URL in the JavaFX thread
            Platform.runLater(() -> {
                webView.getEngine().getLoadWorker().stateProperty().addListener((obs, oldState, newState) -> {
                    if (newState == javafx.concurrent.Worker.State.SUCCEEDED) {
                        webView.getEngine().executeScript("document.body.classList.add('desktop-mode')");
                    }
                });
                webView.getEngine().load("http://localhost:8080/login");
            });
        }).start();
    }

    @Override
    public void stop() {
        if (springContext != null) {
            springContext.close();
        }
        Platform.exit();
        System.exit(0);
    }

    public static void main(String[] args) {
        launch(args);
    }
}
