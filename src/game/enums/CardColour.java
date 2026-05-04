package enums;

import java.awt.Color;

/**
 * Represents the available colours for train car cards and routes in the game.
 *
 * <p>Each colour maps to a specific {@link java.awt.Color} instance for rendering in the UI.
 */
public enum CardColour {
    BLUE(new Color(30, 80, 200)),
    GREEN(new Color(30, 150, 30)),
    YELLOW(new Color(220, 200, 30)),
    BLACK(new Color(0, 0, 0)),
    ORANGE(new Color(225, 165, 0)),
    PINK(new Color(225, 192, 203)),
    GREY(new Color(128, 128, 128)),
    LOCOMOTIVE(new Color(117, 177, 156));

    private final Color color;

    /**
     * Constructs a CardColour.
     *
     * @param color The AWT Color representation of the card colour.
     */
    CardColour(Color color) {
        this.color = color;
    }

    /**
     * Retrieves the visual AWT Color associated with this card colour.
     *
     * @return The corresponding {@link java.awt.Color} object.
     */
    public Color getColor() {
        return color;
    }
}
