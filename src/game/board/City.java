package board;

import org.json.JSONObject;

/**
 * Represents a city on the game board.
 *
 * @author Lim Lay Ean
 */
public class City {
    private final String name;
    private final int xCoordinate;
    private final int yCoordinate;

    /**
     * Constructs a city.
     *
     * @param xCoordinate x coordinate of the city
     * @param yCoordinate y coordinate of the city
     * @param name        name of the city
     */
    public City(int xCoordinate, int yCoordinate, String name) {
        this.xCoordinate = xCoordinate;
        this.yCoordinate = yCoordinate;
        this.name = name;
    }

    /**
     * @return the city's name
     */
    public String getName() {
        return name;
    }

    /**
     * @return the city's x coordinate
     */
    public int getX() {
        return xCoordinate;
    }

    /**
     * @return the city's y coordinate
     */
    public int getY() {
        return yCoordinate;
    }

    /**
     * Builds a city from its JSON representation. Expected shape:
     * <pre>{ "name": "...", "x": "...", "y": "..." }</pre>
     *
     * @param json JSON object for one ticket
     * @return a new City
     */
    public static City fromJson(JSONObject json) {
        String name = json.getString("name");
        int x = json.getInt("x");
        int y = json.getInt("y");
        return new City(x, y, name);
    }

}
