package ui;

import cards.TrainCarCard;
import decks.FaceUpDisplay;
import interfaces.listeners.FaceUpDisplayListener;

import javax.swing.*;
import java.util.function.IntConsumer;

public class FaceUpDisplayPanel extends JPanel implements FaceUpDisplayListener {

    private final FaceUpDisplay faceUpDisplay;
    private final IntConsumer onCardClicked;

    public FaceUpDisplayPanel(FaceUpDisplay faceUpDisplay, IntConsumer onCardClicked) {
        this.faceUpDisplay = faceUpDisplay;
        this.onCardClicked = onCardClicked;
        faceUpDisplay.addListener(this);
        rebuild();
    }

    @Override
    public void onFaceUpChange(FaceUpDisplay faceUpDisplay) {
        rebuild();
    }

    private void rebuild() {
        removeAll();
        TrainCarCard[] cards = faceUpDisplay.getVisibleCards();
        for (int i = 0; i < cards.length; i++) {
            final int idx = i;
            if (cards[i] != null) {
                add(new FaceUpCardComponent(cards[i], () -> onCardClicked.accept(idx)));
            }
        }
        revalidate();
        repaint();
    }
}