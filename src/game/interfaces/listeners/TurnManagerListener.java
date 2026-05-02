package interfaces.listeners;

import actors.Player;

public interface TurnManagerListener {
    void onTurnChange(Player currentPlayer);
}
