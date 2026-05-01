package cards;

import java.awt.*;

public class TrainCarCard {

    public static final String IMAGE_DIR = "/ui/images/";

    private final String imagePath;
    private final Color color;
    private final boolean isLocomotive;

    public TrainCarCard(Color colour) {
        this(colour, false);
    }

    public TrainCarCard(Color colour, boolean isWildCard) {
        this.color = colour;
        this.isLocomotive = isWildCard;
        this.imagePath = IMAGE_DIR + imageNameFor(colour, isWildCard) + ".jpg";
    }

    public Color getColour() {
        return color;
    }

    public boolean isLocomotive() {
        return isLocomotive;
    }

    public String getImagePath() {
        return imagePath;
    }

    public static String imagePathFor(Color color) {
        return IMAGE_DIR + imageNameFor(color, false) + ".jpg";
    }

    private static String imageNameFor(Color color, boolean isLocomotive) {
        if (isLocomotive) return "locomotive";
        if (color == null) return "locomotive";
        if (color.equals(Color.BLACK)) return "black";
        if (color.equals(Color.BLUE)) return "blue";
        if (color.equals(Color.GREEN)) return "green";
        if (color.equals(Color.ORANGE)) return "orange";
        if (color.equals(Color.PINK)) return "pink";
        if (color.equals(Color.RED)) return "red";
        if (color.equals(Color.WHITE)) return "white";
        if (color.equals(Color.YELLOW)) return "yellow";
        return "locomotive";
    }
}
