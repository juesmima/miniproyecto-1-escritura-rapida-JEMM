package com.escriturarapida.controller;

import com.escriturarapida.view.SceneManager;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.stage.Stage;

import java.io.IOException;
/**
 * Controller for the main menu screen.
 *
 * @author JUAN ESTEBAN MINA
 * @version 1.0
 */
public class MenuController {

    /**
     * Handles the Play button click. Navigates to the game screen.
     * @param event the action event triggered by the button
     */
    @FXML
    private void onPlayButtonClick(ActionEvent event) {
        try {
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            SceneManager sm = new SceneManager(stage);
            sm.loadGame();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Handles the Exit button click. Closes the application.
     * @param event the action event triggered by the button
     */
    @FXML
    private void onExitButtonClick(ActionEvent event) {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.close();
    }
}