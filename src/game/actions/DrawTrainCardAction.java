package actions;

import actors.Player;
import decks.TrainCarDeck;


public class DrawTrainCardAction extends Action {

    private TrainCarDeck trainCarDeck;

    public DrawTrainCardAction (TrainCarDeck trainCarDeck) {
        this.trainCarDeck = trainCarDeck;
    }

    @Override
    public boolean validate(Player player) {
        return false;
    }

    @Override
    public void execute(Player player) {



    }

}
