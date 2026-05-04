package ui;

import java.awt.Color;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.border.Border;
import javax.swing.border.TitledBorder;

/**
 * A central configuration class supplying reusable theme constants (colors, fonts, borders).
 *
 * <p>Ensures consistency in the visual appearance across all UI components.
 */
public final class UITheme {

    public static final Color BACKGROUND = new Color(245, 235, 210);
    public static final Color PANEL_BG = new Color(250, 240, 220);
    public static final Color ACCENT = new Color(94, 60, 41);
    public static final Color ACCENT_LIGHT = new Color(139, 90, 43);
    public static final Color HIGHLIGHT = new Color(200, 80, 50);
    public static final Color TEXT = new Color(40, 30, 20);
    public static final Color TEXT_LIGHT = Color.WHITE;

    public static final Font TITLE_FONT = new Font("Arial", Font.BOLD, 14);
    public static final Font HEADER_FONT = new Font("Arial", Font.BOLD, 16);
    public static final Font BODY_FONT = new Font("Arial", Font.PLAIN, 12);

    /**
     * Generates a uniformly styled border featuring an accented title.
     *
     * @param title The text to display within the border's top edge.
     * @return A constructed {@link Border} ready for component assignment.
     */
    public static Border titledBorder(String title) {
        TitledBorder b = BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(ACCENT, 2),
                title);
        b.setTitleFont(TITLE_FONT);
        b.setTitleColor(ACCENT);
        return b;
    }

    private UITheme() {}
}
