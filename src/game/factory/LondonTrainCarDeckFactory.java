package factory;

import cards.TrainCarCard;
import decks.TrainCarDeck;
import interfaces.TrainCarDeckFactory;

import java.awt.*;
import java.util.*;
import java.util.List;

public class LondonTrainCarDeckFactory implements TrainCarDeckFactory {

    public static final int PER_COLOR_TRAIN_AMOUNT = 12;
    public static final int LOCOMOTIVE_AMOUNT = 14;

    @Override
    public TrainCarDeck createDeck() {

        List<TrainCarCard> cards = new ArrayList<>();
        List<Color> trainColors = List.of(Color.PINK, Color.WHITE, Color.BLUE, Color.YELLOW, Color.ORANGE, Color.BLACK, Color.RED, Color.GREEN);

        // 12 cards for every non-locomotive
        trainColors.forEach(color -> {
            for (int i = 0; i < PER_COLOR_TRAIN_AMOUNT; i++) {
                cards.add(new TrainCarCard(color));
            }
        });

        // 14 card for locomotives
        for (int i = 0; i < LOCOMOTIVE_AMOUNT; i++) {
            cards.add(new TrainCarCard(Color.GRAY, true));
        }

        // shuffle the cards
        Collections.shuffle(cards);
        TrainCarDeck deck = new TrainCarDeck();
        deck.addCards(cards);

        return deck;
    }
}
