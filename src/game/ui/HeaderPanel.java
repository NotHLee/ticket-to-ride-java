package ui;

import javax.swing.*;
import java.awt.*;

public class HeaderPanel extends JPanel {
    public HeaderPanel() {

        this.setPreferredSize(new Dimension(300,50));
        this.setBackground(new Color(76, 104, 77));
        JLabel label = new JLabel("Header");
        this.add(label);
    }
}
