package board;

import actions.exceptions.ClaimRouteException;
import actors.Player;
import enums.CardColour;
import org.json.JSONObject;
import ui.RouteSpaceRenderer;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Abstract base class representing a route between two cities.
 */
public abstract class Route {

    /**
     * Each Route subclass exposes a static factory method matching this
     * signature and registers it with {@link RouteJSONParser}.
     * Generic so the parser preserves the concrete subtype without casts,
     * and so adding a new subtype is a one-line registry entry.
     */
    @FunctionalInterface
    public interface JsonFactory<R extends Route> {
        R fromJson(JSONObject routeJson, City city1, City city2);
    }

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
     * @throws ClaimRouteException with a specific subtype describing why the claim
     *     was rejected (parallel-route rule, wrong card count, wrong colour, missing
     *     locomotives, etc.)
     */
    public final void checkClaim(Player player, Map<CardColour, Integer> cardToSpend, int playerCount)
            throws ClaimRouteException {
        connection.checkClaimable(player, playerCount);
        validateClaimCards(player, cardToSpend, playerCount);
    }

    /**
     * Validates the cards used to claim the route. Implemented by each route
     * subclass since the rules differ per type. Implementations must throw a
     * specific {@link ClaimRouteException} subclass on failure.
     *
     * @param player player claiming the route
     * @param cardToSpend cards used to claim the route
     * @param playerCount number of players in the game
     */
    protected abstract void validateClaimCards(Player player, Map<CardColour, Integer> cardToSpend, int playerCount)
            throws ClaimRouteException;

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

    public boolean isClaimed(){
        return claimedBy != null;
    }

    public void claim(Player player){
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

    public Map<RouteSpaceRenderer, Integer> getRendererMap() { return rendererMap;}

    // setter
    public void setConnection(Connection connection) { this.connection = connection;}

}
