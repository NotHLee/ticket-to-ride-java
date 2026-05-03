package ui;

import actors.Player;
import listeners.PlayerListener;
import listeners.TurnListener;

import javax.swing.*;
import java.awt.*;

/**
 * A class that represents tha card display panel on the right side of the screen
 * @author Lim Lay Ean
 */
public class PlayerHandDisplayPanel extends JPanel implements PlayerListener, TurnListener {

    private final DestinationTicketHandPanel destinationTicketHandPanel;
    private final TrainCarCardHandPanel trainCarCardHandPanel;

    /**
     * A constructor for CardDisplayPanel
     * @param onDestinationClicked on click method
     */
    public PlayerHandDisplayPanel(Runnable onDestinationClicked) {
        this.setPreferredSize(new Dimension(300, 700));
        this.setBackground(UITheme.PANEL_BG);
        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        this.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel label = new JLabel("Player Cards");
        label.setFont(UITheme.HEADER_FONT);
        label.setForeground(UITheme.ACCENT);
        label.setAlignmentX(Component.CENTER_ALIGNMENT);

        trainCarCardHandPanel = new TrainCarCardHandPanel();
        destinationTicketHandPanel = new DestinationTicketHandPanel(onDestinationClicked);

        trainCarCardHandPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        destinationTicketHandPanel.setAlignmentX(Component.CENTER_ALIGNMENT);

        this.add(label);
        this.add(Box.createVerticalStrut(8));
        this.add(trainCarCardHandPanel);
        this.add(Box.createVerticalStrut(8));
        this.add(destinationTicketHandPanel);
    }

    public void setPlayer(Player player) {
        trainCarCardHandPanel.setPlayer(player);
        destinationTicketHandPanel.setPlayer(player);
        revalidate();
        repaint();
    }

    @Override
    public void onPlayerChange(Player player) {
        setPlayer(player);
    }

    @Override
    public void onTurnChange(Player currentPlayer) {
        setPlayer(currentPlayer);
    }
}
