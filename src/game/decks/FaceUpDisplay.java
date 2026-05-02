package decks;

import cards.TrainCarCard;
import interfaces.listeners.FaceUpDisplayListener;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.function.Supplier;

public class FaceUpDisplay {

    public static final int NUM_DISPLAY_CARDS = 5;
    private final TrainCarCard[] visibleCards;
    private final TrainCarCardDeck trainCarCardDeck;
    private final DiscardPile discardPile;
    private final List<FaceUpDisplayListener> changeListeners = new ArrayList<>();

    public FaceUpDisplay(TrainCarCardDeck trainCarCardDeck, DiscardPile discardPile){
        this.trainCarCardDeck = trainCarCardDeck;
        this.discardPile = discardPile;
        this.visibleCards = new TrainCarCard[NUM_DISPLAY_CARDS];

        Arrays.setAll(visibleCards, i -> trainCarCardDeck.drawCard());
    }

    public TrainCarCard drawCard(int slot) {

        // draw one card and refill slot
        TrainCarCard selectedCard = visibleCards[slot];
        visibleCards[slot] = trainCarCardDeck.drawCard();

        // check for locomotive rule trigger
        if (locomotiveRuleTrigger()) {
            // discard all current cards
            Arrays.stream(visibleCards)
                    .filter(Objects::nonNull)
                    .forEach(discardPile::addCard);

            Arrays.fill(visibleCards, null);

            // fill each slot with new cards drawn from deck
            Arrays.setAll(visibleCards, i -> trainCarCardDeck.drawCard());
        }

        notifyListener();
        return selectedCard;
    }

    private boolean locomotiveRuleTrigger() {
        // 1. check if there is >=3 locomotive on face up cards
        boolean moreThanThreeLocomotive = Arrays.stream(visibleCards)
                .filter(Objects::nonNull)
                .filter(TrainCarCard::isLocomotive)
                .count() >= 3;

        // 2. check if deck has sufficient cards to replace the face up cards
        boolean sufficientCardsInDeck = trainCarCardDeck.getSize() >= 5;

        // 3. check if deck has at least 3 non-locomotive cards to prevent infinite loop
        boolean atLeastThreeNonLocomotiveCards = trainCarCardDeck.getNonLocomotiveSize() >= 3;

        // trigger locomotive rule only if all conditions are valid
        return moreThanThreeLocomotive && sufficientCardsInDeck && atLeastThreeNonLocomotiveCards;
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