package interfaces;

import board.BoardMap;
import decks.DestinationTicketCardDeck;

public interface DestinationDeckFactory {

    public DestinationTicketCardDeck createDeck(BoardMap map);
}
