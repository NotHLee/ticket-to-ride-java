package ui;
import actors.Player;
import board.BoardMap;
import board.BoardMapListener;
import board.City;
import board.Route;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.Map;
import java.util.function.Consumer;
import javax.swing.JPanel;

/**
 * Represents the UI of the board map.
 *
 * @author Lim Lay Ean
 */
public class BoardPanel extends JPanel implements BoardMapListener {

    private final BoardMap map;
    /**
     * a constructor for BoardPanel
     * @param map board map
     * @param routeClickHandler on click method
     */
    public BoardPanel(BoardMap map, Consumer<Route> routeClickHandler){
        this.map = map;
        setPreferredSize(new Dimension(800,400));
        setBackground(UITheme.BACKGROUND);

        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                Route clicked = getRouteAtPoint(e.getX(),e.getY());
                if(clicked != null && ! clicked.isClaimed()){

                    routeClickHandler.accept(clicked);
                }
            }
        });


    }

    /**
     * Detects which route was clicked by finding the nearest route line within
     * a small pixel threshold of the click point.
     *
     * @param mouseX x-coordinate of the click
     * @param mouseY y-coordinate of the click
     * @return the closest route to the point, or {@code null} if none is near enough
     */
    private Route getRouteAtPoint(int mouseX, int mouseY) {
        Route closest = null;
        double closestDistance = Double.MAX_VALUE;

        for (Route route : map.getRoutes()) {
            int x1 = route.getCity1().getX();
            int y1 = route.getCity1().getY();
            int x2 = route.getCity2().getX();
            int y2 = route.getCity2().getY();

            // Apply same offset as drawing
            int offset = getDoubleRouteOffset(route);
            if (offset != 0) {
                double dx = x2 - x1;
                double dy = y2 - y1;
                double len = Math.sqrt(dx * dx + dy * dy);
                int offsetX = (int) (-dy / len * offset);
                int offsetY = (int) (dx / len * offset);
                x1 += offsetX;
                y1 += offsetY;
                x2 += offsetX;
                y2 += offsetY;
            }

            double distance = distanceToLine(mouseX, mouseY, x1, y1, x2, y2);
            if (distance < 15 && distance < closestDistance) {
                closestDistance = distance;
                closest = route;
            }
        }

        return closest;
    }
    /**
     * Calculates the shortest distance from a point (px, py)
     * to a line segment defined by (x1, y1) → (x2, y2).
     *
     * This works by projecting the point onto the line,
     * clamping it to the segment, then measuring the distance
     * to the closest point.
     *
     * @param px x-coordinate of the point
     * @param py y-coordinate of the point
     * @param x1 x-coordinate of line start
     * @param y1 y-coordinate of line start
     * @param x2 x-coordinate of line end
     * @param y2 y-coordinate of line end
     * @return shortest distance from point to the line segment
     */
    private double distanceToLine(int px, int py, int x1, int y1, int x2, int y2){
        double dx = x2 - x1;
        double dy = y2 - y1;
        double lengthSq = dx * dx + dy * dy;

        // Project point onto line segment

        double t = Math.max(0, Math.min(1, ((px - x1) * dx + (py - y1) * dy) / lengthSq));

        double closestX = x1 + t * dx;
        double closestY = y1 + t * dy;

        double distX = px - closestX;
        double distY = py - closestY;
        return Math.sqrt(distX * distX + distY * distY);

    }



    @Override
    public void paintComponent(Graphics g){
        super.paintComponent(g);
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;



        // Enable smooth rendering
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        // Draw routes first (so cities appear on top)
        drawRoutes(g2d);

        // Draw cities on top
        drawCities(g2d);


    }

    /**
     * Draws each city as a labelled white circle on top of the routes.
     *
     * @param g the graphics context to draw on
     */
    private void drawCities(Graphics2D g) {
        int radius = 18;

        for (City city : map.getCities()) {
            int x = city.getX();
            int y = city.getY();

            // City circle - white fill with black border
            g.setColor(Color.WHITE);
            g.fillOval(x - radius, y - radius, radius * 2, radius * 2);
            g.setColor(Color.BLACK);
            g.setStroke(new BasicStroke(2));
            g.drawOval(x - radius, y - radius, radius * 2, radius * 2);

            // City name label
            g.setFont(new Font("Arial", Font.BOLD, 10));
            FontMetrics fm = g.getFontMetrics();
            int textWidth = fm.stringWidth(city.getName());

            // Background for text readability
            int labelY = y - radius - 5;

            g.setColor(new Color(245, 235, 210, 200));  // semi-transparent bg
            g.fillRect(x - textWidth / 2 - 2, labelY - 10, textWidth + 4, 13);

            g.setColor(Color.BLACK);
            g.drawString(city.getName(), x - textWidth / 2, labelY);
        }
    }

    /**
     * Draws every route on the board, applying a perpendicular offset to the
     * two halves of a double route so they render side by side.
     *
     * @param g the graphics context to draw on
     */
    private void drawRoutes(Graphics2D g){
        for (Route route: map.getRoutes()){
            City city1 = route.getCity1();
            City city2 = route.getCity2();
            int x1 = city1.getX();
            int y1 = city1.getY();
            int x2 = city2.getX();
            int y2 = city2.getY();

            int offset = getDoubleRouteOffset(route);
            if(offset != 0){
                // Calculate perpendicular offset
                double dx = x2 - x1;
                double dy = y2 - y1;
                double len = Math.sqrt(dx*dx +dy*dy);
                int offsetX = (int) (-dy/len * offset);
                int offsetY = (int) (dx / len * offset);

                x1 += offsetX;
                y1 += offsetY;
                x2 += offsetX;
                y2 += offsetY;



            }


            drawRoutesSpaces(g, x1, y1, x2, y2, route);


        }
    }

    /**
     * Draws a single route as a row of evenly spaced segments between its two
     * endpoints. Each segment is painted by the route's {@link RouteSpaceRenderer}
     * when unclaimed, or as the owning player's coloured carriage when claimed,
     * with the route length shown in a circle at the midpoint.
     *
     * @param g     the graphics context to draw on
     * @param x1    start x of the route line
     * @param y1    start y of the route line
     * @param x2    end x of the route line
     * @param y2    end y of the route line
     * @param route the route being drawn
     */
    public void drawRoutesSpaces(Graphics2D g, int x1, int y1,
                                 int x2, int y2, Route route){
        int spaces = route.getLength();
        double dx = x2 - x1;
        double dy = y2 - y1;
        double totalLength = Math.sqrt(dx * dx + dy * dy);

        double spaceLength = totalLength / spaces;
        double gap = 4;

        int i = 0;
        for (Map.Entry<RouteSpaceRenderer, Integer> entry : route.getRendererMap().entrySet()) {
            RouteSpaceRenderer renderer = entry.getKey();
            int count = entry.getValue();
            for (int k = 0; k < count; k++, i++) {
                double t1 = (i * spaceLength + gap / 2) / totalLength;
                double t2 = ((i + 1) * spaceLength - gap / 2) / totalLength;

                int sx = (int) (x1 + dx * t1);
                int sy = (int) (y1 + dy * t1);
                int ex = (int) (x1 + dx * t2);
                int ey = (int) (y1 + dy * t2);

                if (route.isClaimed()) {
                    Player p = route.getClaimedBy();
                    g.setColor(p.getTrainColour().getColor());
                    g.setStroke(new BasicStroke(14, BasicStroke.CAP_ROUND,
                            BasicStroke.JOIN_ROUND));
                    g.drawLine(sx, sy, ex, ey);

                    g.setColor(Color.WHITE);
                    g.setStroke(new BasicStroke(6, BasicStroke.CAP_ROUND,
                            BasicStroke.JOIN_ROUND));
                    g.drawLine(sx, sy, ex, ey);

                    int cx = (sx + ex) / 2;
                    int cy = (sy + ey) / 2;
                    g.setColor(p.getTrainColour().getColor());
                    g.fillOval(cx - 6, cy - 6, 12, 12);
                    g.setColor(Color.WHITE);
                    g.setStroke(new BasicStroke(1));
                    g.drawOval(cx - 6, cy - 6, 12, 12);
                } else {
                    g.setColor(Color.BLACK);
                    g.setStroke(new BasicStroke(10, BasicStroke.CAP_ROUND,
                            BasicStroke.JOIN_ROUND));
                    g.drawLine(sx, sy, ex, ey);

                    renderer.paintSpace(g, sx, sy, ex, ey, route, i);
                }
            }
        }

        // Draw length number at midpoint
        int midX = (x1 + x2) / 2;
        int midY = (y1 + y2) / 2;
        g.setColor(Color.WHITE);
        g.fillOval(midX - 10, midY - 10, 20, 20);
        g.setColor(Color.BLACK);
        g.setStroke(new BasicStroke(1));
        g.drawOval(midX - 10, midY - 10, 20, 20);
        g.setFont(new Font("Arial", Font.BOLD, 12));
        FontMetrics fm = g.getFontMetrics();
        String lengthStr = String.valueOf(route.getLength());
        int textWidth = fm.stringWidth(lengthStr);
        g.drawString(lengthStr, midX - textWidth / 2, midY + 4);

    }

    /**
     * Computes the perpendicular pixel offset used to separate the two parallel
     * routes of a double connection.
     *
     * @param route the route to offset
     * @return {@code 0} for a single route, or a negative/positive offset for
     *     the first/second route of a double connection
     */
    private int getDoubleRouteOffset(Route route){
        int count = 0;
        int index = 0;
        for (Route r : map.getRoutes()) {
            if (connectsSameCities(r, route)) {
                if (r == route) {
                    index = count;
                }
                count++;
            }

        }

        if (count <= 1) return 0; // not a double route
        if (index == 0) return -8; // first route offset left
        return 8; // second route offset right
    }

    /**
     * Checks whether two routes connect the same pair of cities (in either
     * order), i.e. whether they form a double connection.
     *
     * @param r1 first route
     * @param r2 second route
     * @return {@code true} if both routes join the same two cities
     */
    private boolean connectsSameCities(Route r1, Route r2){
        String routeOneCityOne = r1.getCity1().getName();
        String routeOneCityTwo = r1.getCity2().getName();
        String routeTwoCityOne = r2.getCity1().getName();
        String routeTwoCityTwo = r2.getCity2().getName();

        return (routeOneCityOne.equals(routeTwoCityOne) && routeTwoCityTwo.equals(routeOneCityTwo)) ||
                (routeOneCityOne.equals(routeTwoCityTwo) && routeOneCityTwo.equals(routeTwoCityOne));

    }


    @Override
    public void onMapChange(BoardMap map) {
        repaint();
    }
}
