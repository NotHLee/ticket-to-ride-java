package board;

import actors.Player;
import enums.CardColour;

public class Route {

    private City city1;
    private City city2;
    private int length;
    private Player claimedBy;
    private CardColour colour;
    private boolean wild;
    private Connection connection;

    public Route(City city1, City city2, int length, CardColour colour, Boolean wild ) {
        this.city1 = city1;
        this.city2 = city2;
        this.length = length;
        this.colour = colour;
        this.wild = wild;
    }

    public void setConnection(Connection connection) {
        this.connection = connection;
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

    public CardColour getColour() {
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

    public Connection getConnection(){
        return connection;
    }


}
