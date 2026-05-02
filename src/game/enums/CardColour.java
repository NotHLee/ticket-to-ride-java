package enums;

import java.awt.*;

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

    CardColour(Color color) {
        this.color = color;
    }

    public Color getColor() {
        return color;
    }
}
