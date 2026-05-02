package decks;

import cards.TrainCarCard;
import listeners.FaceUpDisplayListener;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

public class FaceUpDisplay {

    public static final int NUM_DISPLAY_CARDS = 5;
    public static final int LOCOMOTIVE_THRESHOLD = 3;

    private final TrainCarCard[] visibleCards;
    private final List<FaceUpDisplayListener> changeListeners = new ArrayList<>();

    public FaceUpDisplay(TrainCarCardDeck trainCarCardDeck){
        this.visibleCards = new TrainCarCard[NUM_DISPLAY_CARDS];
        Arrays.setAll(visibleCards, i -> trainCarCardDeck.drawCard());
    }

    public TrainCarCard drawCard(int slot) {
        TrainCarCard selectedCard = visibleCards[slot];
        visibleCards[slot] = null;
        notifyListeners();
        return selectedCard;
    }

    public void setSlot(int slot, TrainCarCard card) {
        visibleCards[slot] = card;
        notifyListeners();
    }

    public List<TrainCarCard> discard() {
        List<TrainCarCard> discarded = new ArrayList<>();
        for (int i = 0; i < visibleCards.length; i++) {
            if (visibleCards[i] != null) {
                discarded.add(visibleCards[i]);
                visibleCards[i] = null;
            }
        }
        notifyListeners();
        return discarded;
    }

    public long countLocomotives() {
        return Arrays.stream(visibleCards)
                .filter(Objects::nonNull)
                .filter(TrainCarCard::isLocomotive)
                .count();
    }

    public long countNonLocomotives() {
        return Arrays.stream(visibleCards)
                .filter(Objects::nonNull)
                .filter(card -> !card.isLocomotive())
                .count();
    }

    public long getSize() {
        return Arrays.stream(visibleCards).filter(Objects::nonNull).count();
    }

    public TrainCarCard[] getVisibleCards() {
        return this.visibleCards;
    }

    public void addListener(FaceUpDisplayListener listener) {
        this.changeListeners.add(listener);
    }

    public void notifyListeners() {
        this.changeListeners.forEach(l -> l.onFaceUpChange(this));
    }
}