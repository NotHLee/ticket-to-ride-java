package actions.exceptions;

/**
 * Raised when a parallel route on the same connection prevents the claim:
 * either the same player already holds the other route, or the game has
 * three or fewer players and any one of the parallel routes is already
 * claimed.
 */
public class ParallelRouteBlockedException extends ClaimRouteException {

    public static ParallelRouteBlockedException sameOwner() {
        return new ParallelRouteBlockedException(
                "you already own the parallel route on this connection.");
    }

    public static ParallelRouteBlockedException doubleRouteRule() {
        return new ParallelRouteBlockedException(
                "with 3 or fewer players, only one route on a double connection may be claimed.");
    }

    private ParallelRouteBlockedException(String detail) {
        super(detail);
    }
}