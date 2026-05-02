package decks;

import cards.TrainCarCard;
import interfaces.listeners.FaceUpDisplayListener;
import interfaces.listeners.TrainCarDeckListener;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Objects;

public class DiscardPile implements TrainCarDeckListener {

    private final ArrayList<TrainCarCard> cards;

    public DiscardPile(){
        this.cards = new ArrayList<>();
    }

    public void addCard(TrainCarCard card){
        cards.add(card);
    }

    public void addCards(Collection<TrainCarCard> cards) {
        cards.stream()
                .filter(Objects::nonNull)
                .forEach(cards::add);
    }

    public void replenish(TrainCarCardDeck deck) {
        deck.addCards(cards);
        cards.clear();
    }

    @Override
    public void onDeckChange(TrainCarCardDeck deck) {
        if (deck.isEmpty() && !cards.isEmpty()) {
            this.replenish(deck);
        }
    }
}