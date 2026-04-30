package factory;

import cards.TrainCarCard;
import decks.TrainCarDeck;
import interfaces.TrainCarDeckFactory;

import java.awt.*;
import java.util.*;
import java.util.List;

public class DemoTrainCarDeckFactory implements TrainCarDeckFactory {
    @Override
    public TrainCarDeck createDeck() {

        List<TrainCarCard> cards = new ArrayList<>();
        // gray is always assumed to be locomotive
        // colors and amount that are in london map
        Map<Color, Integer> colorAmountMap = new HashMap<>();
        colorAmountMap.put(Color.PINK, 2);
        colorAmountMap.put(Color.WHITE, 2);
        colorAmountMap.put(Color.BLUE, 2);
        colorAmountMap.put(Color.YELLOW, 2);
        colorAmountMap.put(Color.ORANGE, 2);

        // 12 cards for each colour
        colorAmountMap.forEach((color, amount) -> {
            for (int i = 0; i < amount; i++) {
                cards.add(new TrainCarCard(color));
            }
        });
        cards.add(new TrainCarCard(Color.GRAY, true));
        cards.add(new TrainCarCard(Color.GRAY, true));
        cards.add(new TrainCarCard(Color.GRAY, true));
        cards.add(new TrainCarCard(Color.GRAY, true));
        cards.add(new TrainCarCard(Color.GRAY, true));

        // shuffle the cards
        Collections.shuffle(cards);
        TrainCarDeck deck = new TrainCarDeck();
        deck.addCards(cards);

        return deck;
    }
}
