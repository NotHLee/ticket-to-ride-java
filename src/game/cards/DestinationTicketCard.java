package cards;

import board.City;

public class DestinationTicketCard {

    private int points;
    private boolean completed = false;
    private City cityOne;
    private City cityTwo;

    public DestinationTicketCard(City cityTwo, City cityOne, int points) {
        this.cityTwo = cityTwo;
        this.cityOne = cityOne;
        this.points = points;
    }

    public int getPoints() {
        return this.points;
    }

    public boolean isCompleted() {
        return completed;
    }

    public City getCityOne() {
        return cityOne;
    }

    public City getCityTwo() {
        return cityTwo;
    }

    public void setCompleted() {
        this.completed = !completed;
    }

    @Override
    public String toString() {
        return cityOne.getName()+" -> "+cityTwo.getName()+ " ("+points+" points)";
    }
}
