package actions;

import actors.Player;
import cards.DestinationTicketCard;
import decks.DestinationTicketCardDeck;
import ui.SwingChoiceHandler;
import ui.SwingRouteChoiceHandler;

import java.util.ArrayList;

public class DrawDestinationCardAction extends Action {

    private final DestinationTicketCardDeck deck;
    private final SwingChoiceHandler choiceHandler;
    private final int turnCost;
    private final int cardsDraw;
    private final int minDraw;
    private final int maxDraw;
    // cards to draw, min draw, maximum draw

    public DrawDestinationCardAction(DestinationTicketCardDeck deck,
                                     SwingChoiceHandler choiceHandler,
                                     int cardsDraw,
                                     int minDraw,
                                     int maxDraw,
                                     int turnCost) {
        this.deck = deck;
        this.choiceHandler = choiceHandler;
        this.turnCost = turnCost;
        this.cardsDraw = cardsDraw;
        this.minDraw = minDraw;
        this.maxDraw = maxDraw;
    }

    @Override
    public boolean validate(Player player) {
        return !deck.isEmpty();
    }


    @Override
    public int execute(Player player) {
        ArrayList<DestinationTicketCard> drawn = new ArrayList<>();


        // if only left minimum amount of cards then the player have to take all cannot choose
        if (deck.getAmountCards() <= minDraw){
            for (int i = 0; i<minDraw;i++){
                player.addDestinationCard(deck.draw());

            }
            return 0;
        }


        for (int i = 0; i < cardsDraw; i++) {
            drawn.add(deck.draw());
        }

        ArrayList<DestinationTicketCard> kept = choiceHandler.chooseTickets(drawn, minDraw,maxDraw,player);

        for (DestinationTicketCard card : kept) {
            player.addDestinationCard(card);
        }

        drawn.removeAll(kept);
        for (DestinationTicketCard card : drawn) {
            deck.returnToBottom(card);
        }

        return 0;
    }

    @Override
    public int getTurnCost() {
        return turnCost;
    }
}
