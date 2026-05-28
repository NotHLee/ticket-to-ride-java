package actions.exceptions;

import board.Route;

public class RouteAlreadyClaimedException extends ClaimRouteException {

    public RouteAlreadyClaimedException(Route route) {
        super(route.getCity1().getName() + " – " + route.getCity2().getName()
                + " has already been claimed.");
    }
}