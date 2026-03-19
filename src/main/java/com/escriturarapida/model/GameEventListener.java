package com.escriturarapida.model;

/**
 * Listener interface for game events in "Escritura Rapida".
 *
 * @author JUAN ESTEBAN MINA
 * @version 1.0
 */
public interface GameEventListener {

    /**
     * Called when a new level begins.
     * @param level       the new level number
     * @param word        the word the player must type
     * @param timeSeconds the time limit in seconds
     */
    void onLevelStarted(int level, String word, int timeSeconds);

    /**
     * Called once per second as the timer ticks.
     * @param remainingSeconds seconds remaining
     */
    void onTimerTick(int remainingSeconds);

    /**
     * Called after the player's answer is validated.
     * @param result the ValidationResult with outcome and message
     */
    void onAnswerValidated(ValidationResult result);

    /**
     * Called when the game ends.
     * @param levelsCompleted total levels successfully completed
     * @param won             true if the player won
     */
    void onGameOver(int levelsCompleted, boolean won);
}
