package factory;

import cards.TrainCarCard;
import decks.TrainCarCardDeck;
import enums.CardColour;
import enums.RouteColour;
import interfaces.TrainCarDeckFactory;

import java.util.*;
import java.util.List;

public class LondonTrainCarDeckFactory implements TrainCarDeckFactory {
    public LondonTrainCarDeckFactory() {
    }

    public static final int PER_COLOR_TRAIN_AMOUNT = 6;
    public static final int LOCOMOTIVE_AMOUNT = 8;

    @Override
    public TrainCarCardDeck createDeck() {

        List<TrainCarCard> cards = new ArrayList<>();
        List<RouteColour> trainColours = List.of(
                RouteColour.PINK, RouteColour.BLUE, RouteColour.YELLOW,
                RouteColour.ORANGE, RouteColour.BLACK, RouteColour.GREEN);

        trainColours.forEach(colour -> {
            for (int i = 0; i < PER_COLOR_TRAIN_AMOUNT; i++) {
                cards.add(new TrainCarCard(colour,false));
            }
        });

        for (int i = 0; i < LOCOMOTIVE_AMOUNT; i++) {
            cards.add(new TrainCarCard(RouteColour.GREY,true));
        }

        Collections.shuffle(cards);
        TrainCarCardDeck deck = new TrainCarCardDeck();
        deck.addCards(cards);

        return deck;
    }
}
