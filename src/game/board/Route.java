package board;

import actors.Player;
import common.Result;
import enums.CardColour;
import ui.RouteSpaceRenderer;

import java.util.LinkedHashMap;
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
    protected final ColourRule colourRule;
    protected final Map<RouteSpaceRenderer, Integer> rendererMap = new LinkedHashMap<>();

    /**
     * a route constructor
     * @param city1 city one
     * @param city2 city two
     * @param length length between two city
     * @param colour colour of the route
     * @param colourRule strategy that decides what cards may pay the route's colour spaces
     */
    public Route(City city1, City city2, int length, CardColour colour, ColourRule colourRule) {
        this.city1 = city1;
        this.city2 = city2;
        this.length = length;
        this.colour = colour;
        this.colourRule = colourRule;
    }

    /**
     * Template method: enforces the connection rule that applies to every
     * route type, then delegates card validation to the subclass. Final so
     * subtypes cannot skip the connection check.
     *
     * @param player player claiming the route
     * @param cardToSpend cards the player is offering
     * @param playerCount number of players in the game
     * @return a success {@link Result} if the claim is legal, otherwise a failure
     *     carrying the reason it was rejected (parallel-route rule, wrong card
     *     count, wrong colour, missing locomotives, etc.)
     */
    public final Result checkClaim(Player player, Map<CardColour, Integer> cardToSpend, int playerCount) {
        Result connectionResult = connection.checkClaimable(player, playerCount);
        if (!connectionResult.isSuccess()) {
            return connectionResult;
        }
        return validateClaimCards(player, cardToSpend, playerCount);
    }

    /**
     * Validates the cards used to claim the route. Implemented by each route
     * subclass since the rules differ per type.
     *
     * @param player player claiming the route
     * @param cardToSpend cards used to claim the route
     * @param playerCount number of players in the game
     * @return a success {@link Result} if the cards are a valid payment,
     *     otherwise a failure carrying the reason
     */
    protected abstract Result validateClaimCards(Player player, Map<CardColour, Integer> cardToSpend, int playerCount);

    /**
     * Initialize renderer to display the spaces of a route
     */
    protected abstract void initRenderer();

    /**
     * Helper for subclasses whose total card spend must equal route length.
     */
    protected final int totalCards(Map<CardColour, Integer> cardToSpend) {
        int total = 0;
        for (int count : cardToSpend.values()) total += count;
        return total;
    }

    /**
     * Check whether this route is claimed by a player
     *
     * @return true if route is claimed, else false
     */
    public boolean isClaimed(){
        return claimedBy != null;
    }

    /**
     * Claim the route for the player
     *
     * @param player Player performing the claim route action
     */
    public void claim(Player player){
        claimedBy = player;
    }

    /**
     * Returns the score for the claimed route
     *
     * @param route Route being claimed
     * @return score of the route
     */
    public static int getRouteScore(Route route) {
        return switch (route.getLength()){
            case 1 -> 1;
            case 2 -> 2;
            case 3 -> 4;
            case 4 -> 7;
            case 5 -> 10;
            case 6 -> 15;
            default -> 0;
        };
    }

    // getter methods

    /**
     * @return the first city endpoint
     */
    public City getCity1() {
        return city1;
    }

    /**
     * @return the second city endpoint
     */
    public City getCity2() {
        return city2;
    }

    /**
     * @return the number of spaces on the route
     */
    public int getLength() {
        return length;
    }

    /**
     * @return the route's colour
     */
    public CardColour getColour() {
        return colour;
    }

    /**
     * @return the player who claimed this route, or {@code null} if unclaimed
     */
    public Player getClaimedBy() {
        return claimedBy;
    }

    /**
     * @return the renderers for this route's spaces, keyed by how many spaces each one draws
     */
    public Map<RouteSpaceRenderer, Integer> getRendererMap() { return rendererMap;}

    // setter

    /**
     * Sets the connection this route belongs to.
     *
     * @param connection the connection grouping this route with any parallel routes
     */
    public void setConnection(Connection connection) { this.connection = connection;}

}
