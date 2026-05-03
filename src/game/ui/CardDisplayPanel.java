package ui;

import actors.Player;

import javax.swing.*;
import java.awt.*;

/**
 * A class that represents tha card display panel on the right side of the screen
 * @author Lim Lay Ean
 */
public class CardDisplayPanel extends JPanel {

    private final DestinationHandPanel destinationHandPanel;
    private final CardHandPanel cardHandPanel;

    /**
     * A constructor for CardDisplayPanel
     * @param onDestinationClicked on click method
     */
    public CardDisplayPanel(Runnable onDestinationClicked) {
        this.setPreferredSize(new Dimension(300, 700));
        this.setBackground(UITheme.PANEL_BG);
        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        this.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel label = new JLabel("Player Cards");
        label.setFont(UITheme.HEADER_FONT);
        label.setForeground(UITheme.ACCENT);
        label.setAlignmentX(Component.CENTER_ALIGNMENT);

        cardHandPanel = new CardHandPanel();
        destinationHandPanel = new DestinationHandPanel(onDestinationClicked);

        cardHandPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        destinationHandPanel.setAlignmentX(Component.CENTER_ALIGNMENT);

        this.add(label);
        this.add(Box.createVerticalStrut(8));
        this.add(cardHandPanel);
        this.add(Box.createVerticalStrut(8));
        this.add(destinationHandPanel);
    }

    public void setPlayer(Player player) {
        cardHandPanel.setPlayer(player);
        destinationHandPanel.setPlayer(player);
        revalidate();
        repaint();
    }
}
