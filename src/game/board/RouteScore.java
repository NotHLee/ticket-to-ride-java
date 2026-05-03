package board;

/**
 * A class for route scores
 * @author Look Wing Yan
 */

public class RouteScore {

    /**
     * Constructor of RouteScore
     */
    private RouteScore(){};
    /**
     * Static method which returns the route's score based on its length
     * @param route The route that we require the score of
     * @return int The route's score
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
