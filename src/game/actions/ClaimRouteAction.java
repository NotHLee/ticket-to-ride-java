package actions;

import actors.Player;
import board.BoardMap;
import board.Route;
import board.RouteScore;
import cards.TrainCarCard;
import decks.DiscardPile;
import enums.CardColour;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class ClaimRouteAction extends Action{

    private final Route claimRoute;
    private final Map<CardColour,Integer> cardToSpend;
    private final DiscardPile discardPile;
    private final BoardMap map;
    private final int turnCost;
    private final int playerCount;

    public ClaimRouteAction(BoardMap map,
                            Route route, Map<CardColour,Integer> cardToSpend,
                            DiscardPile discardPile, int turnCost,
                            int playerCount){
        this.claimRoute = route;
        this.cardToSpend = cardToSpend;
        this.discardPile = discardPile;
        this.map = map;
        this.turnCost = turnCost;
        this.playerCount = playerCount;
    }

    @Override
    public boolean validate(Player player) {

        return claimRoute.canClaim(player,cardToSpend,playerCount);

    }

    @Override
    public int execute(Player player) {

        // need to add listener in board map to update the ui
        List<TrainCarCard> cardRemove = new ArrayList<>();
        for (CardColour color: cardToSpend.keySet()){
            int count = cardToSpend.get(color);
            cardRemove.addAll(player.removeTrainCarCardByColour(color,count));
        }


        // claim the route remove the card that the player have used claim the route
        map.claimRoute(claimRoute,player);

        player.addClaimRoute(claimRoute);
        player.usedTrainCar(claimRoute.getLength());

        int routeScore = RouteScore.getRouteScore(claimRoute);
        player.addScore(routeScore);

        // add it into discard pile
        discardPile.addCards(cardRemove);



        // then update player claim route and update route is claim
        return 0;
    }

    @Override
    public int getTurnCost() {
        return turnCost;
    }
}
