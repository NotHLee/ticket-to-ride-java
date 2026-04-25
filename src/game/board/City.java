package board;

public class City {
    private String name;
    private double xCoordinate;
    private double yCoordinate;

    public City(double xCoordinate,double yCoordinate,  String name) {
        this.xCoordinate = xCoordinate;

        this.yCoordinate = yCoordinate;
        this.name = name;
    }
}
