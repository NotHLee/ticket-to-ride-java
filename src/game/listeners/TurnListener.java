package listeners;

import actors.Player;

public interface TurnListener {
    void onTurnChange(Player currentPlayer);
}
