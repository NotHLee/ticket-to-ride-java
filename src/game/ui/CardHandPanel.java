package ui;

import actors.Player;
import main.TurnManagerListener;

import javax.swing.*;
import java.awt.*;
import java.util.Map;

public class CardHandPanel extends JPanel {

    private Player player;

    public CardHandPanel(){
        this.setPreferredSize(new Dimension(300,100));
        this.setBorder(BorderFactory.createTitledBorder("Train Car Cards"));

        this.setLayout(new FlowLayout());

    }

    public void setPlayer(Player player){
        this.player = player;
        updateCards();
    }

    public JPanel createColorBox(Color color, int amount){
        JPanel box = new JPanel();
        box.setPreferredSize(new Dimension(30,30));
        box.setBackground(color);

       box.add(new JLabel(String.valueOf(amount)));

        return box;
    }

    public void updateCards(){
        removeAll();
        Map<Color,Integer> cards = player.getTrainCarCards();

        for(Color color: cards.keySet()){
            int amount =  cards.get(color);

            JPanel box = createColorBox(color,amount);

            this.add(box);

        }
        revalidate();
        repaint();
    }



}
