package game;

import actions.Action;
import actors.Player;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

/**
 * Responsible for rotating player turns and notifying components that listen for turn changes.
 *
 * <p>UI that typically requires notification includes CardHandPanel, DestinationHandPanel, and HeaderPanel.
 *
 * @author Hao Yang
 */
public class TurnManager {

    private Player currentPlayer;
    private final Queue<Player> turnQueue;
    private final int playerCount;
    private int turnsTaken = 0;
    private final List<TurnListener> listeners = new ArrayList<>();
    private int turnCostUsed = 0;
    private static final int MAX_COST_SINGLE_TURN = 2;

    /**
     * Constructs a TurnManager.
     *
     * @param players The starting list of game players.
     */
    public TurnManager(List<Player> players) {
        turnQueue = new ArrayDeque<>(players);
        currentPlayer = turnQueue.peek();
        playerCount = players.size();
    }

    /**
     * Completes the current player's turn, rotates the active player, and alerts listeners.
     */
    public void nextTurn() {
        turnQueue.add(turnQueue.remove());
        this.currentPlayer = turnQueue.peek();
        this.turnCostUsed = 0;
        this.turnsTaken++;
        notifyListeners();
    }

    /**
     * @return the current round number, starting at 1. Increments after every
     *     full cycle through the player queue.
     */
    public int getRoundNumber() {
        return (turnsTaken / playerCount) + 1;
    }

    /**
     * Determines if a given action can be executed based on the player's remaining turn cost.
     *
     * @param action The intended action.
     * @return true if there is sufficient cost left in this turn, false otherwise.
     */
    public boolean canExecuteAction(Action action) {
        return turnCostUsed + action.getTurnCost() <= MAX_COST_SINGLE_TURN;
    }

    /**
     * Adds the action's turn cost to the running total and checks if their turn limit is reached.
     *
     * @param action The executed action.
     * @return true if the turn actions are complete, false otherwise.
     */
    public boolean consumeTurnCostAndCheckEnd(Action action) {
        turnCostUsed += action.getTurnCost();
        return turnCostUsed >= MAX_COST_SINGLE_TURN;
    }

    /**
     * Resets the utilized turn cost during the ongoing current turn.
     */
    public void resetTurnCost() {
        turnCostUsed = 0;
    }

    /**
     * Registers a listener to monitor turn change events.
     *
     * @param listener The observer that will receive notifications.
     */
    public void addListener(TurnListener listener) {
        listeners.add(listener);
    }

    /**
     * Invokes the registered listeners to notify them of the newly active player.
     */
    private void notifyListeners() {
        listeners.forEach(l -> l.onTurnChange(currentPlayer));
    }

    /**
     * @return the player whose turn it currently is
     */
    public Player getCurrentPlayer() {
        return currentPlayer;
    }

    /**
     * @return the turn cost already spent in the current turn
     */
    public int getTurnCostUsed() {
        return turnCostUsed;
    }
}
