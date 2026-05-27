package ui;

import board.Route;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics2D;

/**
 * Renderer for ferry locomotive-icon spaces: a light ocean-blue fill marked
 * with a bold white "F"
 */
public class FerrySpaceRenderer implements RouteSpaceRenderer {

    private static final Color OCEAN_BLUE = new Color(64, 164, 223);
    private static final int LINE_WIDTH = 8;
    private static final Font LABEL_FONT = new Font("Arial", Font.BOLD, 10);
    private static final String LABEL = "F";

    @Override
    public void paintSpace(Graphics2D g, int sx, int sy, int ex, int ey,
                           Route route, int spaceIndex) {
        g.setColor(OCEAN_BLUE);
        g.setStroke(new BasicStroke(LINE_WIDTH, BasicStroke.CAP_ROUND,
                BasicStroke.JOIN_ROUND));
        g.drawLine(sx, sy, ex, ey);

        int cx = (sx + ex) / 2;
        int cy = (sy + ey) / 2;
        Font previous = g.getFont();
        g.setFont(LABEL_FONT);
        FontMetrics fm = g.getFontMetrics();
        int w = fm.stringWidth(LABEL);
        int ascent = fm.getAscent();
        g.setColor(Color.WHITE);
        g.drawString(LABEL, cx - w / 2, cy + ascent / 2 - 2);
        g.setFont(previous);
    }
}