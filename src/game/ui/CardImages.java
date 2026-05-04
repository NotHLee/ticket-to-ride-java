package ui;

import cards.TrainCarCard;
import enums.CardColour;
import java.awt.Image;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import javax.swing.ImageIcon;

/**
 * Utility class for loading and caching card images.
 *
 * @author Hao Yang
 */
public final class CardImages {

    private static final String IMAGE_DIR = "/ui/images/";
    private static final Map<String, ImageIcon> CACHE = new HashMap<>();

    private CardImages() {}

    /**
     * Loads an image from the specified path and caches it.
     *
     * @param path   the path to the image resource
     * @param width  the desired width to scale the image to
     * @param height the desired height to scale the image to
     * @return the loaded and scaled ImageIcon, or null if the path is invalid
     */
    public static ImageIcon load(String path, int width, int height) {
        if (path == null) {
            return null;
        }
        String key = path + "@" + width + "x" + height;
        ImageIcon cached = CACHE.get(key);
        if (cached != null) {
            return cached;
        }

        URL url = CardImages.class.getResource(path);
        if (url == null) {
            return null;
        }

        Image scaled = new ImageIcon(url).getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH);
        ImageIcon icon = new ImageIcon(scaled);
        CACHE.put(key, icon);
        return icon;
    }

    /**
     * Retrieves the icon for a given card colour.
     *
     * @param colour the card colour
     * @param width  the desired width
     * @param height the desired height
     * @return the icon corresponding to the card colour
     */
    public static ImageIcon iconFor(CardColour colour, int width, int height) {
        return load(pathFor(colour), width, height);
    }

    /**
     * Retrieves the icon for a given train car card.
     *
     * @param card   the train car card
     * @param width  the desired width
     * @param height the desired height
     * @return the icon corresponding to the train car card's colour
     */
    public static ImageIcon iconFor(TrainCarCard card, int width, int height) {
        return iconFor(card.getColour(), width, height);
    }

    /**
     * Generates the resource path for a specific card colour image.
     *
     * @param colour the card colour
     * @return the resource path to the image
     */
    private static String pathFor(CardColour colour) {
        return IMAGE_DIR + colour.name().toLowerCase() + ".jpg";
    }
}
