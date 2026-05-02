package decks;

import cards.TrainCarCard;
import interfaces.listeners.FaceUpDisplayListener;
import interfaces.listeners.TrainCarDeckListener;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;

public class DiscardPile implements TrainCarDeckListener, FaceUpDisplayListener {

    private final ArrayList<TrainCarCard> cards;
    private boolean sweeping = false;

    public DiscardPile(){
        this.cards = new ArrayList<>();
    }

    public void addCard(TrainCarCard newCard) {
        if (newCard != null) {
            cards.add(newCard);
        }
    }

    public void addCards(Collection<TrainCarCard> newCards) {

        for (TrainCarCard c : newCards) {
            if (c != null) cards.add(c);
        }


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

    @Override
    public void onFaceUpChange(FaceUpDisplay faceUpDisplay) {
        if (sweeping) return;

        TrainCarCard[] visible = faceUpDisplay.getVisibleCards();
        long locomotiveCount = Arrays.stream(visible)
                .filter(c -> c != null && c.isLocomotive())
                .count();

        if (locomotiveCount >= 3) {
            sweeping = true;
            try {
                TrainCarCard[] drawn = faceUpDisplay.drainAndRefill();
                addCards(Arrays.asList(drawn));
            } finally {
                sweeping = false;
            }
        }
    }
}