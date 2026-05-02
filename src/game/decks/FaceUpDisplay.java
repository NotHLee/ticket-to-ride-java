package decks;

import cards.TrainCarCard;
import interfaces.listeners.FaceUpDisplayListener;

import java.util.ArrayList;
import java.util.List;

public class FaceUpDisplay {

    public static final int NUM_DISPLAY_CARDS = 5;
    private final TrainCarCard[] visibleCards;
    private final TrainCarCardDeck trainCarCardDeck;
    private final List<FaceUpDisplayListener> listeners = new ArrayList<>();

    public FaceUpDisplay(TrainCarCardDeck trainCarCardDeck){
        this.trainCarCardDeck = trainCarCardDeck;
        this.visibleCards = new TrainCarCard[5];
        for (int i = 0; i < NUM_DISPLAY_CARDS; i++) {
            visibleCards[i] = trainCarCardDeck.drawCard();
        }
    }

    // business logic:
    // 1. every card drawn needs to be replaced by TrainCarDeck
    // 2. if there is >3 locomotive, we need to discard then replace entire face up display
    public TrainCarCard drawCard(int cardIndex) {;
        TrainCarCard selectedCard = visibleCards[cardIndex];

        if (!trainCarCardDeck.isEmpty()) {
            visibleCards[cardIndex] = trainCarCardDeck.drawCard();
        } else {
            visibleCards[cardIndex] = null;
        }
        notifyListeners();
        return selectedCard;
    }

    public TrainCarCard[] getVisibleCards() {
        return this.visibleCards;
    }

    public void addListener(FaceUpDisplayListener listener) {
        this.listeners.add(listener);
    }

    private void notifyListeners() {
        this.listeners.forEach(l -> l.onFaceUpChange(this));
    }

}
