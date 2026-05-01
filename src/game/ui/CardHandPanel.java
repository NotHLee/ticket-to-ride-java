package ui;

import actors.Player;
import board.Route;
import enums.CardColour;
import enums.RouteColour;

import javax.swing.*;
import java.awt.*;
import java.util.Map;

public class CardHandPanel extends JPanel {

    private Player player;

    public CardHandPanel(){
        this.setPreferredSize(new Dimension(280, 135));
        this.setBackground(UITheme.PANEL_BG);
        this.setBorder(UITheme.titledBorder("Train Car Cards"));

        this.setLayout(new FlowLayout(FlowLayout.LEFT, 4, 4));
    }

    public void setPlayer(Player player){
        this.player = player;
        updateCards();
    }

    public JPanel createColorBox(RouteColour colour, int amount){
        JPanel box = new JPanel(new BorderLayout());
        box.setPreferredSize(new Dimension(60, 40));
        box.setOpaque(false);

        JLabel image = new JLabel(CardImages.iconFor(colour, 60, 40));
        image.setLayout(new BorderLayout());

        JLabel count = new JLabel(String.valueOf(amount), SwingConstants.CENTER);

//        if (colour == RouteColour.YELLOW) {
//            count.setForeground(Color.BLACK);
//        } else {
        count.setForeground(Color.WHITE);

        count.setFont(count.getFont().deriveFont(Font.BOLD, 14f));
        image.add(count, BorderLayout.CENTER);

        box.add(image, BorderLayout.CENTER);
        return box;
    }

    public void updateCards(){
        removeAll();
        Map<RouteColour,Integer> cards = player.getTrainCarCards();

        for(RouteColour colour: cards.keySet()){
            int amount =  cards.get(colour);

            JPanel box = createColorBox(colour,amount);

            this.add(box);

        }
        revalidate();
        repaint();
    }



}
