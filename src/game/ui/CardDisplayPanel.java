package ui;

import actors.Player;
import actors.PlayerHandListener;

import javax.swing.*;
import java.awt.*;

public class CardDisplayPanel extends JPanel implements PlayerHandListener {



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
        player.addListener(this);





    }

    public void setPlayer(Player player){
        //this.setBorder(BorderFactory.createTitledBorder(player.getName());
        destinationHandPanel.setPlayer(player);
        cardHandPanel.setPlayer(player);
    }


    @Override
    public void onHandChanged() {
        destinationHandPanel.repaint();
        cardHandPanel.updateCards();
    }
}
