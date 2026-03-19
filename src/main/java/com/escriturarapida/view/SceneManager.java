package com.escriturarapida.view;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;
/**
 * Manages scene transitions between application screens.
 *
 * @author JUAN ESTEBAN MINA
 * @version 1.0
 */
public class SceneManager {

    private final Stage stage;

    /**
     * Constructs a new SceneManager bound to the given stage.
     * @param stage the primary Stage of the application
     */
    public SceneManager(Stage stage) {
        this.stage = stage;
    }

    /**
     * Loads and displays the main menu screen.
     * @throws IOException if the FXML file cannot be loaded
     */
    public void loadMenu() throws IOException {
        loadScene("/com/escriturarapida/fxml/menu-view.fxml", "Escritura Rapida - Menu");
    }

    /**
     * Loads and displays the game screen.
     * @throws IOException if the FXML file cannot be loaded
     */
    public void loadGame() throws IOException {
        loadScene("/com/escriturarapida/fxml/game-view.fxml", "Escritura Rapida - Juego");
    }

    private void loadScene(String fxmlPath, String title) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlPath));
        Parent root = loader.load();
        Scene scene = new Scene(root, 700, 520);
        scene.getStylesheets().add(
                getClass().getResource("/com/escriturarapida/css/styles.css").toExternalForm()
        );
        stage.setScene(scene);
        stage.setTitle(title);
        stage.show();
    }
}