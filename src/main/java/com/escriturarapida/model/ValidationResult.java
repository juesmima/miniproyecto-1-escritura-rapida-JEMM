package com.escriturarapida.model;
/**
 * Represents the result of validating a player's answer.
 *
 * @author JUAN ESTEBAN MINA
 * @version 1.0
 */
public class ValidationResult {

    public enum Status {
        CORRECT,
        INCORRECT,
        TIME_OUT
    }

    private final Status status;
    private final String message;


    /**
     * Constructs a new ValidationResult.
     * @param status  the outcome of the validation
     * @param message a descriptive message for the player
     */
    public ValidationResult(Status status, String message) {
        this.status = status;
        this.message = message;
    }

    /**
     * Returns whether the validation was successful.
     * @return true if status is CORRECT
     */
    public boolean isCorrect() {
        return status == Status.CORRECT;
    }

    public Status getStatus() { return status; }
    public String getMessage() { return message; }
}
