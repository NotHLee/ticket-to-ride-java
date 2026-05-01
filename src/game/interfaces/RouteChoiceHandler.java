package interfaces;

import actors.Player;
import board.Route;
import cards.TrainCarCard;

import java.awt.*;
import java.util.List;
import java.util.Map;

public interface RouteChoiceHandler {

    public Map<Color, Integer> chooseCardsToSpend(Player player, Route route);
}
