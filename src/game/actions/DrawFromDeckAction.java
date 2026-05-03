package actions;

import actors.Player;
import cards.TrainCarCard;
import decks.TrainCarCardCoordinator;
import decks.TrainCarCardDeck;

public class DrawFromDeckAction extends Action {

    private final TrainCarCardCoordinator trainCarCardCoordinator;
    public static final int DRAW_COST = 1;

    public DrawFromDeckAction(TrainCarCardCoordinator trainCarCardCoordinator) {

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

    @Override
    public int getTurnCost() {
        return DRAW_COST;
    }
}