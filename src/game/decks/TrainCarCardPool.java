package decks;

import cards.TrainCarCard;

/**
 * Owns all the train car card holders: the blind deck, the discard pile, and
 * the face-up display. Enforces the rules that link them:
 * <ol>
 *   <li>the refill cascade (Rules A + B)</li>
 *   <li>the locomotive-flush rule (Rule C)</li>
 * </ol>
 *
 * @author Hao Yang
 */
public class TrainCarCardPool {
    private final TrainCarCardDeck trainCarCardDeck;
    private final DiscardPile discardPile;
    private final FaceUpDisplay faceUpDisplay;

    /**
     * @param trainCarCardDeck the blind draw deck
     * @param discardPile the discard pile spent cards return to
     * @param faceUpDisplay the public 5-card face-up display
     */
    public TrainCarCardPool(TrainCarCardDeck trainCarCardDeck, DiscardPile discardPile,
            FaceUpDisplay faceUpDisplay) {
        this.trainCarCardDeck = trainCarCardDeck;
        this.discardPile = discardPile;
        this.faceUpDisplay = faceUpDisplay;
    }

    /**
     * Run the card-flow logic after a player action:
     *   A. empty deck + non-empty discard → recycle discard into deck
     *   B. face-up has null slot + deck non-empty → fill from deck
     *   C. ≥3 locomotives face-up + enough cards available → discard face-up, refill
     *
     * Rule C fires at most 3 times per settle. Cards in the pool (deck + discard +face-up) are invariant during settle,
     * so if Rule C re-checked itself in a loop it could trigger forever (e.g. a deck where every 5-card window has
     * ≥3 locomotives). Bounding it to three firing per action makes it not get stuck in infinite loop.
     */
    public void settleCards() {
        int triggerAmount = 0;

        refillCascade();

        while (shouldTriggerLocomotiveRule() && triggerAmount < 3) {
            triggerAmount += 1;
            discardPile.addCards(faceUpDisplay.discard());
            refillCascade();
        }
    }

    /**
     * Run Rules A + B to a fixed point. Always terminates: each iteration strictly reduces
     * (deck-non-empty-with-null-slots OR empty-deck-with-discard).
     */
    private void refillCascade() {
        boolean changed = true;
        while (changed) {
            changed = false;

            if (trainCarCardDeck.isEmpty() && !discardPile.isEmpty()) {
                discardPile.replenish(trainCarCardDeck);
                changed = true;
            }

            TrainCarCard[] visible = faceUpDisplay.getVisibleCards();
            for (int i = 0; i < visible.length; i++) {
                if (visible[i] == null && !trainCarCardDeck.isEmpty()) {
                    faceUpDisplay.setSlot(i, trainCarCardDeck.drawCard());
                    changed = true;
                }
            }
        }
    }

    /**
     * Trigger locomotive rule only if:
     * 1. Face up cards have 3/5 locomotive cards
     * 2. There is at least 5 cards to replenish face up cards across discard pile, face up cards and blind deck
     * 3. There is at least 3 non-locomotives across discard pile, face up cards and blind deck
     *
     * @return true if rule trigger, false if rule does not trigger
     */
    private boolean shouldTriggerLocomotiveRule() {
        if (faceUpDisplay.countLocomotives() < FaceUpDisplay.LOCOMOTIVE_THRESHOLD) {
            return false;
        }

        long poolSize = trainCarCardDeck.getSize()
                + discardPile.getSize()
                + faceUpDisplay.getSize();
        long poolNonLocomotives = trainCarCardDeck.getNonLocomotiveSize()
                + discardPile.getNonLocomotiveSize()
                + faceUpDisplay.countNonLocomotives();

        return poolSize >= FaceUpDisplay.NUM_DISPLAY_CARDS
                && poolNonLocomotives >= 3;
    }

    /**
     * Whether any cost-1 draw is currently available: face-up non-locomotive or blind deck (with discard fallback).
     * Used by the soft-lock check to decide whether a player who has already spent some turn cost can still
     * legally complete their turn.
     */
    public boolean canPerformAnyCostOneDraw() {
        boolean canDrawFaceUpNonLoco = faceUpDisplay.countNonLocomotives() > 0;
        boolean canDrawFromDeck = !trainCarCardDeck.isEmpty() || !discardPile.isEmpty();
        return canDrawFaceUpNonLoco || canDrawFromDeck;
    }

        /**
     * Registers a listener notified whenever the face-up display changes.
     *
     * @param listener the listener to register on the face-up display
     */
    public void addFaceUpDisplayListener(FaceUpDisplayListener listener) {
        faceUpDisplay.addListener(listener);
    }

    /**
     * Registers a listener notified whenever the blind deck changes.
     *
     * @param listener the listener to register on the blind deck
     */
    public void addTrainCarDeckListener(TrainCarDeckListener listener) {
        trainCarCardDeck.addListener(listener);
    }

    /**
     * @return the blind draw deck
     */
    public TrainCarCardDeck getTrainCarCarDeck() {
        return trainCarCardDeck;
    }

    /**
     * @return the discard pile
     */
    public DiscardPile getDiscardPile() {
        return discardPile;
    }

    /**
     * @return the face-up display
     */
    public FaceUpDisplay getFaceUpDisplay() {
        return faceUpDisplay;
    }
}
