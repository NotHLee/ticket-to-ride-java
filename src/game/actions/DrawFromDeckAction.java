package actions;

import actors.Player;
import cards.TrainCarCard;
import decks.TrainCarCardCoordinator;
import decks.TrainCarCardDeck;

public class DrawFromDeckAction extends Action {

    private final TrainCarCardCoordinator trainCarCardCoordinator;

    public DrawFromDeckAction(TrainCarCardCoordinator trainCarCardCoordinator, int turnCost) {
        super(turnCost);
        this.trainCarCardCoordinator = trainCarCardCoordinator;
    }

    @Override
    public boolean validate(Player player) {
        return !trainCarCardCoordinator.getTrainCarCarDeck().isEmpty();
    }

    @Override
    public void execute(Player player) {
        TrainCarCard card = trainCarCardCoordinator.getTrainCarCarDeck().drawCard();
        player.addTrainCarCard(card);
        trainCarCardCoordinator.settleCards();
    }
}