package decks;

import cards.TrainCarCard;

import java.util.ArrayList;

public class DiscardPile {

    private ArrayList<TrainCarCard> cards;

    public DiscardPile(){
        this.cards = new ArrayList<>();
    }

    public void add(TrainCarCard card){
        cards.add(card);
    }

    // WHAT IS THE POINT OF THIS CLASS
}
