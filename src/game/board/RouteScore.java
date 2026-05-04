package board;

/**
 * Utility class for computing the score value of a route.
 *
 * @author Look Wing Yan
 */

public class RouteScore {

    /**
     * Constructor of RouteScore
     */
    private RouteScore() {
    }

    /**
     * Static method which returns the route's score based on its length.
     *
     * @param route the route for which to calculate the score
     * @return int the route's score
     */
    public static int getRouteScore(Route route) {
        return switch (route.getLength()){
            case 1 -> 1;
            case 2 -> 2;
            case 3 -> 4;
            case 4 -> 7;
            case 5 -> 10;
            case 6 -> 15;
            default -> 0;
        };
    }
}
