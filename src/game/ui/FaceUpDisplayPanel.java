package ui;

import cards.TrainCarCard;
import decks.FaceUpDisplay;
import decks.FaceUpDisplayListener;
import java.awt.GridLayout;
import java.util.function.IntConsumer;
import javax.swing.JPanel;

/**
 * A panel that displays the layout of the available face-up train car cards
 * for the player to draw from.
 *
 * @author Hao Yang
 */
public class FaceUpDisplayPanel extends JPanel implements FaceUpDisplayListener {

    private static final int CARD_WIDTH = 130;
    private static final int CARD_HEIGHT = 190;

    private final FaceUpDisplay faceUpDisplay;
    private final IntConsumer onCardClicked;

    /**
     * Constructs a panel that visualizes the face-up display cards.
     *
     * @param faceUpDisplay the face-up card display model this panel tracks
     * @param onCardClicked a callback invoked with the index of the clicked card
     */
    public FaceUpDisplayPanel(FaceUpDisplay faceUpDisplay, IntConsumer onCardClicked) {
        this.faceUpDisplay = faceUpDisplay;
        this.onCardClicked = onCardClicked;
        this.setLayout(new GridLayout(1, FaceUpDisplay.NUM_DISPLAY_CARDS, 8, 0));
        rebuild();
    }

    /**
     * Rebuilds the row of face-up slots, adding a clickable card for each
     * filled slot and an empty placeholder for each gap.
     */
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
