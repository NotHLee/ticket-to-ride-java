package board;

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
     * @param cardToSpend card used to claim the route
     * @param playerCount number of players in the game
     * @return true if the route may be claimed with this payment
     */
    public final boolean canClaim(Player player, Map<CardColour, Integer> cardToSpend, int playerCount) {
        // Route might be a double route, so it depends on number of players on whether this is claimable
        if (!connection.canBeClaimBy(player, playerCount)) return false;
        return validateClaimCards(player, cardToSpend, playerCount);
    }

    /**
     * Validates the cards used to claim the route. It should be implemented
     * by each route subclass as the rules are different for every route.
     *
     * @param player player claiming the route
     * @param cardToSpend card use to claim the route
     * @param playerCount number of player in the game
     * @return boolean
     */
    protected abstract boolean validateClaimCards(Player player, Map<CardColour, Integer> cardToSpend, int playerCount);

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
