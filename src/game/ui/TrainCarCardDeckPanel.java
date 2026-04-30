package ui;

import decks.TrainCarDeck;
import interfaces.listeners.TrainCarDeckListener;

import javax.swing.*;

public class TrainCarCardDeckPanel extends JPanel implements TrainCarDeckListener {

    private final TrainCarDeck deck;
    private final Runnable onDeckClicked;

    public TrainCarCardDeckPanel(TrainCarDeck deck, Runnable onDeckClicked) {
        this.deck = deck;
        this.onDeckClicked = onDeckClicked;
        deck.addListener(this);
        rebuild();
    }

    @Override
    public void onDeckChange(TrainCarDeck deck) {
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