package interfaces;

import cards.DestinationTicketCard;

import java.util.ArrayList;

public interface TicketChoiceHandler {

    ArrayList<DestinationTicketCard> chooseTickets(
            ArrayList<DestinationTicketCard> drawn, int minKeep);
}
