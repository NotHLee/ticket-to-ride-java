package actions;

import actors.Player;
import cards.TrainCarCard;
import decks.TrainCarCardPool;

public class DrawFaceUpCardAction extends Action {

    private final TrainCarCardPool trainCarCardPool;
    private final int cardIndex;
    private final int locomotiveDrawCost;
    private final boolean targetIsLocomotive;

    public DrawFaceUpCardAction(TrainCarCardPool trainCarCardPool, int cardIndex, int turnCost, int locomotiveDrawCost) {
        super(turnCost);
        this.locomotiveDrawCost = locomotiveDrawCost;
        this.trainCarCardPool = trainCarCardPool;
        this.cardIndex = cardIndex;
        TrainCarCard[] visible = trainCarCardPool.getFaceUpDisplay().getVisibleCards();
        TrainCarCard card = (cardIndex >= 0 && cardIndex < visible.length) ? visible[cardIndex] : null;
        this.targetIsLocomotive = card != null && card.isLocomotive();
    }

    @Override
    public boolean validate(Player player) {
        TrainCarCard[] visible = trainCarCardPool.getFaceUpDisplay().getVisibleCards();
        return cardIndex >= 0
                && cardIndex < visible.length
                && visible[cardIndex] != null;
    }

    @Override
    public void execute(Player player) {
        TrainCarCard card = trainCarCardPool.getFaceUpDisplay().drawCard(cardIndex);
        player.addTrainCarCard(card);
        trainCarCardPool.settleCards();
    }

    @Override
    public int getTurnCost() {
        return targetIsLocomotive ? locomotiveDrawCost : super.getTurnCost();
    }
}