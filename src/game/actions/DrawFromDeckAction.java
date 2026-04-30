package actions;

import actors.Player;
import cards.TrainCarCard;
import decks.TrainCarDeck;

public class DrawFromDeckAction extends Action {

    private final TrainCarDeck trainCarDeck;
    private final int turnCost;

    public DrawFromDeckAction(TrainCarDeck trainCarDeck, int turnCost) {

        this.trainCarDeck = trainCarDeck;
        this.turnCost = turnCost;
    }

    @Override
    public boolean validate(Player player) {
        return !trainCarDeck.isEmpty();
    }

    @Override
    public int execute(Player player) {
        TrainCarCard card = trainCarDeck.drawCard();
        player.addTrainCarCard(card);
        return 0;
    }

    @Override
    public int getTurnCost() {
        return turnCost;
    }
}