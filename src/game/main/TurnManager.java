package main;

import actors.Player;
import interfaces.listeners.TurnManagerListener;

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
    private final List<TurnManagerListener> listeners =  new ArrayList<>();

    public TurnManager(List<Player> players) {
        turnQueue = new ArrayDeque<>(players);
        currentPlayer = turnQueue.peek();
    }

    public void nextTurn() {
        // rotate the queue to next player
        turnQueue.add(turnQueue.remove());

        // set next player as current player and notify UI
        this.currentPlayer = turnQueue.peek();
        notifyListeners();
    }

    public Player getCurrentPlayer() {
        return currentPlayer;
    }

    public void addListener(TurnManagerListener listener) {
        listeners.add(listener);
    }

    public void notifyListeners() {
        listeners.forEach(l -> l.onTurnChange(currentPlayer));
    }
}
