package ui;

import decks.TrainCarDeck;

import javax.swing.*;

public class TrainCarCardDeckPanel extends JPanel {

    private final TrainCarDeck deck;
    private final Runnable onDeckClicked;

    public TrainCarCardDeckPanel(TrainCarDeck deck, Runnable onDeckClicked) {
        this.deck = deck;
        this.onDeckClicked = onDeckClicked;
        rebuild();
    }

    public void refresh() {
        rebuild();
    }

    private void rebuild() {
        removeAll();
        if (!deck.isEmpty()) {
            add(new TrainCarDeckComponent(onDeckClicked));
        }
        revalidate();
        repaint();
    }
}