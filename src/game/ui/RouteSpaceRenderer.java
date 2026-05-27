package ui;

import board.Route;

import java.awt.Graphics2D;

/**
 * Strategy for filling a single space segment of a route. Implementations vary
 * the visual display by route type (solid for normal routes, ferry marker
 * for ferry routes, etc.). Each Route decides how it wants to be rendered by
 * storing its own renderer map
 */
public interface RouteSpaceRenderer {

    /**
     * Paint the coloured fill of one space on the route.
     *
     * @param g          target graphics
     * @param sx start x of the segment
     * @param sy start y of the segment
     * @param ex end x of the segment
     * @param ey end y of the segment
     * @param route      the route being drawn (for colour, length, etc.)
     * @param spaceIndex zero-based index of this space within the route
     */
    void paintSpace(Graphics2D g, int sx, int sy, int ex, int ey,
                    Route route, int spaceIndex);
}