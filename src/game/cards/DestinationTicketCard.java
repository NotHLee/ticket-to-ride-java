package cards;

import board.City;

/**
 * Represents a destination ticket card that awards points if the player connects two cities.
 * The ticket is completed when the two cities are connected by the player's claimed routes.
 *
 * @author Lim Lay Ean
 */
public class DestinationTicketCard {

    private int points;
    private boolean completed = false;
    private City cityOne;
    private City cityTwo;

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
