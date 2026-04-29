package factory;

import cards.TrainCarCard;
import decks.TrainCarDeck;
import interfaces.TrainCarDeckFactory;

import java.awt.*;
import java.util.HashMap;
import java.util.Map;

public class LondonTrainCarDeckFactory implements TrainCarDeckFactory {

    @Override
    public TrainCarDeck createDeck() {

        TrainCarDeck deck = new TrainCarDeck();
        // gray is always assumed to be locomotive
        // colors and amount that are in london map
        Map<Color, Integer> colorAmountMap = new HashMap<>();
        colorAmountMap.put(Color.PINK, 12);
        colorAmountMap.put(Color.WHITE, 12);
        colorAmountMap.put(Color.BLUE, 12);
        colorAmountMap.put(Color.YELLOW, 12);
        colorAmountMap.put(Color.ORANGE, 12);
        colorAmountMap.put(Color.BLACK, 12);
        colorAmountMap.put(Color.RED, 12);
        colorAmountMap.put(Color.GREEN, 12);
        colorAmountMap.put(Color.GRAY, 14);

        // 12 cards for each colour
        colorAmountMap.forEach((color, amount) -> {
            for (int i = 0; i < amount; i++) {
                deck.addCard(new TrainCarCard(color));
            }
        });

        return deck;
    }
}
