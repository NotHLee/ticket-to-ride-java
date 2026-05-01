package ui;

import actors.Player;

import javax.swing.*;
import java.awt.*;

public class CardDisplayPanel extends JPanel {

    private final DestinationHandPanel destinationHandPanel;
    private final CardHandPanel cardHandPanel;

    public CardDisplayPanel(Runnable onDestinationClicked) {
        this.setPreferredSize(new Dimension(300, 700));
        this.setBackground(new Color(239, 239, 239));

        JLabel label = new JLabel("Player Card information");
        cardHandPanel = new CardHandPanel();
        destinationHandPanel = new DestinationHandPanel(onDestinationClicked);

        this.add(label);
        this.add(cardHandPanel);
        this.add(destinationHandPanel);
    }

    public void setPlayer(Player player) {
        cardHandPanel.setPlayer(player);
        destinationHandPanel.setPlayer(player);
        revalidate();
        repaint();
    }
}
