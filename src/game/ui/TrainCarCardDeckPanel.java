package ui;

import decks.TrainCarCardDeck;
import decks.TrainCarDeckListener;
import javax.swing.JPanel;

/**
 * A panel that displays the train car card deck.
 *
 * @author Hao Yang
 */
public class TrainCarCardDeckPanel extends JPanel implements TrainCarDeckListener {

    private final TrainCarCardDeck deck;
    private final Runnable onDeckClicked;

    /**
     * Constructs a new TrainCarCardDeckPanel.
     *
     * @param deck the train car card deck to display
     * @param onDeckClicked the action to perform when the deck is clicked
     */
    public TrainCarCardDeckPanel(TrainCarCardDeck deck, Runnable onDeckClicked) {
        this.deck = deck;
        this.onDeckClicked = onDeckClicked;
        rebuild();
    }

    /**
     * Rebuilds the panel, showing the clickable draw component only while the
     * deck still has cards.
     */
    private void rebuild() {
        removeAll();
        if (!deck.isEmpty()) {
            add(new TrainCarDeckComponent(onDeckClicked));
        }
        revalidate();
        repaint();
    }

    /**
     * Called when the deck changes, prompting UI rebuild.
     *
     * @param deck the deck that changed
     */
    @Override
    public void onDeckChange(TrainCarCardDeck deck) {
        rebuild();
    }
}