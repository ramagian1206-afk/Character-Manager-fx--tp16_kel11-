package com.unpri.charactermanager;

import com.unpri.charactermanager.model.CharacterManager;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class CharacterManagerApp extends Application {

    @Override
    public void start(Stage primaryStage) throws IOException {
        CharacterManager manager = new CharacterManager();

        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/com/unpri/charactermanager/CharacterView.fxml")
        );
        Parent root = loader.load();

        CharacterController controller = loader.getController();
        controller.setManager(manager);

        Scene scene = new Scene(root);
        primaryStage.setTitle("Character Manager v0.7 — Tim MVC");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}