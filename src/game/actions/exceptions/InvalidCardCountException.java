package actions.exceptions;

public class InvalidCardCountException extends ClaimRouteException {

    public InvalidCardCountException(int required, int provided) {
        super(required + " cards required to cover this route (you offered " + provided + ").");
    }
}