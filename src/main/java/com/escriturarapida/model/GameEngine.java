package com.escriturarapida.model;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.util.Duration;

/**
 * Core game engine for "Escritura Rapida".
 * Manages game flow, timer, word selection, and answer validation.
 *
 * @author JUAN ESTEBAN MINA
 * @version 1.0
 */
public class GameEngine {

    private final GameState gameState;
    private final WordBank wordBank;
    private GameEventListener listener;
    private Timeline timer;

    public GameEngine() {
        this.gameState = new GameState();
        this.wordBank = new WordBank();
    }

    /**
     * Registers a listener to receive game event notifications.
     * @param listener the listener to register
     */
    public void setGameEventListener(GameEventListener listener) {
        this.listener = listener;
    }

    /** Starts a new game session from level 1. */
    public void startGame() {
        stopTimer();
        gameState.reset();
        gameState.setGameActive(true);
        loadNextLevel();
    }

    private void loadNextLevel() {
        if (gameState.isGameWon()) {
            stopTimer();
            gameState.setGameActive(false);
            if (listener != null) {
                listener.onGameOver(GameState.MAX_LEVEL, true);
            }
            return;
        }

        String word = wordBank.getRandomWord();
        gameState.setCurrentWord(word);
        gameState.setRemainingTime(gameState.getTimePerLevel());

        if (listener != null) {
            listener.onLevelStarted(
                    gameState.getCurrentLevel(),
                    word,
                    gameState.getTimePerLevel()
            );
        }

        startTimer();
    }

    private void startTimer() {
        stopTimer();
        timer = new Timeline(new KeyFrame(Duration.seconds(1), e -> {
            gameState.decrementTime();
            if (listener != null) {
                listener.onTimerTick(gameState.getRemainingTime());
            }
            if (gameState.isTimeUp()) {
                handleTimeOut();
            }
        }));
        timer.setCycleCount(Timeline.INDEFINITE);
        timer.play();
    }

    private void stopTimer() {
        if (timer != null) {
            timer.stop();
            timer = null;
        }
    }

    private void handleTimeOut() {
        stopTimer();
        gameState.setGameActive(false);

        ValidationResult result = new ValidationResult(
                ValidationResult.Status.TIME_OUT,
                "¡Tiempo agotado! La palabra era: \"" + gameState.getCurrentWord() + "\""
        );

        if (listener != null) {
            listener.onAnswerValidated(result);
            listener.onGameOver(gameState.getCurrentLevel() - 1, false);
        }
    }

    /**
     * Validates the player's answer against the current word.
     * @param playerInput the text entered by the player
     */
    public void validateAnswer(String playerInput) {
        if (!gameState.isGameActive()) {
            return;
        }

        stopTimer();
        gameState.setGameActive(false);

        String expected = gameState.getCurrentWord();
        boolean isCorrect = expected.equals(playerInput);

        ValidationResult result;
        if (isCorrect) {
            result = new ValidationResult(
                    ValidationResult.Status.CORRECT,
                    "✅ ¡Correcto! ¡Nivel superado!"
            );
        } else {
            result = new ValidationResult(
                    ValidationResult.Status.INCORRECT,
                    "Incorrecto. La respuesta era: \"" + expected + "\""
            );
        }

        if (listener != null) {
            listener.onAnswerValidated(result);
        }

        if (isCorrect) {
            gameState.advanceLevel();
            gameState.setGameActive(true);
            Timeline delay = new Timeline(new KeyFrame(Duration.seconds(1.2), e -> loadNextLevel()));
            delay.play();
        } else {
            if (listener != null) {
                listener.onGameOver(gameState.getCurrentLevel() - 1, false);
            }
        }
    }

    public GameState getGameState() { return gameState; }


    /**
     * Returns remaining time as a fraction of total time for the progress bar.
     * @return a value between 0.0 and 1.0
     */
    public double getTimePercentage() {
        if (gameState.getTimePerLevel() == 0) return 0;
        return (double) gameState.getRemainingTime() / gameState.getTimePerLevel();
    }
}
