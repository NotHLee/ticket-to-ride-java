package actions;

import actors.Player;
import board.BoardMap;
import board.Route;
import board.RouteScore;
import cards.TrainCarCard;
import decks.TrainCarCardPool;
import enums.CardColour;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * Action where the player claims a route on the board by spending a matching
 * set of train car cards. Executing this action removes the spent cards from
 * the player's hand into the discard pile, marks the route as owned, deducts
 * the corresponding number of train car pieces, and awards the route's score.
 *
 * @author Lim Lay Ean
 */
public class ClaimRouteAction extends Action {

    private final Route claimRoute;
    private final Map<CardColour,Integer> cardToSpend;
    private final TrainCarCardPool trainCarCardPool;
    private final BoardMap map;
    private final int playerCount;

    /**
     * Constructor of Claim Action Route
     * @param map Boardmap that the route is in
     * @param route the route that is claim
     * @param cardToSpend cards to claim the route
     * @param trainCarCardPool pool containing the all train car card containers
     * @param turnCost cost of turn
     * @param playerCount number of players in this game
     */
    public ClaimRouteAction(BoardMap map,
                            Route route, Map<CardColour,Integer> cardToSpend,
                            TrainCarCardPool trainCarCardPool, int turnCost,
                            int playerCount){
        super(turnCost);
        this.claimRoute = route;
        this.cardToSpend = cardToSpend;
        this.trainCarCardPool = trainCarCardPool;
        this.map = map;
        this.playerCount = playerCount;
    }

    /**
     * Validates the claim by delegating to the route, which checks that the
     * player owns the required cards and that the route is still claimable
     * given the current player count (e.g. double-route rules).
     *
     * @param player player executing the action
     * @return {@code true} if the player can legally claim this route with the
     *     specified cards
     */
    @Override
    public boolean validate(Player player) {
        return claimRoute.canClaim(player, cardToSpend, playerCount);
    }

    /**
     * Executes the claim: removes the spent cards from the player's hand and
     * sends them to the discard pile, marks the route as owned by the player,
     * decrements the player's remaining train cars by the route's length, and
     * awards the route's score.
     *
     * @param player player doing the action
     */
    @Override
    public void execute(Player player) {

        List<TrainCarCard> cardRemove = new ArrayList<>();
        for (CardColour color : cardToSpend.keySet()) {
            int count = cardToSpend.get(color);
            cardRemove.addAll(player.removeTrainCarCardByColour(color, count));
        }

        map.claimRoute(claimRoute, player);

        player.addClaimRoute(claimRoute);
        player.usedTrainCar(claimRoute.getLength());

        int routeScore = RouteScore.getRouteScore(claimRoute);
        player.addScore(routeScore);

        trainCarCardPool.getDiscardPile().addCards(cardRemove);
        trainCarCardPool.settleCards();
    }
}
