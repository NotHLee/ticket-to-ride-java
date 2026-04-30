package interfaces;

import actors.Player;

public interface TurnNotificationHandler {

    public void notifyTurnChange(Player player);
}
