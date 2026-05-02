package factory;

import board.BoardMap;
import board.City;
import board.Connection;
import board.Route;

import enums.CardColour;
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

        cities.put("Regent's Park",      new City(250, 80,  "Regent's Park"));
        cities.put("King's Cross",       new City(480, 80,  "King's Cross"));
        cities.put("Baker Street",       new City(180, 220, "Baker Street"));
        cities.put("The Charterhouse",   new City(530, 220, "The Charterhouse"));
        cities.put("Brick Lane",         new City(730, 180, "Brick Lane"));
        cities.put("British Museum",     new City(340, 280, "British Museum"));
        cities.put("St Paul's",          new City(540, 330, "St Paul's"));
        cities.put("Tower of London",    new City(750, 310, "Tower of London"));
        cities.put("Piccadilly Circus",  new City(230, 390, "Piccadilly Circus"));
        cities.put("Covent Garden",      new City(410, 380, "Covent Garden"));
        cities.put("Globe Theatre",      new City(640, 390, "Globe Theatre"));
        cities.put("Trafalgar Square",   new City(350, 450, "Trafalgar Square"));
        cities.put("Waterloo",           new City(470, 470, "Waterloo"));
        cities.put("Hyde Park",          new City(150, 480, "Hyde Park"));
        cities.put("Buckingham Palace",  new City(270, 540, "Buckingham Palace"));
        cities.put("Big Ben",            new City(390, 540, "Big Ben"));
        cities.put("Elephant & Castle",  new City(570, 550, "Elephant & Castle"));

        return cities;
    }

    private ArrayList<Route> createRoutes(Map<String, City> c) {
        ArrayList<Route> routes = new ArrayList<>();

        addConnection(routes, c.get("Regent's Park"), c.get("Baker Street"), 2, false, CardColour.BLUE);
        addConnection(routes, c.get("Regent's Park"), c.get("King's Cross"), 3, false, CardColour.GREEN);
        addConnection(routes, c.get("Regent's Park"), c.get("British Museum"), 3, false, CardColour.YELLOW);

        addConnection(routes, c.get("Baker Street"), c.get("British Museum"), 4, false, CardColour.ORANGE);
        addConnection(routes, c.get("Baker Street"), c.get("Hyde Park"), 4, false, CardColour.BLACK);

        addConnection(routes, c.get("Baker Street"), c.get("Piccadilly Circus"), 4, true, CardColour.GREY);

        // DOUBLE
        addConnection(routes, c.get("Hyde Park"), c.get("Piccadilly Circus"), 2, true,
                CardColour.GREY, CardColour.GREY);

        // DOUBLE
        addConnection(routes, c.get("Hyde Park"), c.get("Buckingham Palace"), 1, false,
                CardColour.YELLOW, CardColour.ORANGE);

        addConnection(routes, c.get("Buckingham Palace"), c.get("Piccadilly Circus"), 2, false, CardColour.PINK);
        addConnection(routes, c.get("Buckingham Palace"), c.get("Trafalgar Square"), 2, true, CardColour.GREY);
        addConnection(routes, c.get("Buckingham Palace"), c.get("Big Ben"), 2, false, CardColour.GREEN);

        addConnection(routes, c.get("Big Ben"), c.get("Waterloo"), 1, false, CardColour.BLUE);
        addConnection(routes, c.get("Big Ben"), c.get("Elephant & Castle"), 3, false, CardColour.YELLOW);
        addConnection(routes, c.get("Big Ben"), c.get("Trafalgar Square"), 1, true, CardColour.GREY);

        // DOUBLE
        addConnection(routes, c.get("Trafalgar Square"), c.get("Covent Garden"), 1, false,
                CardColour.BLACK, CardColour.PINK);

        // DOUBLE
        addConnection(routes, c.get("Trafalgar Square"), c.get("Piccadilly Circus"), 1, false,
                CardColour.BLUE, CardColour.ORANGE);

        addConnection(routes, c.get("Trafalgar Square"), c.get("Waterloo"), 2, true, CardColour.GREY);

        // DOUBLE
        addConnection(routes, c.get("Covent Garden"), c.get("British Museum"), 1, true,
                CardColour.GREY, CardColour.GREY);

        // DOUBLE
        addConnection(routes, c.get("Covent Garden"), c.get("Piccadilly Circus"), 1, false,
                CardColour.GREEN, CardColour.YELLOW);

        // DOUBLE
        addConnection(routes, c.get("Covent Garden"), c.get("St Paul's"), 3, true,
                CardColour.GREY, CardColour.GREY);

        addConnection(routes, c.get("British Museum"), c.get("Piccadilly Circus"), 2, true, CardColour.GREY);
        addConnection(routes, c.get("British Museum"), c.get("King's Cross"), 2, false, CardColour.BLACK);
        addConnection(routes, c.get("British Museum"), c.get("The Charterhouse"), 4, false, CardColour.BLUE);

        addConnection(routes, c.get("King's Cross"), c.get("The Charterhouse"), 2, false, CardColour.PINK);

        addConnection(routes, c.get("Waterloo"), c.get("Globe Theatre"), 2, false, CardColour.PINK);
        addConnection(routes, c.get("Waterloo"), c.get("Elephant & Castle"), 2, false, CardColour.ORANGE);

        addConnection(routes, c.get("Globe Theatre"), c.get("Tower of London"), 3, true, CardColour.GREY);
        addConnection(routes, c.get("Globe Theatre"), c.get("Elephant & Castle"), 2, false, CardColour.GREEN);

        // DOUBLE
        addConnection(routes, c.get("Globe Theatre"), c.get("St Paul's"), 1, true,
                CardColour.GREY, CardColour.GREY);

        addConnection(routes, c.get("Elephant & Castle"), c.get("Tower of London"), 4, false, CardColour.BLACK);

        // DOUBLE
        addConnection(routes, c.get("St Paul's"), c.get("Tower of London"), 3, false,
                CardColour.PINK, CardColour.YELLOW);

        addConnection(routes, c.get("St Paul's"), c.get("Brick Lane"), 3, false, CardColour.ORANGE);
        addConnection(routes, c.get("St Paul's"), c.get("The Charterhouse"), 1, false, CardColour.BLACK);
        addConnection(routes, c.get("The Charterhouse"), c.get("Brick Lane"), 3, false, CardColour.GREEN);
        addConnection(routes, c.get("Brick Lane"), c.get("Tower of London"), 3, false, CardColour.BLUE);

        return routes;
    }
    private void addConnection(List<Route> routes,
                               City a,
                               City b,
                               int length,
                               boolean isWild,
                               CardColour... colours) {

        List<Route> connectionRoutes = new ArrayList<>();

        for (CardColour colour : colours) {
            Route r = new Route(a, b, length, colour, isWild);
            connectionRoutes.add(r);
        }

        Connection conn = new Connection(a, b, connectionRoutes);

        for (Route r : connectionRoutes) {
            r.setConnection(conn);
            routes.add(r);
        }
    }
}
