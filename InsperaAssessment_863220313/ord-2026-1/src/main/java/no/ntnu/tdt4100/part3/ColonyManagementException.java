package no.ntnu.tdt4100.part3;

/**
 * Exception thrown when colony management operations fail.
 * Used for invalid operations like evacuating empty modules or
 * registering crises with invalid parameters.
 */
public class ColonyManagementException extends Exception {

    /**
     * Creates a new colony management exception with no message.
     */
    public ColonyManagementException() {
        super();
    }

    /**
     * Creates a new colony management exception with a message.
     *
     * @param message the error message
     */
    public ColonyManagementException(String message) {
        super(message);
    }

    /**
     * Creates a new colony management exception with a message and cause.
     *
     * @param message the error message
     * @param cause the underlying cause
     */
    public ColonyManagementException(String message, Throwable cause) {
        super(message, cause);
    }
}
