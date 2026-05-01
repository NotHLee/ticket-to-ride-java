package cards;

import enums.CardColour;
import enums.RouteColour;

public class TrainCarCard {

    private final RouteColour colour;
    private boolean isLocomotive;

    public TrainCarCard(RouteColour colour,boolean isLocomotive) {
        this.colour = colour;
        this.isLocomotive = isLocomotive;
    }

    public RouteColour getColour() {
        return colour;
    }

    public boolean isLocomotive() {
        return isLocomotive;
    }
}