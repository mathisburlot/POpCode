package fr.burlot.mathis.popcode.error;

/**
 * Indicates that input data does not satisfy the expected binary format.
 */
public class InvalidFormatException extends POpCodeException {

    /**
     * Creates a diagnostic identifying a malformed field and its constraint.
     *
     * @param field field or path in the input data
     * @param value value found in that field
     * @param requirement constraint expected by the format
     */
    public InvalidFormatException(String field, Object value, String requirement) {
        super("Invalid format for '" + field + "': " + value
                + " (" + requirement + ")");
    }

    /**
     * Creates a format exception with a preformatted message.
     *
     * @param message explanation of the malformed input
     */
    public InvalidFormatException(String message) {
        super(message);
    }
}
