package actions.exceptions;

/**
 * Base class for all action validation failures. Each subclass formats its own
 * player-facing message so the UI can show a precise reason (e.g. which cards
 * are missing) instead of a generic "invalid action" string.
 */
public abstract class ActionException extends RuntimeException {

    protected ActionException(String message) {
        super(message);
    }
}