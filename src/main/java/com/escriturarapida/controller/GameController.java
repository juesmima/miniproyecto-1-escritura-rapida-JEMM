package com.escriturarapida.controller;

import com.escriturarapida.model.GameEngine;
import com.escriturarapida.model.GameEventListener;
import com.escriturarapida.model.ValidationResult;
import com.escriturarapida.view.SceneManager;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ProgressBar;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
/**
 * Controller for the main game screen.
 * Connects the GameEngine with the FXML view using an inner adapter class.
 *
 * @author JUAN ESTEBAN MINA
 * @version 1.0
 */
public class GameController implements Initializable {

    @FXML private Label lblLevel;
    @FXML private Label lblTime;
    @FXML private Label lblWord;
    @FXML private ProgressBar progressBarTime;
    @FXML private TextField txtInput;
    @FXML private Button btnValidate;
    @FXML private Label lblFeedback;
    @FXML private VBox vboxSummary;
    @FXML private Label lblSummaryLevels;
    @FXML private Label lblSummaryMessage;
    @FXML private VBox vboxGame;

    private GameEngine gameEngine;

    /**
     * Initializes the controller, creates the game engine and starts the game.
     * @param location  unused
     * @param resources unused
     */
    @Override
    public void initialize(URL location, ResourceBundle resources) {
        gameEngine = new GameEngine();
        gameEngine.setGameEventListener(new GameEventAdapter());
        startNewGame();
    }

    private void startNewGame() {
        vboxGame.setVisible(true);
        vboxSummary.setVisible(false);
        lblFeedback.setText("");
        txtInput.setDisable(false);
        btnValidate.setDisable(false);
        txtInput.clear();
        txtInput.requestFocus();
        gameEngine.startGame();
    }

    /**
     * Handles the Validate button click.
     * @param event the action event triggered by the button
     */
    @FXML
    private void onValidateButtonClick(ActionEvent event) {
        submitAnswer();
    }

    /**
     * Handles key press events. Submits answer when Enter is pressed.
     * @param event the keyboard event
     */
    @FXML
    private void onInputKeyPressed(KeyEvent event) {
        if (event.getCode() == KeyCode.ENTER) {
            submitAnswer();
        }
    }

    private void submitAnswer() {
        String playerInput = txtInput.getText();
        txtInput.setDisable(true);
        btnValidate.setDisable(true);
        gameEngine.validateAnswer(playerInput);
    }

    /**
     * Handles the Restart button click.
     * @param event the action event triggered by the button
     */
    @FXML
    private void onRestartButtonClick(ActionEvent event) {
        startNewGame();
    }

    /**
     * Handles the Main Menu button click.
     * @param event the action event triggered by the button
     */
    @FXML
    private void onMenuButtonClick(ActionEvent event) {
        try {
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            SceneManager sm = new SceneManager(stage);
            sm.loadMenu();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Inner adapter class that implements GameEventListener.
     * Receives game events and updates the UI on the JavaFX thread.
     */
    private class GameEventAdapter implements GameEventListener {

        @Override
        public void onLevelStarted(int level, String word, int timeSeconds) {
            Platform.runLater(() -> {
                lblLevel.setText("Nivel " + level);
                lblWord.setText(word);
                lblTime.setText(timeSeconds + "s");
                progressBarTime.setProgress(1.0);
                lblFeedback.setText("");
                lblFeedback.getStyleClass().removeAll("feedback-correct", "feedback-error");
                txtInput.clear();
                txtInput.setDisable(false);
                btnValidate.setDisable(false);
                txtInput.requestFocus();
            });
        }

        @Override
        public void onTimerTick(int remainingSeconds) {
            Platform.runLater(() -> {
                lblTime.setText(remainingSeconds + "s");
                double progress = gameEngine.getTimePercentage();
                progressBarTime.setProgress(progress);
            });
        }

        @Override
        public void onAnswerValidated(ValidationResult result) {
            Platform.runLater(() -> {
                lblFeedback.setText(result.getMessage());
                lblFeedback.getStyleClass().removeAll("feedback-correct", "feedback-error");
                if (result.isCorrect()) {
                    lblFeedback.getStyleClass().add("feedback-correct");
                } else {
                    lblFeedback.getStyleClass().add("feedback-error");
                }
            });
        }

        @Override
        public void onGameOver(int levelsCompleted, boolean won) {
            Platform.runLater(() -> {
                txtInput.setDisable(false);
                btnValidate.setDisable(false);
                vboxGame.setVisible(false);
                vboxSummary.setVisible(true);
                lblSummaryLevels.setText("Niveles completados: " + levelsCompleted + " / 45");
                if (won) {
                    lblSummaryMessage.setText("¡Felicidades! ¡Completaste todos los niveles!");
                    lblSummaryMessage.getStyleClass().removeAll("summary-lose");
                    lblSummaryMessage.getStyleClass().add("summary-win");
                } else {
                    lblSummaryMessage.setText("¡Buen intento! Sigue practicando.");
                    lblSummaryMessage.getStyleClass().removeAll("summary-win");
                    lblSummaryMessage.getStyleClass().add("summary-lose");
                }
            });
        }
    }
}