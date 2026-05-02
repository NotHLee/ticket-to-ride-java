package decks;

import cards.TrainCarCard;
import interfaces.listeners.TrainCarDeckListener;

import java.util.*;

/**
 * Represents the train car card deck.
 *
 * @author Hao Yang
 */
public class TrainCarCardDeck {

    public Queue<TrainCarCard> cards;
    public List<TrainCarDeckListener> listeners = new ArrayList<>();

    public TrainCarCardDeck() {
        this.cards = new ArrayDeque<>();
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

        TrainCarCard selectedCard = cards.remove();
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
     * @param cards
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
     * @param listener
     */
    public void addListener(TrainCarDeckListener listener) {
        listeners.add(listener);
    }

    /**
     * Notify listeners of change
     */
    public void notifyListeners() {
        listeners.forEach(l -> l.onDeckChange(this));
    }
}