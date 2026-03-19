package com.escriturarapida.model;
/**
 * Represents the complete state of a game session.
 *
 * @author JUAN ESTEBAN MINA
 * @version 1.0
 */
public class GameState {

    public static final int INITIAL_TIME = 20;
    public static final int MIN_TIME = 2;
    public static final int LEVELS_PER_DIFFICULTY = 5;
    public static final int TIME_REDUCTION = 2;
    public static final int MAX_LEVEL = 45;

    private int currentLevel;
    private int remainingTime;
    private String currentWord;
    private int timePerLevel;
    private boolean gameActive;
    private int lastLevelReached;

    public GameState() {
        reset();
    }

    /** Resets all fields to their initial values for a new game session. */
    public void reset() {
        this.currentLevel = 1;
        this.timePerLevel = INITIAL_TIME;
        this.remainingTime = INITIAL_TIME;
        this.currentWord = "";
        this.gameActive = false;
        this.lastLevelReached = 0;
    }

    /** Advances the game to the next level and recalculates the time limit. */
    public void advanceLevel() {
        this.lastLevelReached = this.currentLevel;
        this.currentLevel++;
        updateTimePerLevel();
        this.remainingTime = this.timePerLevel;
    }

    private void updateTimePerLevel() {
        int reductions = (currentLevel - 1) / LEVELS_PER_DIFFICULTY;
        int calculatedTime = INITIAL_TIME - (reductions * TIME_REDUCTION);
        this.timePerLevel = Math.max(calculatedTime, MIN_TIME);
    }

    public void decrementTime() {
        if (remainingTime > 0) {
            remainingTime--;
        }
    }

    /**
     * Returns whether the time has run out.
     * @return true if remaining time is zero or less
     */
    public boolean isTimeUp() {
        return remainingTime <= 0;
    }


    /**
     * Returns whether the player has won.
     * @return true if current level exceeds MAX_LEVEL
     */
    public boolean isGameWon() {
        return currentLevel > MAX_LEVEL;
    }

    public int getCurrentLevel() { return currentLevel; }
    public int getRemainingTime() { return remainingTime; }
    public String getCurrentWord() { return currentWord; }
    public void setCurrentWord(String currentWord) { this.currentWord = currentWord; }
    public int getTimePerLevel() { return timePerLevel; }
    public boolean isGameActive() { return gameActive; }
    public void setGameActive(boolean gameActive) { this.gameActive = gameActive; }
    public int getLastLevelReached() { return lastLevelReached; }
    public void setRemainingTime(int remainingTime) { this.remainingTime = remainingTime; }
}
