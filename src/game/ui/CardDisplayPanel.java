package ui;

import actors.Player;

import javax.swing.*;
import java.awt.*;

public class CardDisplayPanel extends JPanel {



    private DestinationHandPanel destinationHandPanel;
    private CardHandPanel cardHandPanel;
    public CardDisplayPanel(Player player){
        this.setPreferredSize(new Dimension(300,700));
        this.setBackground(new Color(239, 239, 239));
        JLabel label = new JLabel("Player Card information");
        destinationHandPanel = new DestinationHandPanel();
        cardHandPanel = new CardHandPanel();
        cardHandPanel.setPlayer(player);
        cardHandPanel.updateCards();
        destinationHandPanel.setPlayer(player);
        this.add(label);
        this.add(cardHandPanel);
        this.add(destinationHandPanel);




    }

    public void setPlayer(Player player){
        //this.setBorder(BorderFactory.createTitledBorder(player.getName());
        destinationHandPanel.setPlayer(player);
    }


}
