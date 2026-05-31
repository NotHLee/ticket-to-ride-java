package game;

import actors.Player;
import board.BoardMap;
import decks.DestinationTicketCardDeck;
import decks.TrainCarCardPool;
import log.ActionLog;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Holds the core state of the Ticket to Ride game: the players, the board, the
 * train car card sources, the destination ticket deck and the action log.
 *
 * Turn handling and the end-game lifecycle are owned by {@link GameController}
 * (through {@link TurnManager} and {@link EndGameManager}); this class is purely
 * the shared game state those collaborators operate on.
 *
 * @author Lim Lay Ean, Look Wing Yan
 */
public class Game {

    // game components
    private final ArrayList<Player> players;
    private final BoardMap maps;
    private final DestinationTicketCardDeck destTicketCardDeck;
    private final TrainCarCardPool trainCarCardPool;
    private final ActionLog actionLog = new ActionLog();

    /**
     * Constructs the main Game instance.
     *
     * @param maps The board map containing routes and cities.
     * @param players The list of players playing the game.
     * @param trainCarCardPool The manager for all train car card sources (deck, face up, discard).
     * @param destTicketCardDeck The deck for drawing destination tickets.
     */
    public Game(BoardMap maps, ArrayList<Player> players,
                TrainCarCardPool trainCarCardPool,
                DestinationTicketCardDeck destTicketCardDeck) {
        this.maps = maps;
        this.players = players;
        this.trainCarCardPool = trainCarCardPool;
        this.destTicketCardDeck = destTicketCardDeck;
    }

    /**
     * @return the pool owning the deck, discard pile, and face-up display
     */
    public TrainCarCardPool getTrainCarCardCoordinator() {
        return trainCarCardPool;
    }

    /**
     * @return the board map
     */
    public BoardMap getMaps() {
        return maps;
    }

    /**
     * @return the destination ticket deck
     */
    public DestinationTicketCardDeck getDestTicketCardDeck() {
        return destTicketCardDeck;
    }

    /**
     * @return an unmodifiable view of the players
     */
    public List<Player> getPlayers() {
        return Collections.unmodifiableList(players);
    }

    /**
     * @return the action log
     */
    public ActionLog getActionLog() {
        return actionLog;
    }
}
