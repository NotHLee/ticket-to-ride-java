package ui;

import javax.swing.*;
import java.awt.*;

public class CardDisplayPanel extends JPanel {
    public CardDisplayPanel(){
        this.setPreferredSize(new Dimension(300,700));
        this.setBackground(new Color(172, 202, 173));
        JLabel label = new JLabel("Player Card information");
        this.add(label);



    }

}
