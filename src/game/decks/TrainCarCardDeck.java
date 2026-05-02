package decks;

import cards.TrainCarCard;
import interfaces.listeners.TrainCarDeckListener;

import java.util.*;

public class TrainCarCardDeck {

    public Queue<TrainCarCard> cards;
    public List<TrainCarDeckListener> listeners = new ArrayList<>();

    public TrainCarCardDeck() {
        this.cards = new ArrayDeque<>();
    }

    public TrainCarCard drawCard() {
        TrainCarCard selectedCard = cards.remove();
        notifyListeners();
        return selectedCard;
    }

    /**
     * Pulls the next card if available; returns null when empty.
     */
    public TrainCarCard drawIfAvailable() {
        return cards.isEmpty() ? null : drawCard();
    }

    public void addCards(Collection<TrainCarCard> newCards) {
        cards.addAll(newCards);
        notifyListeners();
    }

    public boolean isEmpty() {
        return cards.isEmpty();
    }

    public void addListener(TrainCarDeckListener listener) {
        listeners.add(listener);
    }

    public void notifyListeners() {
        listeners.forEach(l -> l.onDeckChange(this));
    }
}