package actions;

import actions.exceptions.EmptyDestinationDeckException;
import actors.Player;
import cards.DestinationTicketCard;
import decks.DestinationTicketCardDeck;
import ui.TicketChoiceHandler;
import java.util.ArrayList;

/**
 * Action where the player draws destination ticket cards from the destination
 * deck. The player draws {@code cardsDraw} cards and then chooses which to
 * keep, subject to a minimum and maximum, with any unkept cards returned to
 * the bottom of the deck. As a special case, if the deck has only the minimum
 * number of cards left, the player must take all of them with no choice.
 *
 * @author Lim Lay Ean
 */
public class DrawDestinationCardAction extends Action {

    private final DestinationTicketCardDeck deck;
    private final TicketChoiceHandler choiceHandler;
    private final int cardsDraw;
    private final int minDraw;
    private final int maxDraw;
    private int kept = 0;

    /**
     * @param deck the destination card deck
     * @param choiceHandler UI handler used to ask the player which drawn
     *     tickets to keep
     * @param cardsDraw number of cards drawn for the player to choose from
     * @param minDraw minimum number of cards the player must keep
     * @param maxDraw maximum number of cards the player may keep
     * @param turnCost number of turns this action consumes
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
     * @param player player executing the action
     * @return {@link ActionResult#ok()} if the destination deck still has cards,
     *     otherwise a failure carrying an {@link EmptyDestinationDeckException}
     */
    @Override
    public ActionResult validate(Player player) {
        if (deck.isEmpty()) {
            return ActionResult.failure(new EmptyDestinationDeckException());
        }
        return ActionResult.ok();
    }

    /**
     * Draws destination tickets and gives them to the player. If the deck has
     * only the minimum number of cards left, the player is forced to take all
     * of them. Otherwise {@code cardsDraw} cards are drawn, the player picks
     * between {@code minDraw} and {@code maxDraw} to keep via the choice
     * handler, and any remaining cards are returned to the bottom of the deck.
     *
     * @param player player drawing the destination cards
     */
    @Override
    public void execute(Player player) {
        ArrayList<DestinationTicketCard> drawn = new ArrayList<>();


        // if only left minimum amount of cards then the player have to take all cannot choose
        if (deck.getAmountCards() <= minDraw){
            int forced = deck.getAmountCards();
            for (int i = 0; i < forced; i++){
                player.addDestinationCard(deck.draw());
            }
            kept = forced;
            return;
        }

        for (int i = 0; i < cardsDraw; i++) {
            drawn.add(deck.draw());
        }

        ArrayList<DestinationTicketCard> chosen =
                choiceHandler.chooseTickets(drawn, minDraw, maxDraw, player);

        for (DestinationTicketCard card : chosen) {
            player.addDestinationCard(card);
        }

        drawn.removeAll(chosen);
        for (DestinationTicketCard card : drawn) {
            deck.returnToBottom(card);
        }
        kept = chosen.size();
    }

    @Override
    public String describeForLog(Player player) {
        return "draws " + kept + " destination ticket" + (kept == 1 ? "" : "s");
    }
}
