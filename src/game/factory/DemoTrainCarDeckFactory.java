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
//        colourAmountMap.put(CardColour.GREY, 100);
//
//        colourAmountMap.forEach((colour, amount) -> {
//            for (int i = 0; i < amount; i++) {
//                cards.add(new TrainCarCard(colour, true));
//            }
//        });
////        for (int i = 0; i < 5; i++) {
////            cards.add(new TrainCarCard(CardColour.GREY, true));
////        }
//
//        Collections.shuffle(cards);
//        TrainCarCardDeck deck = new TrainCarCardDeck();
//        deck.addCards(cards);
//
//        return deck;
//    }
//}
