package actions;

import actors.Player;
import cards.TrainCarCard;
import decks.FaceUpDisplay;

public class DrawFaceUpCardAction extends Action {

    private final FaceUpDisplay faceUpDisplay;
    private final int cardIndex;

    public DrawFaceUpCardAction(FaceUpDisplay faceUpDisplay, int cardIndex) {
        this.faceUpDisplay = faceUpDisplay;
        this.cardIndex = cardIndex;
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
}