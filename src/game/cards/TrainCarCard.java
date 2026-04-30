package cards;

import java.awt.*;

public class TrainCarCard {
    private final Color color;
    private final boolean isLocomotive;

    public TrainCarCard(Color colour) {
        this.color = colour;
        this.isLocomotive = false;
    }

    public TrainCarCard(Color colour, boolean isWildCard) {
        this.color = colour;
        this.isLocomotive = isWildCard;
    }

    public Color getColour() {
        return color;
    }

    public boolean isLocomotive() {
        return isLocomotive;
    }
}
