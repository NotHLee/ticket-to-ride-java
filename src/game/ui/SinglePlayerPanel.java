package ui;

import javax.swing.*;

public class SinglePlayerPanel extends JPanel {
    private JLabel playerNameLabel;
    private JLabel playerCarLabel;

    public SinglePlayerPanel(String playerName, int cardCount) {
        playerNameLabel = new JLabel("Player Name:");
        playerCarLabel = new JLabel("Player Car:");
    }
}
