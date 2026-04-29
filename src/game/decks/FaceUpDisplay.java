package decks;

import cards.TrainCarCard;

import java.util.ArrayList;
import java.util.List;

public class FaceUpDisplay {

    public static final int NUM_DISPLAY_CARDS = 5;
    private final TrainCarCard[] visibleCards;
    private final TrainCarDeck trainCarDeck;
    private final List<FaceUpDisplayListener> listeners = new ArrayList<>();

    public FaceUpDisplay(TrainCarDeck trainCarDeck){
        this.trainCarDeck = trainCarDeck;
        this.visibleCards = new TrainCarCard[5];
        for (int i = 0; i < NUM_DISPLAY_CARDS; i++) {
            visibleCards[i] = trainCarDeck.drawCard();
        }
    }

    // business logic:
    // 1. every card drawn needs to be replaced by TrainCarDeck
    // 2. if there is >3 locomotive, we need to discard then replace entire face up display
    public TrainCarCard drawCard(int cardIndex) {;
        TrainCarCard selectedCard = visibleCards[cardIndex];

        if (!trainCarDeck.isEmpty()) {
            visibleCards[cardIndex] = trainCarDeck.drawCard();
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

    public void removeListener(FaceUpDisplayListener listener) {
        this.listeners.remove(listener);
    }

    private void notifyListeners() {
        this.listeners.forEach(FaceUpDisplayListener::onFaceUpChange);
    }

}
