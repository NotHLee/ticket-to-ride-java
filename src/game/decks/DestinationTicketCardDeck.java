package decks;

import cards.DestinationTicketCard;

import java.util.ArrayList;
import java.util.Collections;

/**
 * Deck of destination ticket cards. Cards are drawn from the top (index 0) and
 * unwanted draws are returned to the bottom of the deck so they don't come
 * straight back on the next draw.
 *
 * @author Lim Lay Ean
 */
public class DestinationTicketCardDeck {

    private final ArrayList<DestinationTicketCard> tickets;

    /**
     * @param tickets the initial (typically pre-shuffled) list of destination
     *     ticket cards
     */
    public DestinationTicketCardDeck(ArrayList<DestinationTicketCard> tickets){

        this.tickets = tickets;
        shuffle();
    }

    private void shuffle(){
        Collections.shuffle(tickets);
    }
    /**
     * Draws the top destination ticket card from the deck.
     *
     * @return the drawn card
     * @throws IllegalStateException if the deck is empty
     */
    public DestinationTicketCard draw() {
        if (tickets.isEmpty()) {
            throw new IllegalStateException("Destination deck is empty");
        }
        return tickets.removeFirst();
    }

    /**
     * Returns a ticket card to the bottom of the deck (used when a player
     * declines to keep one of the cards they drew).
     *
     * @param ticket the ticket card to return
     */
    public void returnToBottom(DestinationTicketCard ticket) {
        tickets.add(ticket);
    }

    /**
     * @return number of cards currently in the deck
     */
    public int getAmountCards() {
        return tickets.size();
    }

    /**
     * @return {@code true} if the deck has no cards left
     */
    public boolean isEmpty() {
        return tickets.isEmpty();
    }
}
