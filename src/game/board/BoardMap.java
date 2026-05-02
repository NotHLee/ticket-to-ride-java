package board;

import actors.Player;
import listeners.BoardMapListener;

import java.util.ArrayList;

public class BoardMap {

    private final ArrayList<City> cities;
    private final ArrayList<Route> routes;

    private final ArrayList<BoardMapListener> boardMapListeners = new ArrayList<>();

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
