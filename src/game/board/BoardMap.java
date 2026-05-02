package board;

import actors.Player;
import listeners.BoardMapListener;

import java.util.ArrayList;

/**
 * A class to represent the board map
 * @author Lim Lay Ean
 */
public class BoardMap {

    private final ArrayList<City> cities;
    private final ArrayList<Route> routes;

    private final ArrayList<BoardMapListener> boardMapListeners = new ArrayList<>();

    /**
     * constructor for board map
     * @param listCity list of cities in the board map
     * @param listRoute list of routes in the board map
     */
    public BoardMap(ArrayList<City> listCity, ArrayList<Route> listRoute){
        this.cities = listCity;
        this.routes = listRoute;
    }

    /**
     * a method to claim route
     * @param route route that is claim
     * @param player the player that claimed the route
     */
    public void claimRoute(Route route, Player player){
        route.claim(player);
        notifyListeners();
    }

    /**
     * a method to notify all the listeners to update the ui
     */
    private void notifyListeners(){
        for (BoardMapListener l: boardMapListeners){
            l.onMapChange(this);
        }
    }

    /**
     * add listener into the listener list
     * @param listener listener to be added
     */
    public void addListener(BoardMapListener listener){
        boardMapListeners.add(listener);
    }

    /**
     * getter method for city
     * @param name name of the city
     * @return city object
     */
    public City getCityByName(String name){
        for (City city: cities){
            if (city.getName().equals(name)) return city;
        }
        return null;
    }

    public ArrayList<City> getCities() {
        return cities;
    }

    public ArrayList<Route> getRoutes() {
        return routes;
    }
}
