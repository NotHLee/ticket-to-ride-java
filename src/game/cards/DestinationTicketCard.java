package cards;

import board.City;
import decks.DestinationTicketCardDeck;
import interfaces.DestinationDeckFactory;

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

}
