package enums;

import java.awt.*;

public enum CardColour {
    PINK(Color.PINK),
    WHITE(Color.WHITE),
    BLUE(Color.BLUE),
    YELLOW(Color.YELLOW),
    ORANGE(Color.ORANGE),
    BLACK(Color.BLACK),
    RED(Color.RED),
    GREEN(Color.GREEN),
    LOCOMOTIVE(Color.GRAY, 14);

    public final Color color;
    public final int amount;

    CardColour(Color color) {
        this.color = color;
        this.amount = 12;
    }

    CardColour(Color color, int amount) {
        this.color = color;
        this.amount = amount;
    }

}
