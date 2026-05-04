package decks;

/**
 * Observer for changes to a {@link TrainCarCardDeck} (cards drawn or added).
 * Implemented by UI components that display the deck size.
 *
 * @author Hao Yang
 */
public interface TrainCarDeckListener {

    /**
     * Called whenever cards are drawn from or added to the observed deck.
     *
     * @param deck the deck whose contents changed
     */
    void onDeckChange(TrainCarCardDeck deck);
}