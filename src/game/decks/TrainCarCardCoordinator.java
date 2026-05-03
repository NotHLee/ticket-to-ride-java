package decks;

import cards.TrainCarCard;

/**
 * Owns the all train car cardholders: the blind deck, the discard pile, and the
 * face-up display. Enforces the rules that link them:
 * 1, the refill cascade (Rules A + B)
 * 2. the locomotive-flush rule (Rule C)
 *
 * @author Hao Yang
 */
public class TrainCarCardCoordinator {
    private final TrainCarCardDeck trainCarCardDeck;
    private final DiscardPile discardPile;
    private final FaceUpDisplay faceUpDisplay;

    public TrainCarCardCoordinator(TrainCarCardDeck trainCarCardDeck, DiscardPile discardPile, FaceUpDisplay faceUpDisplay) {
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

    public TrainCarCardDeck getTrainCarCarDeck() {
        return trainCarCardDeck;
    }

    public DiscardPile getDiscardPile() {
        return discardPile;
    }

    public FaceUpDisplay getFaceUpDisplay() {
        return faceUpDisplay;
    }
}
