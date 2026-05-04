package decks;

import cards.TrainCarCard;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/**
 * The five public train car cards visible to all players. Slots can be
 * individually drawn (leaving a {@code null} hole that the pool will refill)
 * or the entire display can be flushed when the locomotive-flush rule fires
 * (see {@link TrainCarCardPool}).
 *
 * @author Hao Yang
 */
public class FaceUpDisplay {

    public static final int NUM_DISPLAY_CARDS = 5;
    public static final int LOCOMOTIVE_THRESHOLD = 3;

    private final TrainCarCard[] visibleCards;
    private final List<FaceUpDisplayListener> changeListeners = new ArrayList<>();

    /**
     * Initialises the display by drawing {@link #NUM_DISPLAY_CARDS} cards from
     * the given deck.
     *
     * @param trainCarCardDeck deck used to seed the initial display
     */
    public FaceUpDisplay(TrainCarCardDeck trainCarCardDeck) {
        this.visibleCards = new TrainCarCard[NUM_DISPLAY_CARDS];
        Arrays.setAll(visibleCards, i -> trainCarCardDeck.drawCard());
    }

    /**
     * Removes the card at the given slot, leaving a {@code null} hole the pool
     * will later refill.
     *
     * @param slot index of the slot to draw from
     * @return the card that was at that slot
     */
    public TrainCarCard drawCard(int slot) {
        TrainCarCard selectedCard = visibleCards[slot];
        visibleCards[slot] = null;
        notifyListeners();
        return selectedCard;
    }

    /**
     * Writes a card directly into the given slot. Used by the pool when
     * refilling holes from the deck.
     *
     * @param slot index of the slot to write
     * @param card card to place in the slot
     */
    public void setSlot(int slot, TrainCarCard card) {
        visibleCards[slot] = card;
        notifyListeners();
    }

    /**
     * Clears every non-null slot in the display and returns the removed cards.
     * Used by the locomotive-flush rule when there are too many locomotives
     * face-up.
     *
     * @return the cards that were cleared from the display
     */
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

    /**
     * @return number of locomotive cards currently visible
     */
    public long countLocomotives() {
        return Arrays.stream(visibleCards)
                .filter(Objects::nonNull)
                .filter(TrainCarCard::isLocomotive)
                .count();
    }

    /**
     * @return number of non-locomotive cards currently visible
     */
    public long countNonLocomotives() {
        return Arrays.stream(visibleCards)
                .filter(Objects::nonNull)
                .filter(card -> !card.isLocomotive())
                .count();
    }

    /**
     * @return number of non-null slots currently in the display
     */
    public long getSize() {
        return Arrays.stream(visibleCards).filter(Objects::nonNull).count();
    }

    /**
     * @return the underlying slot array (may contain {@code null} entries for
     *     empty slots)
     */
    public TrainCarCard[] getVisibleCards() {
        return this.visibleCards;
    }

    /**
     * Registers a listener to be notified when the display changes.
     *
     * @param listener listener to register
     */
    public void addListener(FaceUpDisplayListener listener) {
        this.changeListeners.add(listener);
    }

    /**
     * Notifies all registered listeners that the display has changed.
     */
    private void notifyListeners() {
        this.changeListeners.forEach(l -> l.onFaceUpChange(this));
    }
}
