package ui;

import cards.TrainCarCard;
import decks.FaceUpDisplay;
import listeners.FaceUpDisplayListener;

import javax.swing.*;
import java.awt.*;
import java.util.function.IntConsumer;

public class FaceUpDisplayPanel extends JPanel implements FaceUpDisplayListener {

    private static final int CARD_WIDTH = 130;
    private static final int CARD_HEIGHT = 190;

    private final FaceUpDisplay faceUpDisplay;
    private final IntConsumer onCardClicked;

    public FaceUpDisplayPanel(FaceUpDisplay faceUpDisplay, IntConsumer onCardClicked) {
        this.faceUpDisplay = faceUpDisplay;
        this.onCardClicked = onCardClicked;
        this.setLayout(new GridLayout(1, FaceUpDisplay.NUM_DISPLAY_CARDS, 8, 0));
        rebuild();
    }

    private void rebuild() {
        removeAll();
        TrainCarCard[] cards = faceUpDisplay.getVisibleCards();
        for (int i = 0; i < cards.length; i++) {
            final int idx = i;
            if (cards[i] != null) {
                add(new FaceUpCardComponent(cards[i], CARD_WIDTH, CARD_HEIGHT,
                        () -> onCardClicked.accept(idx)));
            } else {
                JPanel placeholder = new JPanel();
                placeholder.setOpaque(false);
                add(placeholder);
            }
        }
        revalidate();
        repaint();
    }

    @Override
    public void onFaceUpChange(FaceUpDisplay faceUpDisplay) {
        rebuild();
    }
}
