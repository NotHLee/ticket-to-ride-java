package factory;

import cards.TrainCarCard;
import decks.TrainCarDeck;
import enums.CardColour;
import interfaces.TrainCarDeckFactory;

import java.util.ArrayDeque;
import java.util.List;
import java.util.Queue;

public class LondonTrainCarDeckFactory implements TrainCarDeckFactory {

    @Override
    public TrainCarDeck createDeck() {
        TrainCarDeck deck = new TrainCarDeck();

        // 12 cards for each colour
        for (CardColour colour: CardColour.values()) {
            for (int i = 0; i < colour.amount; i++) {
                deck.addCard(new TrainCarCard(colour));
            }
        }

        return deck;
    }
}
