package ui;

import actors.Player;
import cards.DestinationTicketCard;

import javax.swing.*;
import java.awt.*;

/**
 * A class that represent the panel for the destination card for the player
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
            // Ticket background
            g.setColor(new Color(255,248,220));
            g.fillRoundRect(cardX,y,250,40,8,8);

            g.setColor(Color.BLACK);
            g.drawRoundRect(cardX,y,250,40,8,8);

            g.setColor(Color.BLACK);
            g.setFont(new Font("Arial",Font.BOLD,10));
            g.drawString(ticket.getCityOne().getName()+" -> "+ticket.getCityTwo().getName(),cardX+10,y+15);
           // g.drawString("-> "+ticket.getCityTwo().getName(),20,y+28);

            g.setColor(new Color(200,50,50));
            g.setFont(new Font("Arial",Font.BOLD,10));
            g.drawString(ticket.getPoints()+" pts",cardX+cardWidth-45,y+25);
            y+=50;

        }
    }
}
