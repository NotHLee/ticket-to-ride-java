package actions;

import actions.exceptions.EmptyFaceUpSlotException;
import actors.Player;
import cards.TrainCarCard;
import decks.TrainCarCardPool;

/**
 * Action where the player picks one of the visible face-up train car cards.
 * Drawing a face-up locomotive costs more turns than drawing a regular card,
 * so the turn cost is determined at construction time based on the targeted
 * card.
 *
 * @author Hao Yang
 */
public class DrawFaceUpCardAction extends Action {

    private final TrainCarCardPool trainCarCardPool;
    private final int cardIndex;
    private final int locomotiveDrawCost;
    private final boolean targetIsLocomotive;
    private TrainCarCard drawnCard;

    /**
     * @param trainCarCardPool pool containing the face-up display and deck
     * @param cardIndex index of the chosen card in the face-up display
     * @param turnCost turn cost when the chosen card is a regular train car
     * @param locomotiveDrawCost turn cost when the chosen card is a locomotive
     */
    public DrawFaceUpCardAction(TrainCarCardPool trainCarCardPool, int cardIndex, int turnCost,
            int locomotiveDrawCost) {
        super(turnCost);
        this.locomotiveDrawCost = locomotiveDrawCost;
        this.trainCarCardPool = trainCarCardPool;
        this.cardIndex = cardIndex;
        TrainCarCard[] visible = trainCarCardPool.getFaceUpDisplay().getVisibleCards();
        TrainCarCard card = (cardIndex >= 0 && cardIndex < visible.length) ? visible[cardIndex] : null;
        this.targetIsLocomotive = card != null && card.isLocomotive();
    }

    /**
     * @param player player executing the action
     * @return {@link ActionResult#ok()} if the chosen index points to a non-null
     *     face-up card, otherwise a failure carrying an
     *     {@link EmptyFaceUpSlotException}
     */
    @Override
    public ActionResult validate(Player player) {
        TrainCarCard[] visible = trainCarCardPool.getFaceUpDisplay().getVisibleCards();
        if (cardIndex < 0 || cardIndex >= visible.length || visible[cardIndex] == null) {
            return ActionResult.failure(new EmptyFaceUpSlotException(cardIndex));
        }
        return ActionResult.ok();
    }

    /**
     * Removes the chosen card from the face-up display, adds it to the player's
     * hand, then asks the pool to refill and re-balance the display.
     *
     * @param player player drawing the card
     */
    @Override
    public void execute(Player player) {
        drawnCard = trainCarCardPool.getFaceUpDisplay().drawCard(cardIndex);
        player.addTrainCarCard(drawnCard);
        trainCarCardPool.settleCards();
    }

    @Override
    public String describeForLog(Player player) {
        String colour = drawnCard != null ? drawnCard.getColour().name().toLowerCase() : "card";
        return "draws 1 " + colour + " card from the face-up display";
    }

    /**
     * @return the locomotive draw cost when the chosen card is a locomotive,
     *     otherwise the regular turn cost
     */
    @Override
    public int getTurnCost() {
        return targetIsLocomotive ? locomotiveDrawCost : super.getTurnCost();
    }
}
