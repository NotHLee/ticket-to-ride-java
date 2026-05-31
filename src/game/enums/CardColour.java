package enums;

import java.awt.Color;

/**
 * Represents the available colours for train car cards and routes in the game.
 *
 * <p>Each colour maps to a specific {@link java.awt.Color} instance for rendering in the UI.
 */
public enum CardColour {
    BLUE(new Color(30, 80, 200), "blue"),
    GREEN(new Color(30, 150, 30), "green"),
    YELLOW(new Color(220, 200, 30),"yellow"),
    BLACK(new Color(0, 0, 0), "black"),
    ORANGE(new Color(225, 165, 0), "orange"),
    PINK(new Color(225, 192, 203), "pink"),
    GREY(new Color(128, 128, 128),"any 1 color"),
    LOCOMOTIVE(new Color(117, 177, 156), "any color");

    private final Color color;
    private final String description;

    /**
     * Constructs a CardColour.
     *
     * @param color The AWT Color representation of the card colour.
     */
    CardColour(Color color, String description) {
        this.color = color;
        this.description = description;
    }

    /**
     * Retrieves the visual AWT Color associated with this card colour.
     *
     * @return The corresponding {@link java.awt.Color} object.
     */
    public Color getColor() {
        return color;
    }

    /**
     * Retrieves the desription for this card colour.
     *
     * @return Description of card colour
     */
    public String getDescription() {
        return description;
    }
}
