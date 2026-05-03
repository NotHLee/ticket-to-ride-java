package ui;

import actors.Player;
import cards.TrainCarCard;
import enums.CardColour;

import javax.swing.*;
import java.awt.*;
import java.util.Map;
import java.util.List;

/**
 * A class representing the train car cards the player has
 * @author Lim Lay Ean
 */
public class TrainCarCardHandPanel extends JPanel {

    private Player player;

    /**
     * a constructor for CardHandPanel
     */
    public TrainCarCardHandPanel(){
        this.setPreferredSize(new Dimension(280, 140));
        this.setBackground(UITheme.PANEL_BG);
        this.setBorder(UITheme.titledBorder("Train Car Cards"));

        this.setLayout(new FlowLayout(FlowLayout.LEFT, 4, 4));
    }

    public void setPlayer(Player player){
        this.player = player;
        updateCards();
    }

    /**
     * method to show the cards in the ui
     * @param colour colour of the card
     * @param amount number of cards
     * @return JPanel
     */
    public JPanel createColorBox(CardColour colour, int amount){
        JPanel box = new JPanel(new BorderLayout());
        box.setPreferredSize(new Dimension(60, 40));
        box.setOpaque(false);

        JLabel image = new JLabel(CardImages.iconFor(colour, 60, 40));
        image.setLayout(new BorderLayout());

        JLabel count = new JLabel(String.valueOf(amount), SwingConstants.CENTER);

        count.setForeground(Color.WHITE);

        count.setFont(count.getFont().deriveFont(Font.BOLD, 14f));
        image.add(count, BorderLayout.CENTER);

        box.add(image, BorderLayout.CENTER);
        return box;
    }

    /**
     * repaint the ui
     */
    public void updateCards(){
        removeAll();

        Map<CardColour,List<TrainCarCard>> cards = player.getTrainCarCards();

        for(CardColour colour: cards.keySet()){

            int amount =  cards.get(colour).size();

            JPanel box = createColorBox(colour,amount);

            this.add(box);

        }
        revalidate();
        repaint();
    }
}
