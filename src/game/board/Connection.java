package board;

import actors.Player;

import java.util.List;

/**
 * A class that represent a connection between two cities
 * @author Lim Lay Ean
 */
public class Connection {

    private final City city1;
    private final City city2;
    private final List<Route> routes;
    // if game equal or lesser than 3 player
    // then double route cannot be used
    private static final int PLAYER_RULE_COUNT =3;

    /**
     * a constructor for connection class
     * @param city1
     * @param city2
     * @param routes routes that are connectes between the two cities
     */
    public Connection(City city1, City city2, List<Route> routes) {
        this.city1 = city1;
        this.city2 = city2;
        this.routes = routes;
    }

    /**
     * check if the route can be claim by this particular player
     * @param player player trying to claim the route
     * @param playerCount number of player in the game
     * @return boolean
     */
    public boolean canBeClaimBy(Player player, int playerCount){

        // same player cannot claim more than one route
        for (Route r: routes){
            if (r.isClaimed()&& r.getClaimedBy()==player){
                return false;
            }

        }

        if(playerCount <= PLAYER_RULE_COUNT){
            for(Route r: routes){
                if (r.isClaimed()) return false;
            }
        }
        return true;
    }


}
