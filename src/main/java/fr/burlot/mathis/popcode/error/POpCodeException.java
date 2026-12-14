package fr.burlot.mathis.popcode.error;

/**
 * Base unchecked exception for errors reported by POpCode.
 */
public abstract class POpCodeException extends RuntimeException {

    /**
     * Creates an exception with a diagnostic message.
     *
     * @param message explanation of the failure
     */
    protected POpCodeException(String message) {
        super(message);
    }

    /**
     * Creates an exception with a diagnostic message and underlying cause.
     *
     * @param message explanation of the failure
     * @param cause original failure
     */
    protected POpCodeException(String message, Throwable cause) {
        super(message, cause);
    }
}
