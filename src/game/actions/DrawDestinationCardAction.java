package actions;

import actors.Player;
import cards.DestinationTicketCard;
import decks.DestinationTicketCardDeck;

import java.util.ArrayList;

public class DrawDestinationCardAction extends Action {

    private Player player;
    private DestinationTicketCardDeck deck;

    public DrawDestinationCardAction(Player player, DestinationTicketCardDeck deck){
        this.player = player;
        this.deck = deck;
    }

    @Override
    public boolean validate(Player player) {
        // check if got more than 3 cards
        if (deck.isEmpty()){
            return false;
        }
        return true;
    }

    @Override
    public void execute(Player player) {

        if (validate(player)){

            ArrayList<DestinationTicketCard> drawn = new ArrayList<>();

            // player is force to take the cards since there isnt any more destination cards
            if(deck.getAmountCards() == 1){
                drawn.add(deck.draw());
                player.addDestinationCard(drawn.get(0));
                
            }else{








            }
            int drawCount = 3;
            for (int i = 0; i < drawCount; i++){
                drawn.add(deck.draw());
            }










        }

    }

}
