package ui;

import cards.TrainCarCard;
import decks.FaceUpDisplay;
import decks.TrainCarDeck;
import main.GameController;

import javax.swing.*;
import java.awt.*;

public class DeckDisplayPanel extends JPanel {

    TrainCarDeck trainCarDeck;
    FaceUpDisplay faceUpDisplay;
    GameController controller;

    public DeckDisplayPanel(TrainCarDeck trainCarDeck, FaceUpDisplay faceUpDisplay, GameController controller) {
        this.trainCarDeck = trainCarDeck;
        this.faceUpDisplay = faceUpDisplay;
        this.controller = controller;
        this.setPreferredSize(new Dimension(1000,170));
        this.setBackground(new Color(145, 177, 97));

        TrainCarCard[] cards = faceUpDisplay.getVisibleCards();
        faceUpDisplay.addListener(this::rebuild);
        trainCarDeck.addListener(this::rebuild);
       // JButton button = new JButton("Draw Destination Card");

        build();
        //add(button);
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
        JButton button = new JButton("Draw Destination Card");

        add(button);
        button.addActionListener(e -> controller.drawDestinationTickets());


    }

    private void rebuild() {
        removeAll();
        build();
        revalidate();
        repaint();
    }
}
