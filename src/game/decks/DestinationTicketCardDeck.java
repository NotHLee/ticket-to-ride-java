package decks;

import cards.DestinationTicketCard;

import java.util.ArrayList;
import java.util.Collections;

public class DestinationTicketCardDeck {

    private ArrayList<DestinationTicketCard> tickets;

    public DestinationTicketCardDeck(ArrayList<DestinationTicketCard> tickets){
        this.tickets = tickets;
    }

    public DestinationTicketCard draw(){
        if (tickets.isEmpty()){
            throw new IllegalStateException("Destination deck is empty");

        }
        DestinationTicketCard remove = tickets.remove(0);
        return remove;

    }

    public int getAmountCards(){
        return tickets.size();
    }

    public void shuffle(){
        Collections.shuffle(tickets);
    }

    public void returnToBottom(DestinationTicketCard ticket){
        tickets.add(ticket);
    }

    public boolean isEmpty(){
        return tickets.isEmpty();
    }





}
