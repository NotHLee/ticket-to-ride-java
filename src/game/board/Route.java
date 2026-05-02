package board;

import actors.Player;
import enums.CardColour;

import java.util.Map;

public abstract class Route {

    private City city1;
    private City city2;
    private int length;
    private Player claimedBy;
    private Connection connection;
    private CardColour colour;
    private boolean wild;


    public Route(City city1, City city2, int length, CardColour colour, Boolean wild ) {
        this.city1 = city1;
        this.city2 = city2;
        this.length = length;
        this.colour = colour;
        this.wild = wild;

    }

    public boolean canClaim(Player player,Map<CardColour,Integer> cardToSpend, int playerCount){
        if (!getConnection().canBeClaimBy(player,playerCount)) return false;


        // check if the player have enough cards go through car to spend
        int totalCards = 0;
        for (int count: cardToSpend.values()){
            totalCards += count;
        }
        if (totalCards != getLength()) return false;
        return true;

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
