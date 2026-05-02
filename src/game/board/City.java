package board;

/**
 * A class that represent a city
 * @author Lim Lay Ean
 */
public class City {
    private String name;
    private int xCoordinate;
    private int yCoordinate;

    /**
     * constructor for city
     * @param xCoordinate x coordinate of the city
     * @param yCoordinate y coordinate of the city
     * @param name name of the city
     */
    public City(int xCoordinate,int yCoordinate,  String name) {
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

}
