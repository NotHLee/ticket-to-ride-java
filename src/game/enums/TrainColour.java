package enums;

import java.awt.Color;

/**
 * Represents the available colours for player train car pieces on the board.
 *
 * @author Look Wing Yan
 */
public enum TrainColour {
    RED(new Color(200, 30, 30)),
    BLUE(new Color(30, 80, 200)),
    GREEN(new Color(30, 150, 30)),
    YELLOW(new Color(220, 200, 30)),
    BLACK(new Color(30, 30, 30));

    private final Color color;

    /**
     * Constructs a TrainColour.
     *
     * @param color The AWT Color representation of the train piece.
     */
    TrainColour(Color color) {
        this.color = color;
    }

    /**
     * Retrieves the visual AWT Color associated with this train piece colour.
     *
     * @return The corresponding {@link java.awt.Color} object.
     */
    public Color getColor() {
        return color;
    }
}
