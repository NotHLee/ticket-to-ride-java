package cards;

import board.City;
import org.json.JSONObject;

import java.util.function.Function;

/**
 * Represents a destination ticket card that awards points if the player connects two cities.
 * The ticket is completed when the two cities are connected by the player's claimed routes.
 *
 * @author Lim Lay Ean
 */
public class DestinationTicketCard {

    private final int points;
    private boolean completed = false;
    private final City cityOne;
    private final City cityTwo;

    /**
     * Constructs a destination ticket card.
     *
     * @param cityTwo the second city on this ticket
     * @param cityOne the first city on this ticket
     * @param points  point value when this ticket is completed
     */
    public DestinationTicketCard(City cityTwo, City cityOne, int points) {
        this.cityTwo = cityTwo;
        this.cityOne = cityOne;
        this.points = points;
    }

    /**
     * Builds a destination ticket from its JSON representation. Expected shape:
     * <pre>{ "city1": "...", "city2": "...", "points": N }</pre>
     *
     * @param ticketJson JSON object for one ticket
     * @param cityLookup resolves city names to City instances
     * @return a new DestinationTicketCard
     */
    public static DestinationTicketCard fromJson(JSONObject ticketJson, Function<String, City> cityLookup) {
        City cityOne = cityLookup.apply(ticketJson.getString("city1"));
        City cityTwo = cityLookup.apply(ticketJson.getString("city2"));
        int points = ticketJson.getInt("points");
        return new DestinationTicketCard(cityOne, cityTwo, points);
    }

    /**
     * Returns whether this destination ticket has been completed.
     *
     * @return true if the ticket is completed
     */
    public boolean isCompleted() {
        return completed;
    }

    /**
     * Sets the completion state for this destination ticket.
     *
     * @param isCompleted true if the ticket is completed
     */
    public void setCompleted(boolean isCompleted) {
        completed = isCompleted;
    }

    /**
     * Returns the number of points this destination ticket is worth.
     *
     * @return ticket point value
     */
    public int getPoints() {
        return this.points;
    }

    /**
     * Returns the first city on this destination ticket.
     *
     * @return first city
     */
    public City getCityOne() {
        return cityOne;
    }

    /**
     * Returns the second city on this destination ticket.
     *
     * @return second city
     */
    public City getCityTwo() {
        return cityTwo;
    }

    @Override
    public String toString() {
        return cityOne.getName() + " -> " + cityTwo.getName() + " (" + points + " points)";
    }
}
