package board;

import actors.Player;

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
     * Checks whether a player can claim a route on this connection.
     *
     * @param player      player trying to claim the route
     * @param playerCount number of players in the game
     * @return true if the player can claim a route on this connection
     */
    public boolean canBeClaimBy(Player player, int playerCount) {
        // same player cannot claim more than one route
        for (Route r : routes) {
            if (r.isClaimed() && r.getClaimedBy() == player) {
                return false;
            }
        }

        // if player count is lesser than or equal to 3 then the route beside the claimed route cannot be claimed
        if (playerCount <= PLAYER_RULE_COUNT) {
            for (Route r : routes) {
                if (r.isClaimed()) {
                    return false;
                }
            }
        }
        return true;
    }

    public City getCity1() {
        return city1;
    }

    public City getCity2() {
        return city2;
    }

    public List<Route> getRoutes() {
        return routes;
    }
}
