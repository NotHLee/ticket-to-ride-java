package board;

import actors.Player;
import common.Result;

import java.util.List;

/**
 * Represents a connection between two cities, including the routes linking them.
 *
 * @author Lim Lay Ean
 */
public class Connection {

    private final City city1;
    private final City city2;
    private final List<Route> routes;
    // If the game has three or fewer players, a double route may not be claimed.
    private static final int PLAYER_RULE_COUNT = 3;

    /**
     * Constructs a connection between two cities.
     *
     * @param city1  first city endpoint
     * @param city2  second city endpoint
     * @param routes routes that are connected between the two cities
     */
    public Connection(City city1, City city2, List<Route> routes) {
        this.city1 = city1;
        this.city2 = city2;
        this.routes = routes;
    }

    /**
     * Checks whether the player may claim a route on this connection.
     *
     * @param player      player trying to claim the route
     * @param playerCount number of players in the game
     * @return a success {@link Result} if claimable, otherwise a failure carrying
     *     the reason: when the same player already owns the parallel route, or
     *     when the double-route rule is violated
     */
    public Result checkClaimable(Player player, int playerCount) {
        for (Route r : routes) {
            if (r.isClaimed() && r.getClaimedBy() == player) {
                return Result.failure("You already own the parallel route on this connection.");
            }
        }

        if (playerCount <= PLAYER_RULE_COUNT) {
            for (Route r : routes) {
                if (r.isClaimed()) {
                    return Result.failure("With " + PLAYER_RULE_COUNT
                            + " or fewer players, the parallel route on this connection cannot be claimed.");
                }
            }
        }

        return Result.ok();
    }

    // getters

    /**
     * @return the first city endpoint
     */
    public City getCity1() {
        return city1;
    }

    /**
     * @return the second city endpoint
     */
    public City getCity2() {
        return city2;
    }

    /**
     * @return the routes linking the two cities
     */
    public List<Route> getRoutes() {
        return routes;
    }
}