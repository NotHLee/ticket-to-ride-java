package main;

import actions.DrawDestinationCardAction;
import actors.Player;
import board.BoardMap;
import cards.TrainCarCard;
import interfaces.TicketChoiceHandler;
import interfaces.listeners.BoardMapListener;
import interfaces.listeners.PlayerListener;
import interfaces.listeners.TurnManagerListener;
import ui.GameFrame;

public class GameController implements BoardMapListener,
                                       PlayerListener,
                                       TurnManagerListener {

    private final Game game;
    private final TicketChoiceHandler ticketChoiceHandler;
    private GameFrame gameFrame;

    public GameController(Game game, TicketChoiceHandler ticketChoiceHandler) {
        this.game = game;
        this.ticketChoiceHandler = ticketChoiceHandler;
    }

    public void attachFrame(GameFrame gameFrame) {
        this.gameFrame = gameFrame;

        game.getTurnManager().addListener(this);
        for (Player p : game.getPlayers()) {
            p.addListener(this);
        }

        gameFrame.getCardDisplayPanel().setPlayer(game.getCurrentPlayer());
    }

    // ---- click handlers (views close over these) ----

    public void drawFaceUp(int cardIndex) {
        TrainCarCard card = game.getFaceUpDisplay().drawCard(cardIndex);
        if (card != null) {
            game.getCurrentPlayer().addTrainCarCard(card);
        }
    }

    public void drawFromDeck() {
        if (game.getTrainCarDeck().isEmpty()) return;
        TrainCarCard card = game.getTrainCarDeck().drawCard();
        game.getCurrentPlayer().addTrainCarCard(card);
    }

    public void drawDestinationTickets() {
        Player player = game.getCurrentPlayer();
        DrawDestinationCardAction action = new DrawDestinationCardAction(
                player,
                game.getDestTicketCardDeck(),
                ticketChoiceHandler
        );
        if (action.validate(player)) {
            action.execute(player);
        }
    }

    public void nextTurn() {
        game.getTurnManager().nextTurn();
    }

    // ---- model listeners (push fresh state into views) ----

    @Override
    public void onTurnChange(Player currentPlayer) {
        gameFrame.getCardDisplayPanel().setPlayer(currentPlayer);
    }

    @Override
    public void onPlayerChange(Player player) {
        if (player == game.getCurrentPlayer()) {
            gameFrame.getCardDisplayPanel().setPlayer(player);
        }
    }

    @Override
    public void onMapChange(BoardMap map) {
        gameFrame.getBoardPanel().repaint();
    }
}