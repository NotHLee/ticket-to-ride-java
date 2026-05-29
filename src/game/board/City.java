package board;

import org.json.JSONObject;

/**
 * Represents a city on the game board.
 *
 * @author Lim Lay Ean
 */
public class City {
    private String name;
    private int xCoordinate;
    private int yCoordinate;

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

    public String getName() {
        return name;
    }

    public int getX() {
        return xCoordinate;
    }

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
