package ui;

import actors.Player;
import game.TurnListener;
import java.awt.Dimension;
import javax.swing.JLabel;
import javax.swing.JPanel;

/**
 * A UI panel displayed at the top of the game window, showing whose turn it currently is.
 *
 * <p>Listens for turn changes and dynamically updates its status label to direct the current
 * player to take action.
 *
 * @author Hao Yang
 */
public class HeaderPanel extends JPanel implements TurnListener {

    private final JLabel statusLabel;

    /**
     * Constructs a HeaderPanel.
     */
    public HeaderPanel() {
        this.setPreferredSize(new Dimension(300, 50));
        this.setBackground(UITheme.ACCENT);

        statusLabel = new JLabel(" ");
        statusLabel.setForeground(UITheme.TEXT_LIGHT);
        statusLabel.setFont(UITheme.HEADER_FONT);
        this.add(statusLabel);
    }

    /**
     * Updates the header text to announce the active player's turn.
     *
     * @param currentPlayer The player whose turn it currently is.
     */
    public void setCurrentPlayer(Player currentPlayer) {
        String name = currentPlayer != null ? currentPlayer.getName() : "";
        String message;
        message = name + "'s turn — choose an action";
        statusLabel.setText(message);
    }

    /**
     * Called whenever the turn manages pushes a turn-change rotation.
     *
     * @param currentPlayer The new active player.
     */
    @Override
    public void onTurnChange(Player currentPlayer) {
        setCurrentPlayer(currentPlayer);
    }
}
