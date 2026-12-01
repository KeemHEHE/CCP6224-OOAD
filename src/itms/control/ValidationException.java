package itms.control;

/**
 * Thrown by controllers when a business rule blocks an action
 * (capacity full, duplicate evaluation, wrong supervisor, ...).
 * The UI catches it and shows getMessage() in a dialog.
 */
public class ValidationException extends Exception {
    public ValidationException(String message) {
        super(message);
    }
}
