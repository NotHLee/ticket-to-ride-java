package ui;

import actors.Player;

import javax.swing.*;
import java.awt.*;

public class HeaderPanel extends JPanel {

    private final JLabel statusLabel;

    public HeaderPanel() {
        this.setPreferredSize(new Dimension(300, 50));
        this.setBackground(UITheme.ACCENT);

        statusLabel = new JLabel(" ");
        statusLabel.setForeground(UITheme.TEXT_LIGHT);
        statusLabel.setFont(UITheme.HEADER_FONT);
        this.add(statusLabel);
    }

    public void refresh(Player currentPlayer) {
        String name = currentPlayer != null ? currentPlayer.getName() : "";
        String message;
        message = name + "'s turn — choose an action";
        statusLabel.setText(message);
    }
}
