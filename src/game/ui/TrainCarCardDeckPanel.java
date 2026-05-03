package ui;

import decks.TrainCarCardDeck;
import listeners.TrainCarDeckListener;

import javax.swing.*;

public class TrainCarCardDeckPanel extends JPanel implements TrainCarDeckListener {

    private final TrainCarCardDeck deck;
    private final Runnable onDeckClicked;

    public TrainCarCardDeckPanel(TrainCarCardDeck deck, Runnable onDeckClicked) {
        this.deck = deck;
        this.onDeckClicked = onDeckClicked;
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

    @Override
    public void onDeckChange(TrainCarCardDeck deck) {
        rebuild();
    }
}