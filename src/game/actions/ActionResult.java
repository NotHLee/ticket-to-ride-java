package actions;

/**
 * Result of validating an {@link Action}. Carries a success flag and, on
 * failure, a human-readable message describing why the action could not be
 * performed so the UI can surface it directly to the player.
 */
public class ActionResult {

    private final boolean success;
    private final String message;

    private ActionResult(boolean success, String message) {
        this.success = success;
        this.message = message;
    }

    /**
     * @return a result indicating the action is valid
     */
    public static ActionResult ok() {
        return new ActionResult(true, null);
    }

    /**
     * @param message reason the action is invalid, shown to the player
     * @return a result indicating the action is invalid
     */
    public static ActionResult failure(String message) {
        return new ActionResult(false, message);
    }

    public boolean isSuccess() {
        return success;
    }

    public String getMessage() {
        return message;
    }
}