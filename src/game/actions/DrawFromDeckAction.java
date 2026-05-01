package actions;

import actors.Player;
import cards.TrainCarCard;
import decks.TrainCarCardDeck;

public class DrawFromDeckAction extends Action {

    private final TrainCarCardDeck trainCarCardDeck;
    private final int turnCost;

    public DrawFromDeckAction(TrainCarCardDeck trainCarCardDeck, int turnCost) {

        this.trainCarCardDeck = trainCarCardDeck;
        this.turnCost = turnCost;
    }

    @Override
    public boolean validate(Player player) {
        return !trainCarCardDeck.isEmpty();
    }

    @Override
    public int execute(Player player) {
        TrainCarCard card = trainCarCardDeck.drawCard();
        player.addTrainCarCard(card);
        return 0;
    }

    @Override
    public int getTurnCost() {
        return turnCost;
    }
}