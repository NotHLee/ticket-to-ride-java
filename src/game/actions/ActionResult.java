package actions;

import actions.exceptions.ActionException;

/**
 * Result of validating an {@link Action}. On failure it carries the
 * {@link ActionException} that explains why
 */
public class ActionResult {

    private static final ActionResult OK = new ActionResult(null);

    private final ActionException failure;

    private ActionResult(ActionException failure) {
        this.failure = failure;
    }

    public static ActionResult ok() {
        return OK;
    }

    public static ActionResult failure(ActionException failure) {
        return new ActionResult(failure);
    }

    public boolean isSuccess() {
        return failure == null;
    }

    public ActionException getFailure() {
        return failure;
    }

    public String getMessage() {
        return failure == null ? null : failure.getMessage();
    }
}