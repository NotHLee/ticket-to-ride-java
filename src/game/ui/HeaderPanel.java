package ui;

import actors.Player;
import game.TurnListener;
import java.awt.Dimension;
import java.awt.FlowLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

/**
 * A UI panel displayed at the top of the game window, showing whose turn it currently is.
 *
 * <p>Listens for turn changes and dynamically updates its status label to direct the current
 * player to take action.</p>
 *
 * @author Hao Yang
 */
public class HeaderPanel extends JPanel implements TurnListener {

    private final JLabel statusLabel;
    private final JButton viewLogButton;

    /**
     * Constructs a HeaderPanel.
     */
    public HeaderPanel() {
        this.setPreferredSize(new Dimension(300, 50));
        this.setBackground(UITheme.ACCENT);
        this.setLayout(new FlowLayout(FlowLayout.CENTER, 16, 8));

        statusLabel = new JLabel(" ");
        statusLabel.setForeground(UITheme.TEXT_LIGHT);
        statusLabel.setFont(UITheme.HEADER_FONT);
        this.add(statusLabel);

        viewLogButton = new JButton("View Log");
        viewLogButton.setFont(UITheme.BODY_FONT);
        viewLogButton.setFocusPainted(false);
        this.add(viewLogButton);
    }

    /**
     * @return the View Log button so callers can wire its click handler.
     */
    public JButton getViewLogButton() {
        return viewLogButton;
    }

    /**
     * Updates the header text to announce the active player's turn.
     *
     * @param currentPlayer The player whose turn it currently is.
     */
    public void setCurrentPlayer(Player currentPlayer) {
        String name = currentPlayer != null ? currentPlayer.getName() : "";
        statusLabel.setText(name + "'s turn — choose an action");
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
