package interfaces;

import actors.Player;
import board.Route;
import enums.RouteColour;

import java.util.Map;

public interface RouteChoiceHandler {

    public Map<RouteColour, Integer> chooseCardsToSpend(Player player, Route route);
}
