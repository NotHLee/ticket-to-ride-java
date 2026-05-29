package actions;

import actions.exceptions.EmptyTrainDeckException;
import actors.Player;
import cards.TrainCarCard;
import decks.TrainCarCardPool;

/**
 * Action where the player draws the top train car card from the deck (a blind
 * draw, as opposed to picking from the face-up display).
 *
 * @author Hao Yang
 */
public class DrawFromDeckAction extends Action {

    private final TrainCarCardPool trainCarCardPool;

    /**
     * @param trainCarCardPool pool containing the deck to draw from
     * @param turnCost number of turns this draw consumes
     */
    public DrawFromDeckAction(TrainCarCardPool trainCarCardPool, int turnCost) {
        super(turnCost);
        this.trainCarCardPool = trainCarCardPool;
    }

    /**
     * @param player player executing the action
     * @return {@link ActionResult#ok()} if the train car deck still has cards
     *     to draw, otherwise a failure carrying an {@link EmptyTrainDeckException}
     */
    @Override
    public ActionResult validate(Player player) {
        if (trainCarCardPool.getTrainCarCarDeck().isEmpty()) {
            return ActionResult.failure(new EmptyTrainDeckException());
        }
        return ActionResult.ok();
    }

    /**
     * Draws the top card of the deck, adds it to the player's hand, and asks
     * the pool to refill and re-balance the face-up display.
     *
     * @param player player drawing the card
     */
    @Override
    public void execute(Player player) {
        TrainCarCard card = trainCarCardPool.getTrainCarCarDeck().drawCard();
        player.addTrainCarCard(card);
        trainCarCardPool.settleCards();
    }

    @Override
    public String describeForLog(Player player) {
        return "draws 1 blind train car card";
    }
}
