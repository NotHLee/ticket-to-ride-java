package decks;

import cards.TrainCarCard;

import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Queue;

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
}
