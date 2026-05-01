package factory;

import cards.TrainCarCard;
import decks.TrainCarDeck;
import interfaces.TrainCarDeckFactory;

import java.awt.*;
import java.util.*;
import java.util.List;

public class LondonTrainCarDeckFactory implements TrainCarDeckFactory {
    public LondonTrainCarDeckFactory() {
    }

    @Override
    public TrainCarDeck createDeck() {

        List<TrainCarCard> cards = new ArrayList<>();
        // gray is always assumed to be locomotive
        // colors and amount that are in london map
        Map<Color, Integer> colorAmountMap = new HashMap<>();
        colorAmountMap.put(Color.PINK, 12);
       // colorAmountMap.put(Color.WHITE, 12);
        colorAmountMap.put(Color.BLUE, 12);
        colorAmountMap.put(Color.YELLOW, 12);
        colorAmountMap.put(Color.ORANGE, 12);
        colorAmountMap.put(Color.BLACK, 12);
       // colorAmountMap.put(Color.RED, 12);
        colorAmountMap.put(Color.GREEN, 12);
        colorAmountMap.put(Color.GRAY, 14);

        // 12 cards for each colour
        colorAmountMap.forEach((color, amount) -> {
            for (int i = 0; i < amount; i++) {
                cards.add(new TrainCarCard(color));
            }
        });

        // shuffle the cards
        Collections.shuffle(cards);
        TrainCarDeck deck = new TrainCarDeck();
        deck.addCards(cards);

        return deck;
    }
}
