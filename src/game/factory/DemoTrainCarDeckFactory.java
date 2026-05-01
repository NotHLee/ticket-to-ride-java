package factory;
//
//import cards.TrainCarCard;
//import decks.TrainCarCardDeck;
//import enums.CardColour;
//import interfaces.TrainCarDeckFactory;
//
//import java.util.*;
//import java.util.List;
//
//public class DemoTrainCarDeckFactory implements TrainCarDeckFactory {
//    @Override
//    public TrainCarCardDeck createDeck() {
//
//        List<TrainCarCard> cards = new ArrayList<>();
//        // colours and amount that are in london map
//        Map<CardColour, Integer> colourAmountMap = new HashMap<>();
//        colourAmountMap.put(CardColour.PINK, 2);
//        colourAmountMap.put(CardColour.WHITE, 2);
//        colourAmountMap.put(CardColour.BLUE, 2);
//        colourAmountMap.put(CardColour.YELLOW, 2);
//        colourAmountMap.put(CardColour.ORANGE, 2);
//
//        colourAmountMap.forEach((colour, amount) -> {
//            for (int i = 0; i < amount; i++) {
//                cards.add(new TrainCarCard(colour));
//            }
//        });
//        for (int i = 0; i < 5; i++) {
//            cards.add(new TrainCarCard(CardColour.LOCOMOTIVE));
//        }
//
//        Collections.shuffle(cards);
//        TrainCarCardDeck deck = new TrainCarCardDeck();
//        deck.addCards(cards);
//
//        return deck;
//    }
//}
