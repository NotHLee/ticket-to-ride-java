package enums;

import java.awt.*;

/**
 * An enum class which represents all the train car colours
 * @author Look Wing Yan
 */

public enum TrainColour {
    RED(new Color(200, 30, 30)),
    BLUE(new Color(30, 80, 200)),
    GREEN(new Color(30, 150, 30)),
    YELLOW(new Color(220, 200, 30));

    private final Color color;

    /**
     * Constructor of TrainColour
     * @param color The train car colour that we require the color of
     */
    TrainColour(Color color) {
        this.color = color;
    }

    /**
     * A method that returns the color of a train car colour
     * @return Color The train car colour's color
     */
    public Color getColor() {
        return color;
    }
}
