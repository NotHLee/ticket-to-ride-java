package decks;

import cards.TrainCarCard;

import java.util.ArrayList;
import java.util.Collection;

public class DiscardPile {

    private ArrayList<TrainCarCard> cards;

    public DiscardPile(){
        this.cards = new ArrayList<>();
    }

    public void addCard(TrainCarCard newCard) {
        cards.add(newCard);
    }

    public void addCards(Collection<TrainCarCard> newCards) {
        cards.addAll(newCards);
    }

    public void replenish(TrainCarCardDeck deck) {
        deck.addCards(cards);
        cards.clear();
    }
    
}
