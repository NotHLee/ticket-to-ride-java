package actions;

import actors.Player;
import cards.TrainCarCard;
import decks.FaceUpDisplay;

public class DrawFaceUpCardAction extends Action {

    private final FaceUpDisplay faceUpDisplay;
    private final int cardIndex;
    private final int turnCost;

    public DrawFaceUpCardAction(FaceUpDisplay faceUpDisplay, int cardIndex, int turnCost) {
        this.faceUpDisplay = faceUpDisplay;
        this.cardIndex = cardIndex;
        this.turnCost = turnCost;
    }

    @Override
    public boolean validate(Player player) {
        TrainCarCard[] visible = faceUpDisplay.getVisibleCards();
        return cardIndex >= 0
                && cardIndex < visible.length
                && visible[cardIndex] != null;
    }

    @Override
    public int execute(Player player) {
        TrainCarCard card = faceUpDisplay.drawCard(cardIndex);
        player.addTrainCarCard(card);
        return 0;
    }

    @Override
    public int getTurnCost() {
        return turnCost;
    }
}