package board;

import actors.Player;

import java.util.ArrayList;

/**
 * A class to represent the board map.
 * @author Lim Lay Ean
 */
public class BoardMap {

    private final ArrayList<City> cities;
    private final ArrayList<Route> routes;

    private final ArrayList<BoardMapListener> boardMapListeners = new ArrayList<>();

    /**
     * Constructs a board map.
     *
     * @param cities list of cities in the board map
     * @param routes list of routes in the board map
     */
    public BoardMap(ArrayList<City> cities, ArrayList<Route> routes) {
        this.cities = cities;
        this.routes = routes;
    }

    /**
     * Claims a route for a player.
     *
     * @param route  route that is claimed
     * @param player the player that claimed the route
     */
    public void claimRoute(Route route, Player player) {
        route.claim(player);
        notifyListeners();
    }

    /**
     * Notifies listeners of board map changes.
     */
    private void notifyListeners() {
        for (BoardMapListener listener : boardMapListeners) {
            listener.onMapChange(this);
        }
    }

    /**
     * Adds a listener to the board map.
     *
     * @param listener listener to be added
     */
    public void addListener(BoardMapListener listener) {
        boardMapListeners.add(listener);
    }

    /**
     * Returns a city by name.
     *
     * @param name name of the city
     * @return city object, or null if not found
     */
    public City getCityByName(String name) {
        for (City city : cities) {
            if (city.getName().equals(name)) {
                return city;
            }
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
