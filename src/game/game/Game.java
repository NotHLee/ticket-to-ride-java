package game;

import actions.Action;
import actors.Player;
import board.BoardMap;
import decks.DestinationTicketCardDeck;
import decks.TrainCarCardPool;
import log.ActionLog;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Represents the main state of the Ticket to Ride game.
 *
 * <p>This class orchestrates the core game components, delegating turn handling
 * to {@link TurnManager} and the end-game lifecycle (final round, scoring and
 * winner determination) to {@link EndGameManager}.
 *
 * @author Lim Lay Ean, Look Wing Yan
 */
public class Game {

    // game components
    private final ArrayList<Player> players;
    private final BoardMap maps;
    private final DestinationTicketCardDeck destTicketCardDeck;
    private final TrainCarCardPool trainCarCardPool;
    private final TurnManager turnManager;
    private final EndGameManager endGameManager;
    private final ActionLog actionLog = new ActionLog();

    /**
     * Constructs the main Game instance.
     *
     * @param maps The board map containing routes and cities.
     * @param players The list of players playing the game.
     * @param trainCarCardPool The manager for all train car card sources (deck, face up, discard).
     * @param turnManager The manager responsible for rotating turns.
     * @param endGameManager The manager responsible for the final round, scoring and winners.
     * @param destTicketCardDeck The deck for drawing destination tickets.
     */
    public Game(BoardMap maps, ArrayList<Player> players,
                TrainCarCardPool trainCarCardPool,
                TurnManager turnManager,
                EndGameManager endGameManager,
                DestinationTicketCardDeck destTicketCardDeck) {
        this.maps = maps;
        this.players = players;
        this.trainCarCardPool = trainCarCardPool;
        this.turnManager = turnManager;
        this.endGameManager = endGameManager;
        this.destTicketCardDeck = destTicketCardDeck;
    }

    /**
     * Advances the game to the next player's turn.
     */
    public void nextTurn() {
        turnManager.nextTurn();
    }

    /**
     * Checks whether a specific action can be executed in the current turn.
     *
     * @param action The action to check.
     * @return true if the action meets the turn cost requirements, false otherwise.
     */
    public boolean canExecuteAction(Action action) {
        return turnManager.canExecuteAction(action);
    }

    /**
     * Consumes the necessary turn cost for the executed action and checks if the turn ends.
     *
     * @param action The action that was executed.
     * @return true if the player's turn is now over, false otherwise.
     */
    public boolean checkTurnEnd(Action action) {
        return turnManager.consumeTurnCostAndCheckEnd(action);
    }

    /**
     * Detects a draw soft-lock during a player's turn.
     *
     * <p>A soft-lock occurs if a player has spent some turn cost (e.g., drawing one card) but no
     * valid cost-1 draw actions remain available in the train car card pool.
     *
     * @return true if the player is stuck and their turn must end forcibly, false otherwise.
     */
    public boolean isPlayerStuck() {
        if (turnManager.getTurnCostUsed() == 0) {
            return false;
        }
        return !trainCarCardPool.canPerformAnyCostOneDraw();
    }

    /**
     * Registers a listener to monitor turn changes.
     *
     * @param listener The listener to add.
     */
    public void addTurnListener(TurnListener listener) {
        turnManager.addListener(listener);
    }

    /**
     * Resets the accumulated turn cost used in the current turn back to zero.
     */
    public void resetTurnCost() {
        turnManager.resetTurnCost();
    }

    /**
     * Checks whether the current game state triggers the final round condition.
     *
     * @param player The current player who recently finished an action.
     */
    public void checkFinalRound(Player player) {
        endGameManager.checkFinalRound(player);
    }

    /**
     * Decrements the remaining final turn count if the game is in the final round.
     */
    public void advanceFinalTurn() {
        endGameManager.advanceFinalTurn();
    }

    /**
     * Determines whether the final round itself has entirely concluded.
     *
     * @return true if all final turns have been exhausted, false otherwise.
     */
    public boolean isFinalRoundOver() {
        return endGameManager.isFinalRoundOver();
    }

    /**
     * Formally ends the game, applying all bonus strategies and finding the winner(s).
     *
     * @return A list of players who have tied for the win, or a single winner.
     */
    public List<Player> endGame() {
        return endGameManager.endGame();
    }

    /**
     * Getters
     */
    public boolean isFinalRound() {
        return endGameManager.isFinalRound();
    }

    public boolean isGameEnd() {
        return endGameManager.isGameEnd();
    }

    public TrainCarCardPool getTrainCarCardCoordinator() {
        return trainCarCardPool;
    }

    public BoardMap getMaps() {
        return maps;
    }

    public DestinationTicketCardDeck getDestTicketCardDeck() {
        return destTicketCardDeck;
    }

    public Player getCurrentPlayer() {
        return turnManager.getCurrentPlayer();
    }

    public List<Player> getPlayers() {
        return Collections.unmodifiableList(players);
    }

    public int getRoundNumber() {
        return turnManager.getRoundNumber();
    }

    public ActionLog getActionLog() {
        return actionLog;
    }
}