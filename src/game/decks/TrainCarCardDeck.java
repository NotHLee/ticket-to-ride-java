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

    public void addCards(Collection<TrainCarCard> newCards) {
        cards.addAll(newCards);
    }

    public boolean isEmpty() {
        return cards.isEmpty();
    }

    public int getSize() {
        return cards.size();
    }

    public void addListener(TrainCarDeckListener listener) {
        listeners.add(listener);
    }

    public void notifyListeners() {
        listeners.forEach(l -> l.onDeckChange(this));
    }

}
