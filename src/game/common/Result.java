package common;

/**
 * Outcome of a validation or operation. On success it carries no message; on
 * failure it carries a human-readable reason explaining what went wrong,
 * suitable for display to the player.
 */
public class Result {

    private final String message;

    /**
     * @param message the failure reason, or {@code null} for success
     */
    private Result(String message) {
        this.message = message;
    }

    /**
     * @return the shared success result
     */
    public static Result ok() {
        return new Result(null);
    }

    /**
     * @param message reason the operation failed
     * @return a failure result carrying the given reason
     */
    public static Result failure(String message) {
        return new Result(message);
    }

    /**
     * @return {@code true} if this result represents success
     */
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