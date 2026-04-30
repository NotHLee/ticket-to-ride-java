package main;

import actions.Action;
import actions.DrawDestinationCardAction;
import actors.Player;
import interfaces.TicketChoiceHandler;

public class GameController {

    private Game game;
    private TicketChoiceHandler ticketChoiceHandler;

    public GameController(Game game, TicketChoiceHandler ticketChoiceHandler){
        this.game = game;
        this.ticketChoiceHandler = ticketChoiceHandler;
    }

    public void drawDestinationTickets(){
        Player player = game.getCurrentPlayer();
        DrawDestinationCardAction action = new DrawDestinationCardAction(
                player,game.getDestTicketCardDeck(),
                ticketChoiceHandler

        );

        if(action.validate(game.getCurrentPlayer())){
            action.execute(player);

        }
    }
}
