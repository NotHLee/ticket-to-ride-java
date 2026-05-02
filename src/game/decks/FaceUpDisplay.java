package decks;

import cards.TrainCarCard;
import interfaces.listeners.FaceUpDisplayListener;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

public class FaceUpDisplay {

    public static final int NUM_DISPLAY_CARDS = 5;
    private final TrainCarCard[] visibleCards;
    private final Supplier<TrainCarCard> refillSource;
    private final List<FaceUpDisplayListener> changeListeners = new ArrayList<>();

    public FaceUpDisplay(Supplier<TrainCarCard> refillSource){
        this.refillSource = refillSource;
        this.visibleCards = new TrainCarCard[NUM_DISPLAY_CARDS];
        for (int i = 0; i < NUM_DISPLAY_CARDS; i++) {
            visibleCards[i] = refillSource.get();
        }
    }

    public TrainCarCard drawCard(int slot) {
        TrainCarCard selectedCard = visibleCards[slot];
        visibleCards[slot] = refillSource.get();
        notifyListener();
        return selectedCard;
    }

    /**
     * Drains every slot, refills each from the source, then notifies observers once.
     */
    public TrainCarCard[] drainAndRefill() {
        TrainCarCard[] drawn = visibleCards.clone();
        for (int i = 0; i < NUM_DISPLAY_CARDS; i++) {
            visibleCards[i] = refillSource.get();
        }
        notifyListener();
        return drawn;
    }

    public TrainCarCard[] getVisibleCards() {
        return this.visibleCards;
    }

    public void addListener(FaceUpDisplayListener listener) {
        this.changeListeners.add(listener);
    }

    private void notifyListener() {
        this.changeListeners.forEach(l -> l.onFaceUpChange(this));
    }

}