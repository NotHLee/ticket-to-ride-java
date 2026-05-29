package game;

import actions.Action;
import actors.Player;
import board.BoardMap;
import bonus.EndGameBonusStrategy;
import decks.DestinationTicketCardDeck;
import decks.TrainCarCardPool;
import log.ActionLog;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents the main state of the Ticket to Ride game.
 *
 * <p>This class manages the core game components, turn changes, action validation, and checking
 * end-game conditions to calculate final scores and determine the winner(s).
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
    private final List<EndGameBonusStrategy> endGameBonusStrategies;
    private final ActionLog actionLog = new ActionLog();

    // end game flags & variables
    private boolean finalRound = false;
    private int finalTurns;
    private boolean gameEnd = false;

    /**
     * Constructs the main Game instance.
     *
     * @param maps The board map containing routes and cities.
     * @param players The list of players playing the game.
     * @param trainCarCardPool The manager for all train car card sources (deck, face up, discard).
     * @param turnManager The manager responsible for rotating turns.
     * @param endGameBonusStrategies The strategies used to calculate extra points at game end.
     * @param destTicketCardDeck The deck for drawing destination tickets.
     */
    public Game(BoardMap maps, ArrayList<Player> players,
                TrainCarCardPool trainCarCardPool,
                TurnManager turnManager,
                List<EndGameBonusStrategy> endGameBonusStrategies,
                DestinationTicketCardDeck destTicketCardDeck) {
        this.maps = maps;
        this.players = players;
        this.trainCarCardPool = trainCarCardPool;
        this.turnManager = turnManager;
        this.endGameBonusStrategies = endGameBonusStrategies;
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
     * Checks whether the current game state triggers the final round condition.
     *
     * <p>The final round is triggered when a player's remaining train cars fall to 2 or fewer.
     *
     * @param player The current player who recently finished an action.
     */
    public void checkFinalRound(Player player) {
        if (!finalRound && player.getTrainCar() <= 2) {
            finalRound = true;
            finalTurns = players.size();
        }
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
     * Determines whether the final round itself has entirely concluded.
     *
     * @return true if all final turns have been exhausted, false otherwise.
     */
    public boolean isFinalRoundOver() {
        return finalRound && finalTurns < 0;
    }

    /**
     * Decrements the remaining final turn count if the game is in the final round.
     */
    public void advanceFinalTurn() {
        if (isFinalRound()) {
            finalTurns--;
        }
    }

    /**
     * Formally ends the game, applying all bonus strategies and finding the winner(s).
     *
     * @return A list of players who have tied for the win, or a single winner.
     */
    public List<Player> endGame() {
        calculateFinalScore();
        gameEnd = true;
        return findWinners();
    }

    /**
     * Computes the final scores by executing all end-game bonus strategies.
     */
    private void calculateFinalScore() {
        Map<Player, Integer> results = new HashMap<>();

        for (EndGameBonusStrategy strategy : endGameBonusStrategies) {
            Map<Player, Integer> scores = strategy.calculateBonus(players);

            // merge hash maps to one
            for (Map.Entry<Player, Integer> entry : scores.entrySet()) {
                results.merge(entry.getKey(), entry.getValue(), Integer::sum);
            }
        }

        // update score of players according to bonus hash map
        for (Map.Entry<Player, Integer> entry : results.entrySet()) {
            entry.getKey().addScore(entry.getValue());
        }
    }

    /**
     * Finds the winner(s) of the game according to score and tie-breaker rules.
     *
     * @return A list of the winning player(s).
     */
    private List<Player> findWinners() {

        // highest score
        int highestScore = Integer.MIN_VALUE;
        List<Player> candidates = new ArrayList<>();

        for (Player player : players) {
            if (player.getScore() > highestScore) {
                highestScore = player.getScore();
                candidates.clear();
                candidates.add(player);
            } else if (player.getScore() == highestScore) {
                candidates.add(player);
            }
        }

        // tie breaker 1 - completed most destination tickets
        if (candidates.size() > 1) {
            int mostTickets = Integer.MIN_VALUE;
            List<Player> filtered = new ArrayList<>();
            for (Player player : candidates) {
                if (player.getCompletedTicketCount() > mostTickets) {
                    mostTickets = player.getCompletedTicketCount();
                    filtered.clear();
                    filtered.add(player);
                } else if (player.getCompletedTicketCount() == mostTickets) {
                    filtered.add(player);
                }
            }

            candidates = filtered;
        }

        // tie breaker 2 - longest path bonus
        if (candidates.size() > 1) {
            List<Player> filtered = new ArrayList<>();

            for (Player player : candidates) {
                if (player.getHasLongestPathBonus()) {
                    filtered.add(player);
                }
            }

            if (!filtered.isEmpty()) {
                candidates = filtered;
            }
        }
        return candidates;
    }

    /**
     * Getters
     */
    public boolean isFinalRound() {
        return finalRound;
    }

    public boolean isGameEnd() {
        return gameEnd;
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
