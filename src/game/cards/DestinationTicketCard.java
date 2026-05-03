package cards;

import actors.Player;
import board.City;

/**
 * A class that represent Destination Ticket card
 * @author Lim Lay Ean
 */
public class DestinationTicketCard {

    private int points;
    private boolean completed = false;
    private City cityOne;
    private City cityTwo;

    /**
     * a constructor for destination ticket card
     * @param cityTwo
     * @param cityOne
     * @param points points the destination car holds
     */
    public DestinationTicketCard(City cityTwo, City cityOne, int points) {
        this.cityTwo = cityTwo;
        this.cityOne = cityOne;
        this.points = points;
    }

    public boolean isCompleted() {

        return completed;
    }

    public void setCompleted(boolean isCompleted){
        completed = isCompleted;
    }


    // getter methods
    public int getPoints() {
        return this.points;
    }



    public City getCityOne() {
        return cityOne;
    }

    public City getCityTwo() {
        return cityTwo;
    }



    @Override
    public String toString() {
        return cityOne.getName()+" -> "+cityTwo.getName()+ " ("+points+" points)";
    }
}
