package ui;

import javax.swing.*;
import java.awt.*;

public class PlayerPanel extends JPanel {


    public PlayerPanel(){
        this.setPreferredSize(new Dimension(300,700));
        this.setBackground(UITheme.PANEL_BG);
        this.setBorder(UITheme.titledBorder("Players"));
    }
}
