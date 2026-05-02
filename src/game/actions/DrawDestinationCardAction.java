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

    public DrawDestinationCardAction(DestinationTicketCardDeck deck, SwingChoiceHandler choiceHandler, int turnCost) {
        this.deck = deck;
        this.choiceHandler = choiceHandler;
        this.turnCost = turnCost;
    }

    @Override
    public boolean validate(Player player) {
        return !deck.isEmpty();
    }

    @Override
    public int execute(Player player) {
        ArrayList<DestinationTicketCard> drawn = new ArrayList<>();

        // forced take when only one card left
        if (deck.getAmountCards() == 1) {
            drawn.add(deck.draw());
            player.addDestinationCard(drawn.get(0));
            return 0;
        }

        int drawCount = 3;
        for (int i = 0; i < drawCount; i++) {
            drawn.add(deck.draw());
        }

        ArrayList<DestinationTicketCard> kept = choiceHandler.chooseTickets(drawn, 2);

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
