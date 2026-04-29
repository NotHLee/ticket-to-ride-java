package ui;

import javax.swing.*;
import java.awt.*;

public class DeckDisplayPanel extends JPanel {

    public DeckDisplayPanel() {
        this.setPreferredSize(new Dimension(1000,170));
        this.setBackground(new Color(145, 177, 97));
        JLabel label = new JLabel("Deck");
        this.add(label);



    }
}
