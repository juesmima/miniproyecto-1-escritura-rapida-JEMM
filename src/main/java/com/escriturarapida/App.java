package com.escriturarapida;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class App extends Application {

    @Override
    public void start(Stage primaryStage) throws IOException {
        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/com/escriturarapida/fxml/menu-view.fxml")
        );
        Parent root = loader.load();

        Scene scene = new Scene(root, 700, 520);
        scene.getStylesheets().add(
                getClass().getResource("/com/escriturarapida/css/styles.css").toExternalForm()
        );

        primaryStage.setTitle("Escritura Rápida");
        primaryStage.setScene(scene);
        primaryStage.setResizable(false);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
