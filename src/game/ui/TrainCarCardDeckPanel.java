package ui;

import decks.TrainCarCardDeck;

import javax.swing.*;

public class TrainCarCardDeckPanel extends JPanel {

    private final TrainCarCardDeck deck;
    private final Runnable onDeckClicked;

    public TrainCarCardDeckPanel(TrainCarCardDeck deck, Runnable onDeckClicked) {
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