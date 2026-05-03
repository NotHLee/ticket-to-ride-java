package actions;

import actors.Player;
import cards.TrainCarCard;
import decks.TrainCarCardPool;

public class DrawFromDeckAction extends Action {

    private final TrainCarCardPool trainCarCardPool;

    public DrawFromDeckAction(TrainCarCardPool trainCarCardPool, int turnCost) {
        super(turnCost);
        this.trainCarCardPool = trainCarCardPool;
    }

    @Override
    public boolean validate(Player player) {
        return !trainCarCardPool.getTrainCarCarDeck().isEmpty();
    }

    @Override
    public void execute(Player player) {
        TrainCarCard card = trainCarCardPool.getTrainCarCarDeck().drawCard();
        player.addTrainCarCard(card);
        trainCarCardPool.settleCards();
    }
}