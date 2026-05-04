package ui;

import actors.Player;
import actors.PlayerListener;
import game.TurnListener;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.util.List;
import javax.swing.JPanel;

/**
 * A panel that displays a list of players, showing their scores, train cars,
 * and card counts, while highlighting the current player.
 *
 * @author Look Wing Yan
 */
public class PlayerPanel extends JPanel implements PlayerListener, TurnListener {

    private final List<Player> players;
    private Player currentPlayer;

    /**
     * Constructs the panel with the given list of participants.
     *
     * @param players the list of players in the game
     */
    public PlayerPanel(List<Player> players) {

        this.players = players;

        this.setPreferredSize(new Dimension(270,100));
        this.setBackground(new Color(180, 151, 78));

    }

    /**
     * Sets the currently active player whose turn it is, and repaints to highlight them.
     *
     * @param currentPlayer the currently active player
     */
    public void setCurrentPlayer(Player currentPlayer) {
        this.currentPlayer = currentPlayer;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g){
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g;

        int boxWidth = 250;
        int boxHeight = 95;

        int x = (getWidth() - boxWidth)/2;
        int y = 10;

        for (Player p : players) {

            // draw rectangle
            g2.setColor(p.getTrainColour().getColor());
            g2.fillRoundRect(x, y, boxWidth, boxHeight, 8, 8);

            // border
            if (p.equals(currentPlayer)) {
                g2.setColor(UITheme.HIGHLIGHT);
                g2.setStroke(new BasicStroke(3));
                g2.drawRoundRect(x - 2, y - 2, boxWidth + 4, boxHeight + 4, 12, 12);
            }

            g2.setColor(UITheme.ACCENT);
            g2.setStroke(new BasicStroke(1));
            g2.drawRoundRect(x, y, boxWidth, boxHeight, 8, 8);

            int textX = x + 12;
            int textY = y + 20;

            g2.setFont(UITheme.HEADER_FONT.deriveFont(12f));
            g2.setColor(UITheme.TEXT_LIGHT);
            g2.drawString(p.getName(), textX, textY);

            g2.setFont(UITheme.BODY_FONT.deriveFont(12f));
            g2.setColor(UITheme.TEXT_LIGHT);

            int lineSpacing = 15;
            int startY = textY + 18;

            // train car count
            g2.drawString("Train Cars: " + p.getTrainCar(), textX, startY);
            // train car card count
            g2.drawString("Train Cards: " + p.getTrainCarCardsCount(), textX, startY + lineSpacing);
            // destination ticket card count
            g2.drawString("Destination Cards: " + p.getDestinationTicketCards().size(),  textX, startY + lineSpacing * 2);
            // score
            g2.drawString("Score: " + p.getScore(),  textX, startY + lineSpacing * 3);

            // move down for next player's box
            y += (boxHeight + 10);
        }
    }


    @Override
    public void onPlayerChange(Player player) {
        repaint();
    }

    @Override
    public void onTurnChange(Player currentPlayer) {
        setCurrentPlayer(currentPlayer);
    }
}
