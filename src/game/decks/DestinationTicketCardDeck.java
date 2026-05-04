package decks;

import cards.DestinationTicketCard;

import java.util.ArrayList;
import java.util.Collections;

/**
 * A class that represent destination ticket card deck
 * @author Lim Lay Ean
 */
public class DestinationTicketCardDeck {

    private ArrayList<DestinationTicketCard> tickets;

    /**
     * a constructor for destination ticket card deck
     * @param tickets a list of destination ticket card
     */
    public DestinationTicketCardDeck(ArrayList<DestinationTicketCard> tickets){

        this.tickets = tickets;
        shuffle();
    }

    private void shuffle(){
        Collections.shuffle(tickets);
    }
    /**
     * a draw method to draw a destination card from the deck
     * @return destination ticket card
     */
    public DestinationTicketCard draw(){
        if (tickets.isEmpty()){
            throw new IllegalStateException("Destination deck is empty");

        }
        DestinationTicketCard remove = tickets.remove(0);
        return remove;

    }

    /**
     * add the card back to the deck
     * @param ticket
     */
    public void returnToBottom(DestinationTicketCard ticket){
        tickets.add(ticket);
    }

    public int getAmountCards(){
        return tickets.size();
    }



    public boolean isEmpty(){
        return tickets.isEmpty();
    }





}
