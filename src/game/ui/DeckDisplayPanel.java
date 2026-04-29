package ui;

import cards.TrainCarCard;
import enums.CardColour;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class DeckDisplayPanel extends JPanel {

    public DeckDisplayPanel() {
        this.setPreferredSize(new Dimension(1000,170));
        this.setBackground(new Color(145, 177, 97));
        JLabel label = new JLabel("Deck");
        this.add(label);

        List<TrainCarCard> cards = new ArrayList<>();
        cards.add(new TrainCarCard(CardColour.BLACK));
        cards.add(new TrainCarCard(CardColour.GREEN));
        cards.add(new TrainCarCard(CardColour.ORANGE));
        cards.add(new TrainCarCard(CardColour.LOCOMOTIVE));
        cards.add(new TrainCarCard(CardColour.GREEN));

        cards.forEach(card -> {
            JLabel cardView = new JLabel();
            cardView.setPreferredSize(new Dimension(50, 75));
            cardView.setBackground(card.getColour().color);
            cardView.setOpaque(true);
            add(cardView);
        });




    }
}
