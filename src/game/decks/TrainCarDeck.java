package decks;

import cards.TrainCarCard;

import java.util.*;

public class TrainCarDeck {

    public Queue<TrainCarCard> cards;

    public TrainCarDeck() {
        this.cards = new ArrayDeque<>();
    }

    public TrainCarCard drawCard() {
        return cards.remove();
    }

    public void addCard(TrainCarCard newCard) {
        cards.add(newCard);
    }

    public void addCards(Collection<TrainCarCard> newCards) {
        cards.addAll(newCards);
    }

    public boolean isEmpty() {
        return cards.isEmpty();
    }
}
