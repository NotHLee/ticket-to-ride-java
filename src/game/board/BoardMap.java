package board;

import actors.Player;
import interfaces.listeners.BoardMapListener;

import java.util.ArrayList;

public class BoardMap {

    private ArrayList<City> cities;
    private ArrayList<Route> routes;

    private ArrayList<BoardMapListener> boardMapListeners = new ArrayList<>();

    public BoardMap(ArrayList<City> listCity, ArrayList<Route> listRoute){
        this.cities = listCity;
        this.routes = listRoute;
    }

    public void claimRoute(Route route, Player player){
        route.claim(player);
        notifyListeners();
    }


    private void notifyListeners(){
        for (BoardMapListener l: boardMapListeners){
            l.onMapChange(this);
        }
    }

    public void addListener(BoardMapListener listener){
        boardMapListeners.add(listener);
    }

    public ArrayList<Route> getAvailableRoutes(){

        ArrayList<Route> availableRoute = new ArrayList<>();
        for (Route route : routes) {
            if (route.isClaimed()) {
                availableRoute.add(route);
            }

        }
        return availableRoute;
    }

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
