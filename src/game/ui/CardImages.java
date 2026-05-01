package ui;

import javax.swing.ImageIcon;
import java.awt.Image;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

public final class CardImages {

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
}
