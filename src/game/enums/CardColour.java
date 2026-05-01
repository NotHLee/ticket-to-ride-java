package enums;

import java.awt.*;

public enum CardColour {
    BLACK(Color.BLACK),
    BLUE(Color.BLUE),
    GREEN(Color.GREEN),
    ORANGE(Color.ORANGE),
    PINK(Color.PINK),
    RED(Color.RED),
    WHITE(Color.WHITE),
    YELLOW(Color.YELLOW),
    LOCOMOTIVE(Color.GRAY);

    private final Color color;

    CardColour(Color color) {
        this.color = color;
    }

    public Color getColor() {
        return color;
    }
}