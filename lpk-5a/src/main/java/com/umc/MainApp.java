package com.umc;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.scene.text.TextAlignment;
import javafx.stage.Stage;

public class MainApp extends Application {

    private static final String GAYA_SUKSES = "-fx-text-fill: #0066cc; -fx-font-size: 16px;";
    private static final String GAYA_ERROR = "-fx-text-fill: red; -fx-font-size: 16px;";

    @Override
    public void start(Stage stage) {
        //Komponen
        Label judul = new Label("Aplikasi Sapaan");
        judul.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");

        Label labelNama = new Label("Masukkan nama Anda:");
        TextField inputNama = new TextField();
        inputNama.setPromptText("Contoh: Budi");

        Button tombolSapa = new Button("Sapa!");

        Label hasil = new Label();
        hasil.setStyle(GAYA_SUKSES);
        hasil.setWrapText(true);
        hasil.setMaxWidth(340);
        hasil.setAlignment(Pos.CENTER);
        hasil.setTextAlignment(TextAlignment.CENTER);

        // Event handler
        tombolSapa.setOnAction(e -> sapa(inputNama, hasil));
        inputNama.setOnAction(e -> sapa(inputNama, hasil));

        // Layout
        VBox root = new VBox(12);
        root.setPadding(new Insets(24));
        root.setAlignment(Pos.CENTER);
        root.getChildren().addAll(judul, labelNama, inputNama, tombolSapa, hasil);

        // Scene & Stage
        Scene scene = new Scene(root, 400, 320);
        stage.setTitle("Halo JavaFX");
        stage.setScene(scene);
        stage.show();
    }

    private void sapa(TextField inputNama, Label hasil) {
        String nama = inputNama.getText().trim();
        if (nama.isEmpty()) {
            hasil.setText("Nama tidak boleh kosong!");
            hasil.setStyle(GAYA_ERROR);
        } else {
            hasil.setText("Halo, " + nama + "! Selamat datang di JavaFX.");
            hasil.setStyle(GAYA_SUKSES);
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
