package board;

public class City {
    private String name;
    private int xCoordinate;
    private int yCoordinate;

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
