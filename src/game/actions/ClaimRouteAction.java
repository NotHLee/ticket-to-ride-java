package actions;

import actors.Player;
import board.Route;
import decks.DiscardPile;
import enums.CardColour;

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

        int totalCards = 0;
        for (int count: cardToSpend.values()){
            totalCards += count;
        }

        System.out.println(totalCards+ " "+ route.getLength());

        // check if the player got enough cards to claim
        if (totalCards != route.getLength()) return false;

        Map<CardColour, Integer> playerCards = player.getTrainCarCards();
        for (Color color: cardToSpend.keySet()){
            int needed = cardToSpend.get(color);
            int owned = playerCards.getOrDefault(color,0);
            if (owned<needed){
                return false;
            }

        }

        // if route is not gray then we need to check  card is not a wild card and also does not match the route colour then its invalid to do this action
        if (!route.isWild()){
            for (Color color: cardToSpend.keySet()){
                if (!color.equals(Color.GRAY) && !color.equals(route.getColour())){
                    return false;
                }
            }
        }

//        if (route.isWild()){
//            Color chosenColour = null;
//            for (Color color: cardToSpend.keySet()){
//                if(!color.equals())
//            }
//        }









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
