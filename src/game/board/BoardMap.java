package board;

import java.util.ArrayList;

public class BoardMap {

    private ArrayList<City> cities;
    private ArrayList<Route> routes;

    public BoardMap(ArrayList<City> listCity, ArrayList<Route> listRoute){
        this.cities = listCity;
        this.routes = listRoute;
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

    public ArrayList<City> getCities() {
        return cities;
    }

    public ArrayList<Route> getRoutes() {
        return routes;
    }
}
