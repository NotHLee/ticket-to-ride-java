package ui;

import cards.TrainCarCard;
import decks.FaceUpDisplay;
import decks.TrainCarDeck;

import javax.swing.*;
import java.awt.*;

public class DeckDisplayPanel extends JPanel {

    TrainCarDeck trainCarDeck;
    FaceUpDisplay faceUpDisplay;

    public DeckDisplayPanel(TrainCarDeck trainCarDeck, FaceUpDisplay faceUpDisplay) {
        this.trainCarDeck = trainCarDeck;
        this.faceUpDisplay = faceUpDisplay;

        this.setPreferredSize(new Dimension(1000,170));
        this.setBackground(new Color(145, 177, 97));

        TrainCarCard[] cards = faceUpDisplay.getVisibleCards();
        faceUpDisplay.addListener(this::rebuild);
        trainCarDeck.addListener(this::rebuild);
        build();
    }

    private void build() {
        add(new JLabel("Deck"));
        TrainCarCard[] cards = faceUpDisplay.getVisibleCards();
        for (int i = 0; i < cards.length; i++) {
            final int cardIndex = i;
            if (cards[i] != null) {
                add(new FaceUpCardComponent(
                        cards[i],
                        () -> {
                            faceUpDisplay.drawCard(cardIndex);
                            System.out.println(trainCarDeck.getSize());
                        }
                ));
            }
        }
        if (!trainCarDeck.isEmpty()) {
            add(new TrainCarDeckComponent(
                    () -> {
                        trainCarDeck.drawCard();
                        System.out.println(trainCarDeck.getSize());
                    }
            ));
        }
    }

    private void rebuild() {
        removeAll();
        build();
        revalidate();
        repaint();
    }
}
