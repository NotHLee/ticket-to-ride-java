package ui;

import actors.Player;
import actors.PlayerListener;
import game.TurnListener;
import java.awt.Component;
import java.awt.Dimension;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;

/**
 * A panel that represents the card display on the right side of the screen,
 * visualizing the player's held cards and destination tickets.
 *
 * @author Lim Lay Ean
 */
public class PlayerHandDisplayPanel extends JPanel implements PlayerListener, TurnListener {

    private final DestinationTicketHandPanel destinationTicketHandPanel;
    private final TrainCarCardHandPanel trainCarCardHandPanel;

    /**
     * Constructs a panel that displays the active player's hand of cards.
     *
     * @param onDestinationClicked a runnable to execute when a destination card is clicked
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

    /**
     * Updates the hand display panels with the provided active player's state.
     *
     * @param player the player whose hand is to be displayed
     */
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
