package actions;

import actors.Player;
import cards.TrainCarCard;
import decks.TrainCarDeck;

public class DrawFromDeckAction extends Action {

    private final TrainCarDeck trainCarDeck;

    public DrawFromDeckAction(TrainCarDeck trainCarDeck) {
        this.trainCarDeck = trainCarDeck;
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
}