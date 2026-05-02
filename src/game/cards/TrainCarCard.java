package cards;

import enums.CardColour;

public class TrainCarCard {

    private final CardColour colour;
    private boolean isLocomotive;

    public TrainCarCard(CardColour colour, boolean isLocomotive) {
        this.colour = colour;
        this.isLocomotive = isLocomotive;
    }

    public CardColour getColour() {
        return colour;
    }

    public boolean isLocomotive() {
        return isLocomotive;
    }
}