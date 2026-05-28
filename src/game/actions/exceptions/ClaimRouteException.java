package actions.exceptions;

/**
 * Parent for every reason a claim-route attempt may fail. Lets call sites
 * catch a single type when they only care that the claim was rejected.
 */
public abstract class ClaimRouteException extends ActionException {

    protected ClaimRouteException(String message) {
        super("Failed to claim route: " + message);
    }
}