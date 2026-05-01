package ui;

import board.Route;
import cards.TrainCarCard;
import enums.CardColour;
import enums.RouteColour;

import javax.swing.ImageIcon;
import java.awt.Image;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

public final class CardImages {

    private static final String IMAGE_DIR = "/ui/images/";
    private static final Map<String, ImageIcon> CACHE = new HashMap<>();

    private CardImages() {}

    public static ImageIcon load(String path, int width, int height) {
        if (path == null) return null;
        String key = path + "@" + width + "x" + height;
        ImageIcon cached = CACHE.get(key);
        if (cached != null) return cached;

        URL url = CardImages.class.getResource(path);
        if (url == null) return null;

        Image scaled = new ImageIcon(url).getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH);
        ImageIcon icon = new ImageIcon(scaled);
        CACHE.put(key, icon);
        return icon;
    }

    public static ImageIcon iconFor(RouteColour colour, int width, int height) {
        return load(pathFor(colour), width, height);
    }

    public static ImageIcon iconFor(TrainCarCard card, int width, int height) {
        return iconFor(card.getColour(), width, height);
    }

    private static String pathFor(RouteColour colour) {
        return IMAGE_DIR + colour.name().toLowerCase() + ".jpg";
    }
}
