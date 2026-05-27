package board;

import actors.Player;
import enums.CardColour;

import java.util.Map;

/**
 * Abstract base class representing a route between two cities.
 */
public abstract class Route {

    protected final City city1;
    protected final City city2;
    protected final int length;
    protected Player claimedBy;
    protected Connection connection;
    protected final CardColour colour;

    /**
     * a route constructor
     * @param city1 city one
     * @param city2 city two
     * @param length length between two city
     * @param colour colour of the route
     */
    public Route(City city1, City city2, int length, CardColour colour) {
        this.city1 = city1;
        this.city2 = city2;
        this.length = length;
        this.colour = colour;


    }

    /**
     * a method to check if the player has the right amount of cards to claim the route
     * @param player player claiming the route
     * @param cardToSpend card use to claim the route
     * @param playerCount number of player in the game
     * @return boolean
     */
    public boolean canClaim(Player player,Map<CardColour,Integer> cardToSpend, int playerCount){

        // Route might be a double route, so it depends on number of players on whether this is claimable
        if (!getConnection().canBeClaimBy(player,playerCount)) return false;

        // Check if the player has the correct number of cards to spend.
        int totalCards = 0;
        for (int count: cardToSpend.values()){
            totalCards += count;
        }
        return totalCards == getLength();
    }


    public void setConnection(Connection connection) {
        this.connection = connection;
    }
    public boolean isClaimed(){
        return claimedBy != null;
    }

    public void claim(Player player){
        // should they do the checking here for the route?
        claimedBy = player;
    }

    // getter methods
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


    public Player getClaimedBy() {
        return claimedBy;
    }


    public Connection getConnection(){
        return connection;
    }


}
