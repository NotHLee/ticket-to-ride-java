package factory;

import board.BoardMap;
import board.City;
import board.Route;

import enums.RouteColour;
import interfaces.BoardMapFactory;

import java.awt.*;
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

    private ArrayList<Route> createRoutes(Map<String,City> c){
        ArrayList<Route> routes = new ArrayList<>();

        routes.add(new Route(c.get("Regent's Park"), c.get("Baker Street"), 2, RouteColour.BLUE,false));
        routes.add(new Route(c.get("Regent's Park"), c.get("King's Cross"), 3, RouteColour.GREEN,false)); // ASSUME
        routes.add(new Route(c.get("Regent's Park"), c.get("British Museum"), 3, RouteColour.YELLOW,false));
        routes.add(new Route(c.get("Baker Street"), c.get("British Museum"), 4, RouteColour.ORANGE,false));
        routes.add(new Route(c.get("Baker Street"), c.get("Hyde Park"), 4  , RouteColour.BLACK,false));
        routes.add(new Route(c.get("Baker Street"), c.get("Piccadilly Circus"), 4, RouteColour.GREY,true));
        routes.add(new Route(c.get("Hyde Park"), c.get("Piccadilly Circus"), 2, RouteColour.GREY,true));
        routes.add(new Route(c.get("Hyde Park"), c.get("Piccadilly Circus"), 2, RouteColour.GREY,true));
        routes.add(new Route(c.get("Hyde Park"), c.get("Buckingham Palace"), 1, RouteColour.YELLOW,false));
        routes.add(new Route(c.get("Hyde Park"), c.get("Buckingham Palace"), 1, RouteColour.ORANGE,false));
        routes.add(new Route(c.get("Buckingham Palace"), c.get("Piccadilly Circus"), 2, RouteColour.PINK,false));
        routes.add(new Route(c.get("Buckingham Palace"), c.get("Trafalgar Square"), 2, RouteColour.GREY,true));
        routes.add(new Route(c.get("Buckingham Palace"), c.get("Big Ben"), 2, RouteColour.GREEN,false));
        routes.add(new Route(c.get("Big Ben"), c.get("Waterloo"), 1, RouteColour.BLUE,false));
        routes.add(new Route(c.get("Big Ben"), c.get("Elephant & Castle"), 3, RouteColour.YELLOW,false));
        routes.add(new Route(c.get("Big Ben"), c.get("Trafalgar Square"), 1, RouteColour.GREY,true));
        routes.add(new Route(c.get("Trafalgar Square"), c.get("Covent Garden"), 1, RouteColour.BLACK,false));
        routes.add(new Route(c.get("Trafalgar Square"), c.get("Covent Garden"), 1, RouteColour.PINK,false));
        routes.add(new Route(c.get("Trafalgar Square"), c.get("Piccadilly Circus"), 1, RouteColour.BLUE,false));
        routes.add(new Route(c.get("Trafalgar Square"), c.get("Piccadilly Circus"), 1, RouteColour.ORANGE,false));
        routes.add(new Route(c.get("Trafalgar Square"), c.get("Waterloo"), 2, RouteColour.GREY,true));
        routes.add(new Route(c.get("Covent Garden"), c.get("British Museum"), 1, RouteColour.GREY,true));
        routes.add(new Route(c.get("Covent Garden"), c.get("British Museum"), 1, RouteColour.GREY,true));
        routes.add(new Route(c.get("Covent Garden"), c.get("Piccadilly Circus"), 1, RouteColour.GREEN,false));
        routes.add(new Route(c.get("Covent Garden"), c.get("Piccadilly Circus"), 1, RouteColour.YELLOW,false));
        routes.add(new Route(c.get("Covent Garden"), c.get("St Paul's"), 3, RouteColour.GREY,true));
        routes.add(new Route(c.get("Covent Garden"), c.get("St Paul's"), 3, RouteColour.GREY,true));
        routes.add(new Route(c.get("British Museum"), c.get("Piccadilly Circus"), 2, RouteColour.GREY,true));
        routes.add(new Route(c.get("British Museum"), c.get("King's Cross"), 2, RouteColour.BLACK,false));
        routes.add(new Route(c.get("British Museum"), c.get("The Charterhouse"), 4, RouteColour.BLUE,false));
        routes.add(new Route(c.get("King's Cross"), c.get("The Charterhouse"), 2, RouteColour.PINK,false));
        routes.add(new Route(c.get("Waterloo"), c.get("Globe Theatre"), 2, RouteColour.PINK,false));
        routes.add(new Route(c.get("Waterloo"), c.get("Elephant & Castle"), 2, RouteColour.ORANGE,false));
        routes.add(new Route(c.get("Globe Theatre"), c.get("Tower of London"), 3, RouteColour.GREY,true));
        routes.add(new Route(c.get("Globe Theatre"), c.get("Elephant & Castle"), 2, RouteColour.GREEN,false));
        routes.add(new Route(c.get("Globe Theatre"), c.get("St Paul's"), 1, RouteColour.GREY,true));
        routes.add(new Route(c.get("Globe Theatre"), c.get("St Paul's"), 1, RouteColour.GREY,true));
        routes.add(new Route(c.get("Elephant & Castle"), c.get("Tower of London"), 4, RouteColour.BLACK,false));

        routes.add(new Route(c.get("St Paul's"), c.get("Tower of London"), 3, RouteColour.PINK,false));
        routes.add(new Route(c.get("St Paul's"), c.get("Tower of London"), 3, RouteColour.YELLOW,false));
        routes.add(new Route(c.get("St Paul's"), c.get("Brick Lane"), 3, RouteColour.ORANGE,false));
        routes.add(new Route(c.get("St Paul's"), c.get("The Charterhouse"), 1, RouteColour.BLACK,false));
        routes.add(new Route(c.get("The Charterhouse"), c.get("Brick Lane"), 3, RouteColour.GREEN,false));
        routes.add(new Route(c.get("Brick Lane"), c.get("Tower of London"), 3, RouteColour.BLUE,false));

        return routes;




    }
}
