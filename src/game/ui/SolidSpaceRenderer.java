package ui;

import board.Route;

import java.awt.BasicStroke;
import java.awt.Graphics2D;

/**
 * Default renderer used by normal land routes: a solid stroke in the route's colour.
 */
public class SolidSpaceRenderer implements RouteSpaceRenderer {

    @Override
    public void paintSpace(Graphics2D g, int sx, int sy, int ex, int ey,
                           Route route, int spaceIndex) {
        g.setColor(route.getColour().getColor());
        g.setStroke(new BasicStroke(8, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g.drawLine(sx, sy, ex, ey);
    }
}