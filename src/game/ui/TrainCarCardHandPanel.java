package ui;

import actors.Player;
import cards.TrainCarCard;
import enums.CardColour;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.util.List;
import java.util.Map;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

/**
 * A class representing the train car cards the player has.
 *
 * @author Lim Lay Ean
 */
public class TrainCarCardHandPanel extends JPanel {

    private Player player;

    /**
     * Constructs a new TrainCarCardHandPanel.
     */
    public TrainCarCardHandPanel(){
        this.setPreferredSize(new Dimension(280, 140));
        this.setBackground(UITheme.PANEL_BG);
        this.setBorder(UITheme.titledBorder("Train Car Cards"));

        this.setLayout(new FlowLayout(FlowLayout.LEFT, 4, 4));
    }

    /**
     * Sets the player for this hand panel and updates the cards displayed.
     *
     * @param player the player whose cards should be displayed
     */
    public void setPlayer(Player player){
        this.player = player;
        updateCards();
    }

    /**
     * Creates a box to show the cards in the UI.
     *
     * @param colour colour of the card
     * @param amount number of cards
     * @return a JPanel representing the color box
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
     * Updates and repaints the UI to reflect the current cards in the player's hand.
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
