package actions;

import actors.Player;
import cards.TrainCarCard;
import decks.TrainCarDeck;


public class DrawTrainCardAction extends Action {

    private final TrainCarDeck trainCarDeck;
    private Player player;

    public DrawTrainCardAction (TrainCarDeck trainCarDeck) {
        this.trainCarDeck = trainCarDeck;
    }

    @Override
    public boolean validate(Player player) {
        return false;
    }

    @Override
    public int execute(Player player) {
        TrainCarCard selectedCard = trainCarDeck.drawCard();
        player.addTrainCarCard(selectedCard);
        return 1;
    }

}
