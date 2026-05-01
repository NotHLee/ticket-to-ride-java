package actions;

import actors.Player;
import board.BoardMap;
import board.Route;
import decks.DiscardPile;
import enums.CardColour;
import enums.RouteColour;

import java.awt.*;
import java.util.Map;

public class ClaimRouteAction extends Action{

    private Route route;
    private Map<RouteColour,Integer> cardToSpend;
    private DiscardPile discardPile;
    private BoardMap map;
    private int turnCost;

    public ClaimRouteAction(BoardMap map,Route route, Map<RouteColour,Integer> cardToSpend, DiscardPile discardPile, int turnCost){
        this.route = route;
        this.cardToSpend = cardToSpend;
        this.discardPile = discardPile;
        this.map = map;
        this.turnCost = turnCost;
    }


    @Override
    public boolean validate(Player player) {

        if (route.isClaimed()) return false;
        int totalCards = 0;
        for (int count: cardToSpend.values()){
            totalCards += count;
        }

        System.out.println(totalCards+ " "+ route.getLength());

        // check if the player got enough cards to claim
        if (totalCards != route.getLength()) return false;

        // then check if the player have enough of the card to claim the route check the colour


        Map<RouteColour, Integer> playerCards = player.getTrainCarCards();

        for (RouteColour color: cardToSpend.keySet()){
            int needed = cardToSpend.get(color);
            int owned = playerCards.getOrDefault(color,0);
            System.out.println();
            if (owned<needed){
                return false;
            }

        }




        return true;
    }

    @Override
    public int execute(Player player) {

        // need to add listerner in board map to update the ui
        for (RouteColour color: cardToSpend.keySet()){
            int count = cardToSpend.get(color);
            player.removeTrainCarCard(color,count);
        }
        // claim the route remove the card that the player have used claim the route
        map.claimRoute(route,player);
        player.addClaimRoute(route);
        player.usedTrainCar(route.getLength());

        // add player score



        // add it into discard pile

        // then update player claim route and update route is claim
        return 0;
    }

    @Override
    public int getTurnCost() {
        return turnCost;
    }
}
