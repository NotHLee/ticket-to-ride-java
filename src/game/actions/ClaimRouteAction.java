package actions;

import actors.Player;
import board.Route;
import decks.DiscardPile;

import java.awt.*;
import java.util.Map;

public class ClaimRouteAction extends Action{

    private Route route;
    private Map<Color,Integer> cardToSpend;
    private DiscardPile discardPile;

    public ClaimRouteAction(Route route, Map<Color,Integer> cardToSpend, DiscardPile discardPile){
        this.route = route;
        this.cardToSpend = cardToSpend;
        this.discardPile = discardPile;
    }


    @Override
    public boolean validate(Player player) {




        return false;
    }

    @Override
    public int execute(Player player) {
        return 0;
    }

    @Override
    public int getTurnCost() {
        return 0;
    }
}
