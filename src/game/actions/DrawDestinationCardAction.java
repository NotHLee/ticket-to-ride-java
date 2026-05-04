package actions;

import actors.Player;
import cards.DestinationTicketCard;
import decks.DestinationTicketCardDeck;
import ui.TicketChoiceHandler;
import java.util.ArrayList;

/**
 * An action where the player can draw destination card from the destination card deck
 * @ author Lim Lay Ean
 */
public class DrawDestinationCardAction extends Action {

    private final DestinationTicketCardDeck deck;
    private final TicketChoiceHandler choiceHandler;
    private final int cardsDraw;
    private final int minDraw;
    private final int maxDraw;

    /**
     * Constructor for draw destination card action
     * @param deck the destination card deck
     * @param choiceHandler the ui to handle player input
     * @param cardsDraw cards to draw when doing this action
     * @param minDraw minimum amount of cards the player must draw
     * @param maxDraw the maximum amount of card the player can draw
     * @param turnCost the cost of this action
     */
    public DrawDestinationCardAction(DestinationTicketCardDeck deck,
                                     TicketChoiceHandler choiceHandler,
                                     int cardsDraw,
                                     int minDraw,
                                     int maxDraw,
                                     int turnCost) {
        super(turnCost);
        this.deck = deck;
        this.choiceHandler = choiceHandler;
        this.cardsDraw = cardsDraw;
        this.minDraw = minDraw;
        this.maxDraw = maxDraw;
    }

    /**
     * to validate if the action can be executed
     * @param player player executing the action
     * @return boolean
     */
    @Override
    public boolean validate(Player player) {
        return !deck.isEmpty();
    }

    /**
     * the method to execute the action
     * @param player player doing the action
     * @return int: the turn cost
     */
    @Override
    public void execute(Player player) {
        ArrayList<DestinationTicketCard> drawn = new ArrayList<>();


        // if only left minimum amount of cards then the player have to take all cannot choose
        if (deck.getAmountCards() <= minDraw){
            for (int i = 0; i<deck.getAmountCards();i++){
                player.addDestinationCard(deck.draw());

            }
            return;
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
    }
}
