public package com.example; // <-- GANTI sesuai nama folder package di src/main/java/ kamu

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class MainApp extends Application {

    @Override
    public void start(Stage primaryStage) {
        try {
            // Memuat file FXML tampilan utama dari folder src/main/resources/
            FXMLLoader loader = new FXMLLoader(getClass().getResource("main-view.fxml"));
            Parent root = loader.load();

            // Mengatur Scene dan ukuran awal jendela aplikasi
            Scene scene = new Scene(root, 800, 600);
            primaryStage.setTitle("Character Manager - Kelompok 11");
            primaryStage.setScene(scene);
            primaryStage.setMinWidth(600);
            primaryStage.setMinHeight(450);
            primaryStage.show();

        } catch (IOException e) {
            System.err.println("Gagal memuat file FXML: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
} {
    
}
