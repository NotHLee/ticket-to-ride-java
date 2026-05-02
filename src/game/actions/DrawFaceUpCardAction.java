package actions;

import actors.Player;
import cards.TrainCarCard;
import decks.FaceUpDisplay;

public class DrawFaceUpCardAction extends Action {

    private final FaceUpDisplay faceUpDisplay;
    private final int cardIndex;
    public static final int NON_LOCOMOTIVE_DRAW_COST = 1;
    public static final int LOCOMOTIVE_DRAW_COST = 2;

    private final boolean targetIsLocomotive;
    private final boolean targetIsSingleNonLocomotive;

    public DrawFaceUpCardAction(FaceUpDisplay faceUpDisplay, int cardIndex) {
        this.faceUpDisplay = faceUpDisplay;
        this.cardIndex = cardIndex;
        TrainCarCard[] visible = faceUpDisplay.getVisibleCards();
        TrainCarCard card = (cardIndex >= 0 && cardIndex < visible.length) ? visible[cardIndex] : null;
        this.targetIsLocomotive = card != null && card.isLocomotive();
        this.targetIsSingleNonLocomotive = faceUpDisplay.countNonLocomotives() == 1;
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
        // TODO: hotfix to prevent soft locking
        // if 1/5 card is non-locomotive, we will end turn after taking that card
        if (targetIsSingleNonLocomotive) {
            return LOCOMOTIVE_DRAW_COST;
        }
        return getTurnCost();
    }

    @Override
    public int getTurnCost() {
        return targetIsLocomotive ? LOCOMOTIVE_DRAW_COST : NON_LOCOMOTIVE_DRAW_COST;
    }
}