package com;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.net.URL;

public class App extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        // pour la scene --debut--
        try {
            URL url = getClass().getResource("/Menu.fxml");
            FXMLLoader fxmlLoader = new FXMLLoader(url);

            final Parent root = fxmlLoader.load();
            final Scene scene = new Scene(root, 800, 700);

            stage.setTitle("Almost Pokemon");
            stage.setScene(scene);
            stage.show();
        } catch (Exception e) {
            System.out.println(e);
            throw new Exception(e);
        }
        // pour la scene --fin--
    }
}