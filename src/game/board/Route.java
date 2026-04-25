package board;

import actors.Player;
import enums.RouteColour;

public class Route {

    private City city1;
    private City city2;
    private int length;
    private Player claimedBy;
    private RouteColour colour;

    public Route(City city1, City city2, int length,RouteColour colour ) {
        this.city1 = city1;
        this.city2 = city2;
        this.length = length;
        this.colour = colour;
    }

    public City getCity1() {
        return city1;
    }

    public City getCity2() {
        return city2;
    }

    public int getLength() {
        return length;
    }

    public RouteColour getColour() {
        return colour;
    }

    public void claim(Player player){
        // should they do the checking here for the route?
        claimedBy = player;
    }

    public boolean isClaimed(){
        return claimedBy != null;
    }

    public int getLength() {
        return this.length;
    }

}
