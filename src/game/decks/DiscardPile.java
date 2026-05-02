package decks;

import cards.TrainCarCard;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Objects;

public class DiscardPile {

    private final ArrayList<TrainCarCard> cards;

    public DiscardPile(){
        this.cards = new ArrayList<>();
    }

    public void addCards(Collection<TrainCarCard> discarded) {
        discarded.stream()
                .filter(Objects::nonNull)
                .forEach(this.cards::add);
    }

    public void replenish(TrainCarCardDeck deck) {
        deck.addCards(cards);
        cards.clear();
    }

    public boolean isEmpty() {
        return cards.isEmpty();
    }

    public int getSize() {
        return cards.size();
    }

    public long getNonLocomotiveSize() {
        return cards.stream()
                .filter(Objects::nonNull)
                .filter(card -> !card.isLocomotive())
                .count();
    }
}