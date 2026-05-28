package factory;

import board.BoardMap;
import cards.DestinationTicketCard;

import java.util.List;

/**
 * Parsed contents of a map JSON file. Carries everything GameFactory needs to
 * build a game for one map variant
 *
 * @param boardMap            the cities + routes
 * @param trainPerPlayer      starting train pieces per player
 * @param initialTrainDraw    number of train cards each player draws at setup
 * @param initialDestDraw     number of destination tickets drawn at setup
 * @param initialDestMin      minimum destination tickets each player must keep
 * @param initialDestMax      maximum destination tickets each player may keep
 * @param trainDeck           train car deck composition
 * @param destinationTickets  full unshuffled destination ticket list
 */
public record MapConfig(
        BoardMap boardMap,
        int trainPerPlayer,
        int initialTrainDraw,
        int initialDestDraw,
        int initialDestMin,
        int initialDestMax,
        TrainDeckConfig trainDeck,
        List<DestinationTicketCard> destinationTickets
) {
}
