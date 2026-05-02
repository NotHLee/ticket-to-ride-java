package actions;

import actors.Player;
import board.BoardMap;
import board.Route;
import cards.TrainCarCard;
import decks.DiscardPile;
import enums.CardColour;
import scoring.EndGameBonusManager;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class ClaimRouteAction extends Action{

    private Route route;
    private Map<CardColour,Integer> cardToSpend;
    private DiscardPile discardPile;
    private BoardMap map;
    private int turnCost;
    private EndGameBonusManager endGameBonusManager;
    private int playerCount;

    public ClaimRouteAction(BoardMap map,
                            Route route, Map<CardColour,Integer> cardToSpend,
                            DiscardPile discardPile, EndGameBonusManager endGameBonusManager, int turnCost,
                            int playerCount){
        this.route = route;
        this.cardToSpend = cardToSpend;
        this.discardPile = discardPile;
        this.map = map;
        this.turnCost = turnCost;
        this.endGameBonusManager = endGameBonusManager;
        this.playerCount = playerCount;
    }


    @Override
    public boolean validate(Player player) {

        //if (route.isClaimed()) return false;

        if (!route.getConnection().canBeClaimBy(player,playerCount)){
            return false;
        }
        int totalCards = 0;
        for (int count: cardToSpend.values()){
            totalCards += count;
        }

        //System.out.println(totalCards+ " "+ route.getLength());

        // check if the player got enough cards to claim
        if (totalCards != route.getLength()) return false;

        // then check if the player have enough of the card to claim the route check the colour

//
//        Map<CardColour, List<TrainCarCard>> playerCards = player.getTrainCarCards();
//
//        for (CardColour color: cardToSpend.keySet()){
//            int needed = cardToSpend.get(color);
//            int owned = playerCards.getOrDefault(color,new ArrayList<>()).size();
//            System.out.println();
//            if (owned<needed){
//                return false;
//            }
//
//        }
//



        return true;
    }

    @Override
    public int execute(Player player) {
        System.out.println("are u executing claim route?");

        // need to add listener in board map to update the ui
        List<TrainCarCard> cardRemove = new ArrayList<>();
        for (CardColour color: cardToSpend.keySet()){
            int count = cardToSpend.get(color);
            cardRemove.addAll(player.removeTrainCarCardByColour(color,count));
        }


        // claim the route remove the card that the player have used claim the route
        map.claimRoute(route,player);
        player.addClaimRoute(route);
        player.usedTrainCar(route.getLength());

//        // add player score
//        endGameBonusManager.setStrategy(new RouteEndGameBonusStrategy(route));
//        endGameBonusManager.updateScores(List.of(player));

        player.addScore(route.getLength()); // TODO not correct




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
