package ui;

import actors.Player;
import cards.DestinationTicketCard;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import javax.swing.JButton;
import javax.swing.JPanel;

/**
 * Represents the panel displaying the destination tickets held by the player.
 *
 * @author Lim Lay Ean
 */
public class DestinationTicketHandPanel extends JPanel {

    private Player player;

    /**
     * constructor for destination hand panel
     * @param onDestinationClicked on clicked method
     */
    public DestinationTicketHandPanel(Runnable onDestinationClicked){
        this.setPreferredSize(new Dimension(280, 480));
        this.setBackground(UITheme.PANEL_BG);
        this.setBorder(UITheme.titledBorder("Destination Tickets"));
        JButton button = new JButton("Draw Destination Ticket");
        button.addActionListener(e -> onDestinationClicked.run());
        button.setFocusable(false);
        button.setBackground(UITheme.ACCENT);
        button.setForeground(UITheme.TEXT_LIGHT);
        button.setFont(UITheme.TITLE_FONT);
        this.add(button);

    }

    /**
     * Sets the player whose destination tickets this panel displays and repaints.
     *
     * @param player the player whose tickets to display
     */
    public void setPlayer(Player player){
        this.player = player;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g){
        super.paintComponent(g);

        if (player == null) return;

        int y = 60;
        int cardWidth = 250;
        int cardX = (getWidth() - cardWidth)/2;

        g.setFont(new Font("Arial",Font.PLAIN,11));

        for (DestinationTicketCard ticket : player.getDestinationTicketCards()){
            // Background
            if (ticket.isCompleted()) {
                g.setColor(new Color(200, 255, 200)); // green
            } else {
                g.setColor(new Color(255, 248, 220)); // normal
            }
            g.fillRoundRect(cardX, y, 250, 40, 8, 8);

            // Border
            if (ticket.isCompleted()) {
                g.setColor(new Color(0, 150, 0));
            } else {
                g.setColor(Color.BLACK);
            }
            g.drawRoundRect(cardX, y, 250, 40, 8, 8);

            // Text
            if (ticket.isCompleted()) {
                g.setColor(Color.GRAY);
            } else {
                g.setColor(Color.BLACK);
            }

            g.setFont(new Font("Arial", Font.BOLD, 10));
            g.drawString(ticket.getCityOne().getName() + " -> " +
                            ticket.getCityTwo().getName(),
                    cardX + 10, y + 15);

            // Points
            g.setColor(new Color(200, 50, 50));
            g.drawString(ticket.getPoints() + " pts",
                    cardX + cardWidth - 45, y + 25);

            // Checkmark
            if (ticket.isCompleted()) {
                g.setColor(new Color(0, 120, 0));

            }
            y+=50;

        }
    }
}
