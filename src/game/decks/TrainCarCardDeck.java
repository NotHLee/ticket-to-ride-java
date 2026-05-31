package decks;

import cards.TrainCarCard;

import java.util.*;

/**
 * Represents the train car card deck.
 *
 * @author Hao Yang
 */
public class TrainCarCardDeck {

    private final List<TrainCarCard> cards;
    private final List<TrainCarDeckListener> listeners = new ArrayList<>();

    /**
     * @param cards the initial cards to populate the deck with; the deck is
     *     shuffled on construction
     */
    public TrainCarCardDeck(List<TrainCarCard> cards) {
        this.cards = new ArrayList<>(cards);
        shuffle();
    }

    /**
     * Draw a card from the top of the deck
     *
     * @return train car card or null if empty deck
     */
    public TrainCarCard drawCard() {

        if (cards.isEmpty()) {
            return null;
        }

        TrainCarCard selectedCard = cards.removeFirst();
        notifyListeners();
        return selectedCard;
    }

    /**
     * Return the number of cards currently in the deck
     *
     * @return number of cards in deck
     */
    public int getSize() {
        return cards.size();
    }

    /**
     * Return the number of non-locomotive cards currently in the deck
     *
     * @return number of non-locomotive cards in deck
     */
    public long getNonLocomotiveSize() {
        return cards.stream()
                .filter(card -> !card.isLocomotive())
                .count();
    }

    /**
     * Add cards to the bottom of the deck
     *
     * @param cards cards to append to the bottom of the deck
     */
    public void addCards(Collection<TrainCarCard> cards) {
        this.cards.addAll(cards);
        notifyListeners();
    }

    /**
     * Check if the deck is empty
     *
     * @return true if empty, false if not empty
     */
    public boolean isEmpty() {
        return cards.isEmpty();
    }

    /**
     * Register a listener on this deck's updates
     *
     * @param listener listener to register
     */
    public void addListener(TrainCarDeckListener listener) {
        listeners.add(listener);
    }

    /**
     * Notify listeners of change
     */
    private void notifyListeners() {
        listeners.forEach(l -> l.onDeckChange(this));
    }

    /**
     * Shuffles the deck
     */
    private void shuffle() {
        Collections.shuffle(this.cards);
    }
}