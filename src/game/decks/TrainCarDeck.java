package decks;

import cards.TrainCarCard;

import java.util.List;

public class TrainCarDeck {

    public List<TrainCarCard> cards;

    public TrainCarDeck(List<TrainCarCard> cards) {
        this.cards = cards;
    }

    public TrainCarCard drawCard() {
        return cards.getFirst();
    }
}
