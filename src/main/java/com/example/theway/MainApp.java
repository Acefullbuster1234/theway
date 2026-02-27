package com.example.theway;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.net.URL;

public class MainApp extends Application {

    @Override
    public void start(Stage stage) throws Exception {

        // Load the FXML from resources/ui/Login.fxml
        URL fxmlLocation = getClass().getResource("/ui/Login.fxml");

        if (fxmlLocation == null) {
            throw new RuntimeException("FXML file not found! Make sure it is under src/main/resources/ui/Login.fxml");
        }

        FXMLLoader loader = new FXMLLoader(fxmlLocation);

        // Load the scene
        Scene scene = new Scene(loader.load());

        // Set up the stage
        stage.setTitle("Salon Login");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}