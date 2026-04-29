package ui;

import cards.TrainCarCard;
import decks.FaceUpDisplay;
import decks.FaceUpDisplayListener;
import decks.TrainCarDeck;
import factory.LondonTrainCarDeckFactory;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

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
        build(faceUpDisplay);
    }

    private void build(FaceUpDisplay faceUpDisplay) {
        add(new JLabel("Deck"));
        TrainCarCard[] cards = faceUpDisplay.getVisibleCards();
        for (int i = 0; i < cards.length; i++) {
            final int cardIndex = i;
            add(new VisibleCardDisplay(
                    cards[i],
                    () -> {
                        faceUpDisplay.drawCard(cardIndex);
                        System.out.println(trainCarDeck.cards.size());
                    }
            ));
        }
    }

    private void rebuild() {
        removeAll();
        build(faceUpDisplay);
        revalidate();
        repaint();
    }
}
