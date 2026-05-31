package decks;

import cards.TrainCarCard;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Objects;

/**
 * Holds train car cards that have been spent or otherwise removed from play.
 * When the blind deck runs out, the discard pile is emptied back into the
 * deck via {@link #replenish(TrainCarCardDeck)} so play can continue.
 *
 * @author Hao Yang
 */
public class DiscardPile {

    private final ArrayList<TrainCarCard> cards;

    /**
     * Constructs an empty discard pile.
     */
    public DiscardPile() {
        this.cards = new ArrayList<>();
    }

    /**
     * Adds the given cards to the discard pile, silently skipping any
     * {@code null} entries.
     *
     * @param discarded cards to add
     */
    public void addCards(Collection<TrainCarCard> discarded) {
        discarded.stream()
                .filter(Objects::nonNull)
                .forEach(this.cards::add);
    }

    /**
     * Shuffle the cards then moves every card from this discard pile into the given deck,
     * leaving the pile empty. Called when the blind deck has been exhausted.
     *
     * @param deck deck to receive the discarded cards
     */
    public void replenish(TrainCarCardDeck deck) {
        Collections.shuffle(cards);
        deck.addCards(cards);
        cards.clear();
    }

    /**
     * @return {@code true} if there are no cards in the pile
     */
    public boolean isEmpty() {
        return cards.isEmpty();
    }

    /**
     * @return total number of cards in the pile
     */
    public int getSize() {
        return cards.size();
    }

    /**
     * @return number of cards in the pile that are not locomotives
     */
    public long getNonLocomotiveSize() {
        return cards.stream()
                .filter(Objects::nonNull)
                .filter(card -> !card.isLocomotive())
                .count();
    }
}