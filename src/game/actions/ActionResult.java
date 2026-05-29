package actions;

/**
 * Result of validating an {@link Action}. On success it carries no message; on
 * failure it carries a human-readable reason explaining why the action was
 * rejected, suitable for display to the player.
 */
public class ActionResult {

    private static final ActionResult OK = new ActionResult(null);

    private final String message;

    private ActionResult(String message) {
        this.message = message;
    }

    /**
     * @return the shared success result
     */
    public static ActionResult ok() {
        return OK;
    }

    /**
     * @param message reason the action was rejected
     * @return a failure result carrying the given reason
     */
    public static ActionResult failure(String message) {
        return new ActionResult(message);
    }

    public boolean isSuccess() {
        return message == null;
    }

    /**
     * @return the failure reason, or {@code null} on success
     */
    public String getMessage() {
        return message;
    }
}
