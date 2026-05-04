package game;

import actors.Player;

/**
 * Observer for turn changes. UI components implement this to refresh whenever
 * the turn rotates to a new player.
 *
 * @author Hao Yang
 */
public interface TurnListener {

    /**
     * Called when the active player has changed.
     *
     * @param currentPlayer The player whose turn has just begun.
     */
    void onTurnChange(Player currentPlayer);
}
