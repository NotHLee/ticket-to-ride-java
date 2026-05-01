package board;

import actors.Player;
import enums.RouteColour;

import java.awt.*;

public class Route {

    private City city1;
    private City city2;
    private int length;
    private Player claimedBy;
    private RouteColour colour;
    private boolean wild;

    public Route(City city1, City city2, int length, RouteColour colour, Boolean wild ) {
        this.city1 = city1;
        this.city2 = city2;
        this.length = length;
        this.colour = colour;
        this.wild = wild;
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



    public boolean isWild(){
        return wild;
    }

    public void claim(Player player){
        // should they do the checking here for the route?
        claimedBy = player;
    }

    public Player getClaimedBy() {
        return claimedBy;
    }

    public boolean isClaimed(){
        return claimedBy != null;
    }


}
