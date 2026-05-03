package actions;

import actors.Player;
import cards.TrainCarCard;
import decks.TrainCarCardCoordinator;

public class DrawFaceUpCardAction extends Action {

    private final TrainCarCardCoordinator trainCarCardCoordinator;
    private final int cardIndex;
    private final int locomotiveDrawCost;
    private final boolean targetIsLocomotive;

    public DrawFaceUpCardAction(TrainCarCardCoordinator trainCarCardCoordinator, int cardIndex, int turnCost, int locomotiveDrawCost) {
        super(turnCost);
        this.locomotiveDrawCost = locomotiveDrawCost;
        this.trainCarCardCoordinator = trainCarCardCoordinator;
        this.cardIndex = cardIndex;
        TrainCarCard[] visible = trainCarCardCoordinator.getFaceUpDisplay().getVisibleCards();
        TrainCarCard card = (cardIndex >= 0 && cardIndex < visible.length) ? visible[cardIndex] : null;
        this.targetIsLocomotive = card != null && card.isLocomotive();
    }

    @Override
    public boolean validate(Player player) {
        TrainCarCard[] visible = trainCarCardCoordinator.getFaceUpDisplay().getVisibleCards();
        return cardIndex >= 0
                && cardIndex < visible.length
                && visible[cardIndex] != null;
    }

    @Override
    public void execute(Player player) {
        TrainCarCard card = trainCarCardCoordinator.getFaceUpDisplay().drawCard(cardIndex);
        player.addTrainCarCard(card);
        trainCarCardCoordinator.settleCards();
    }

    @Override
    public int getTurnCost() {
        return targetIsLocomotive ? locomotiveDrawCost : super.getTurnCost();
    }
}