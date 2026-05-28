package actions.exceptions;

public class InsufficientLocomotiveException extends ClaimRouteException {

    public InsufficientLocomotiveException(int missing) {
        super("missing " + missing + " required locomotive" + (missing == 1 ? "" : "s") + ".");
    }
}