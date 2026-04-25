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

    public int getxCoordinate() {
        return xCoordinate;
    }

    public int getyCoordinate() {
        return yCoordinate;
    }
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof City)) return false;
        City other = (City) o;
        return name.equals(other.name);
    }

    @Override
    public int hashCode() {
        return name.hashCode();
    }
}
