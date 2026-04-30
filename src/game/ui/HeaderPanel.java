package ui;

import javax.swing.*;
import java.awt.*;

public class HeaderPanel extends JPanel {

    private final Runnable onNextTurnClicked;

    public HeaderPanel(Runnable onNextTurnClicked) {
        this.onNextTurnClicked = onNextTurnClicked;
        this.setPreferredSize(new Dimension(300, 50));
        this.setBackground(new Color(76, 104, 77));

        JLabel label = new JLabel("Header");
        this.add(label);

        JButton nextTurn = new JButton("debug: next turn");
        nextTurn.addActionListener(e -> this.onNextTurnClicked.run());
        this.add(nextTurn);
    }
}