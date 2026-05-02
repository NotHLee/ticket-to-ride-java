package board;

import actors.Player;

import java.util.List;

public class Connection {

    private final City city1;
    private final City city2;
    private final List<Route> routes;
    private static final int playerRuleCount =3;

    public Connection(City city1, City city2, List<Route> routes) {
        this.city1 = city1;
        this.city2 = city2;
        this.routes = routes;
    }

    public boolean canBeClaimBy(Player player, int playerCount){

        // same player cannot claim more than one route
        for (Route r: routes){
            if (r.isClaimed()&& r.getClaimedBy()==player){
                return false;
            }

        }

        if(playerCount <= playerRuleCount){
            for(Route r: routes){
                if (r.isClaimed()) return false;
            }
        }
        return true;
    }

    public List<Route> getRoutes(){
        return routes;
    }
}
