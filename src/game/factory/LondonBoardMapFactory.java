package factory;

import board.BoardMap;
import board.City;
import board.Route;
import enums.RouteColour;
import interfaces.BoardMapFactory;

import java.util.*;

public class LondonBoardMapFactory implements BoardMapFactory {

    public LondonBoardMapFactory() {
    }

    @Override
    public BoardMap createBoardMap() {
        Map<String, City> city = createCities();

        ArrayList <City> cityList = new ArrayList<>(city.values());
        ArrayList <Route> routes = createRoutes(city);

        BoardMap map = new BoardMap(cityList,routes);

        
        return map;
    }

    private Map<String, City> createCities(){
        Map<String, City> cities = new HashMap<>();

        cities.put("Baker Street", new City(1,2,"Baker Street"));
        cities.put("Big Ben", new City(1,3,"Big Ben"));
        cities.put("Brick Lane", new City(1,4,"Brick Lane"));
        cities.put("British Museum", new City(3,4,"Buckingham Palace"));
        cities.put("Buckingham Palace", new City(1,4,"Hyde Park"));
        cities.put("Covent Garden", new City(1,4,"Covent Garden"));
        cities.put("Elephant & Castle", new City(1,4,"Elephant & Castle"));
        cities.put("Globe Theatre", new City(1,4,"Globe Theatre"));
        cities.put("Hyde Park", new City(1,4,"Hyde Park"));
        cities.put("King's Cross", new City(1,4,"King's Cross"));
        cities.put("Piccadilly Circus", new City(1,4,"Piccadilly Circus"));
        cities.put("Regent's Park", new City(1,4,"Regent's Park"));
        cities.put("St Paul's", new City(1,4,"St Paul's"));
        cities.put("The Charterhouse", new City(1,4,"The Charterhouse"));
        cities.put("Tower of London", new City(1,4,"Tower of London"));
        cities.put("Trafalgar Square", new City(1,4,"Trafalgar Square"));
        cities.put("Waterloo", new City(1,4,"Waterloo"));

        return cities;
    }

    private ArrayList<Route> createRoutes(Map<String,City> c){
        ArrayList<Route> routes = new ArrayList<>();

        routes.add(new Route(c.get("Regent's Park"), c.get("Baker Street"), 2, RouteColour.BLUE));
        routes.add(new Route(c.get("Regent's Park"), c.get("King's Cross"), 3, RouteColour.GREEN)); // ASSUME
        routes.add(new Route(c.get("Regent's Park"), c.get("British Museum"), 3, RouteColour.YELLOW));
        routes.add(new Route(c.get("Baker Street"), c.get("British Museum"), 4, RouteColour.ORANGE));
        routes.add(new Route(c.get("Baker Street"), c.get("Hyde Park"), 4  , RouteColour.BLACK));
        routes.add(new Route(c.get("Baker Street"), c.get("Piccadilly Circus"), 4, RouteColour.GREY));
        routes.add(new Route(c.get("Hyde Park"), c.get("Piccadilly Circus"), 2, RouteColour.GREY));
        routes.add(new Route(c.get("Hyde Park"), c.get("Piccadilly Circus"), 2, RouteColour.GREY));
        routes.add(new Route(c.get("Hyde Park"), c.get("Buckingham Place"), 1, RouteColour.YELLOW));
        routes.add(new Route(c.get("Hyde Park"), c.get("Buckingham Place"), 1, RouteColour.ORANGE));
        routes.add(new Route(c.get("Buckingham Place"), c.get("Piccadilly Circus"), 2, RouteColour.PINK));
        routes.add(new Route(c.get("Buckingham Place"), c.get("Trafalgar Square"), 2, RouteColour.GREY));
        routes.add(new Route(c.get("Buckingham Place"), c.get("Big Ben"), 2, RouteColour.GREEN));
        routes.add(new Route(c.get("Big Ben"), c.get("Waterloo"), 1, RouteColour.BLUE));
        routes.add(new Route(c.get("Big Ben"), c.get("Elephant & Castle"), 3, RouteColour.YELLOW));
        routes.add(new Route(c.get("Big Ben"), c.get("Trafalgar Square"), 1, RouteColour.GREY));
        routes.add(new Route(c.get("Trafalgar Square"), c.get("Covent Garden"), 1, RouteColour.BLACK));
        routes.add(new Route(c.get("Trafalgar Square"), c.get("Covent Garden"), 1, RouteColour.PINK));
        routes.add(new Route(c.get("Trafalgar Square"), c.get("Piccadilly Circus"), 1, RouteColour.BLUE));
        routes.add(new Route(c.get("Trafalgar Square"), c.get("Piccadilly Circus"), 1, RouteColour.ORANGE));
        routes.add(new Route(c.get("Trafalgar Square"), c.get("Waterloo"), 2, RouteColour.GREY));
        routes.add(new Route(c.get("Covent Garden"), c.get("British Museum"), 1, RouteColour.GREY));
        routes.add(new Route(c.get("Covent Garden"), c.get("British Museum"), 1, RouteColour.GREY));
        routes.add(new Route(c.get("Covent Garden"), c.get("Piccadilly Circus"), 1, RouteColour.GREEN));
        routes.add(new Route(c.get("Covent Garden"), c.get("Piccadilly Circus"), 1, RouteColour.YELLOW));
        routes.add(new Route(c.get("Covent Garden"), c.get("St Paul's"), 3, RouteColour.GREY));
        routes.add(new Route(c.get("Covent Garden"), c.get("St Paul's"), 3, RouteColour.GREY));
        routes.add(new Route(c.get("British Museum"), c.get("Piccadilly Circus"), 2, RouteColour.GREY));
        routes.add(new Route(c.get("British Museum"), c.get("King's Cross"), 2, RouteColour.BLACK));
        routes.add(new Route(c.get("British Museum"), c.get("The Charterhouse"), 4, RouteColour.BLUE));
        routes.add(new Route(c.get("King Cross"), c.get("The Charterhouse"), 2, RouteColour.PINK));
        routes.add(new Route(c.get("Waterloo"), c.get("Globe Theatre"), 2, RouteColour.PINK));
        routes.add(new Route(c.get("Waterloo"), c.get("Elephant & Castle"), 2, RouteColour.ORANGE));
        routes.add(new Route(c.get("Globe Theatre"), c.get("Tower of London"), 3, RouteColour.GREY));
        routes.add(new Route(c.get("Globe Theatre"), c.get("Elephant & Castle"), 2, RouteColour.GREEN));
        routes.add(new Route(c.get("Globe Theatre"), c.get("St Paul's"), 1, RouteColour.GREY));
        routes.add(new Route(c.get("Globe Theatre"), c.get("St Paul's"), 1, RouteColour.GREY));
        routes.add(new Route(c.get("Elephant & Castle"), c.get("Tower of London"), 4, RouteColour.BLACK));

        routes.add(new Route(c.get("St Paul's"), c.get("Tower of London"), 3, RouteColour.PINK));
        routes.add(new Route(c.get("St Paul's"), c.get("Tower of London"), 3, RouteColour.YELLOW));
        routes.add(new Route(c.get("St Paul's"), c.get("Brick Lane"), 3, RouteColour.ORANGE));
        routes.add(new Route(c.get("St Paul's"), c.get("The Charterhouse"), 1, RouteColour.BLACK));
        routes.add(new Route(c.get("The Charterhouse"), c.get("Brick Lane"), 3, RouteColour.GREEN));
        routes.add(new Route(c.get("Brick Lane"), c.get("Tower of London"), 3, RouteColour.BLUE));

        return routes;




    }
}
