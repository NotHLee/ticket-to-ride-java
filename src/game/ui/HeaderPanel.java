package ui;

import actors.Player;

import javax.swing.*;
import java.awt.*;

public class HeaderPanel extends JPanel {

    private final JLabel statusLabel;

    public HeaderPanel() {
        this.setPreferredSize(new Dimension(300, 50));
        this.setBackground(new Color(76, 104, 77));

        statusLabel = new JLabel(" ");
        statusLabel.setForeground(Color.WHITE);
        statusLabel.setFont(statusLabel.getFont().deriveFont(Font.BOLD, 16f));
        this.add(statusLabel);
    }

    public void refresh(Player currentPlayer, int turnCostUsed) {
        String name = currentPlayer != null ? currentPlayer.getName() : "";
        String message;
        if (turnCostUsed == 0) {
            message = name + "'s turn — choose an action";
        } else {
            message = name + " — pick another train car card";
        }
        statusLabel.setText(message);
    }
}
