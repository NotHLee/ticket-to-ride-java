package interfaces;

import actors.Player;
import board.Route;
import enums.CardColour;

import java.util.Map;

public interface RouteChoiceHandler {

    public Map<CardColour, Integer> chooseCardsToSpend(Player player, Route route);
}
