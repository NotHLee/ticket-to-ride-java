package enums;

import java.awt.*;

public enum TrainColour {
    RED(new Color(200, 30, 30)),
    BLUE(new Color(30, 80, 200)),
    GREEN(new Color(30, 150, 30)),
    YELLOW(new Color(220, 200, 30)),;

    private final Color color;

    TrainColour(Color color) {
        this.color = color;
    }

    public Color getColor() {
        return color;
    }
}
