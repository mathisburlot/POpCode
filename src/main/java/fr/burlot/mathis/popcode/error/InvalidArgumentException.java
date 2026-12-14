package fr.burlot.mathis.popcode.error;

/**
 * Indicates that a caller supplied an argument outside its accepted contract.
 */
public class InvalidArgumentException extends POpCodeException {

    /**
     * Creates a diagnostic identifying the invalid argument and its constraint.
     *
     * @param argument argument name
     * @param value supplied value
     * @param requirement constraint the value must satisfy
     */
    public InvalidArgumentException(String argument, Object value, String requirement) {
        super("Invalid argument '" + argument + "': " + value
                + " (" + requirement + ")");
    }

    /**
     * Creates an invalid-argument exception with a preformatted message.
     *
     * @param message explanation of the invalid argument
     */
    public InvalidArgumentException(String message) {
        super(message);
    }
}
