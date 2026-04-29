package ui;

import actors.Player;

import javax.swing.*;
import java.awt.*;

public class CardDisplayPanel extends JPanel {

    private DestinationHandPanel destinationHandPanel;
    public CardDisplayPanel(Player player){
        this.setPreferredSize(new Dimension(300,700));
        this.setBackground(new Color(172, 202, 173));
        JLabel label = new JLabel("Player Card information");
        destinationHandPanel = new DestinationHandPanel();
        destinationHandPanel.setPlayer(player);
        this.add(label);
        this.add(destinationHandPanel);




    }

    public void setPlayer(Player player){
        //this.setBorder(BorderFactory.createTitledBorder(player.getName());
        destinationHandPanel.setPlayer(player);
    }


}
