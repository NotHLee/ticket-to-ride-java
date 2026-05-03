package main;

import actions.Action;
import actors.Player;
import listeners.TurnListener;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

/**
 * Class that is responsible for rotating player turns and notifying the UI accordingly
 * UI that needs to be notified are CardHandPanel, DestinationHandPanel, HeaderPanel
 *
 * @author Hao Yang
 */
public class TurnManager {

    private Player currentPlayer;
    private final Queue<Player> turnQueue;
    private final List<TurnListener> listeners = new ArrayList<>();
    private int turnCostUsed = 0;
    private static final int MAX_TURN_COST = 2;


    public TurnManager(List<Player> players) {
        turnQueue = new ArrayDeque<>(players);
        currentPlayer = turnQueue.peek();
    }

    public void nextTurn() {
        turnQueue.add(turnQueue.remove());
        this.currentPlayer = turnQueue.peek();
        this.turnCostUsed = 0; // Automatically reset cost on turn change!
        notifyListeners();
    }

    public boolean canExecuteAction(Action action) {
        return turnCostUsed + action.getTurnCost() <= MAX_TURN_COST;
    }

    public boolean consumeTurnCostAndCheckEnd(Action action) {
        turnCostUsed += action.getTurnCost();
        return turnCostUsed >= MAX_TURN_COST;
    }

    public void resetTurnCost() {
        turnCostUsed = 0;
    }

    public void addListener(TurnListener listener) {
        listeners.add(listener);
    }

    private void notifyListeners() {
        listeners.forEach(l -> l.onTurnChange(currentPlayer));
    }

    // getters

    public Player getCurrentPlayer() {
        return currentPlayer;
    }

    public int getTurnCostUsed() {
        return turnCostUsed;
    }
}
