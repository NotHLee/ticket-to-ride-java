package ui;

import actors.Player;
import listeners.TurnListener;

import javax.swing.*;
import java.awt.*;

public class HeaderPanel extends JPanel implements TurnListener {

    private final JLabel statusLabel;

    public HeaderPanel() {
        this.setPreferredSize(new Dimension(300, 50));
        this.setBackground(UITheme.ACCENT);

        statusLabel = new JLabel(" ");
        statusLabel.setForeground(UITheme.TEXT_LIGHT);
        statusLabel.setFont(UITheme.HEADER_FONT);
        this.add(statusLabel);
    }

    public void setCurrentPlayer(Player currentPlayer) {
        String name = currentPlayer != null ? currentPlayer.getName() : "";
        String message;
        message = name + "'s turn — choose an action";
        statusLabel.setText(message);
    }

    @Override
    public void onTurnChange(Player currentPlayer) {
        setCurrentPlayer(currentPlayer);
    }
}
