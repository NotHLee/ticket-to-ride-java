package cards;

import enums.CardColour;

public class TrainCarCard {

    private final CardColour colour;

    public TrainCarCard(CardColour colour) {
        this.colour = colour;
    }

    public CardColour getColour() {
        return colour;
    }

    public boolean isLocomotive() {
        return colour == CardColour.LOCOMOTIVE;
    }
}