package main;

import actions.Action;
import actors.Player;
import board.BoardMap;
import decks.FaceUpDisplay;
import decks.TrainCarDeck;
import interfaces.TicketChoiceHandler;
import interfaces.listeners.BoardMapListener;
import interfaces.listeners.FaceUpDisplayListener;
import interfaces.listeners.PlayerListener;
import interfaces.listeners.TrainCarDeckListener;
import interfaces.listeners.TurnManagerListener;
import ui.GameFrame;

public class GameController implements BoardMapListener,
                                       FaceUpDisplayListener,
                                       PlayerListener,
                                       TrainCarDeckListener,
                                       TurnManagerListener {

    private final Game game;
    private final TicketChoiceHandler ticketChoiceHandler;
    private GameFrame gameFrame;
    private int turnCostUsed = 0;
    private static final int MAX_TURN_COST = 2;



    public GameController(Game game, TicketChoiceHandler ticketChoiceHandler) {
        this.game = game;
        this.ticketChoiceHandler = ticketChoiceHandler;
    }

    public void attachFrame(GameFrame gameFrame) {
        this.gameFrame = gameFrame;

        game.getTurnManager().addListener(this);
        game.getFaceUpDisplay().addListener(this);
        game.getTrainCarDeck().addListener(this);
        for (Player p : game.getPlayers()) {
            p.addListener(this);
        }

        gameFrame.getCardDisplayPanel().setPlayer(game.getCurrentPlayer());
        gameFrame.getPlayerPanel().setPlayer(game.getCurrentPlayer());
    }

    // ---- single dispatcher (every action flows through here) ----

    public void execute(Action action) {
        if (action == null) return;
        if (turnCostUsed+action.getTurnCost()> MAX_TURN_COST){
            return;
        }

        Player player = game.getCurrentPlayer();
        if (!action.validate(player)) return;

        action.execute(player);
        turnCostUsed+= action.getTurnCost();
        if(turnCostUsed>= MAX_TURN_COST){
            endTurn();
        }

    }

    // ---- click handlers (views close over these — each builds an Action) ----

//    public void drawFaceUp(int cardIndex) {
//
//        execute(new DrawFaceUpCardAction(game.getFaceUpDisplay(), cardIndex));
//    }
//
//    public void drawFromDeck() {
//
//        execute(new DrawFromDeckAction(game.getTrainCarDeck()));
//    }
//
//    public void drawDestinationTickets() {
//        if(hasChosenAction) return;
//        hasChosenAction= true;
//        execute(new DrawDestinationCardAction(game.getDestTicketCardDeck(), ticketChoiceHandler));
//        endTurn();
//    }

    public void endTurn(){
        turnCostUsed = 0;
        nextTurn();
    }


    public void nextTurn() {
        game.getTurnManager().nextTurn();
    }

    // ---- model listeners (push fresh state into views) ----

    @Override
    public void onTurnChange(Player currentPlayer) {
        gameFrame.getCardDisplayPanel().setPlayer(currentPlayer);
        gameFrame.getPlayerPanel().setPlayer(currentPlayer);
    }

    @Override
    public void onPlayerChange(Player player) {
        if (player == game.getCurrentPlayer()) {
            gameFrame.getCardDisplayPanel().setPlayer(player);
            gameFrame.getPlayerPanel().setPlayer(player);
        }
    }

    @Override
    public void onFaceUpChange(FaceUpDisplay faceUpDisplay) {
        gameFrame.getDeckDisplayPanel().getFaceUpDisplayPanel().refresh();
    }

    @Override
    public void onDeckChange(TrainCarDeck deck) {
        gameFrame.getDeckDisplayPanel().getTrainCarCardDeckPanel().refresh();
    }

    @Override
    public void onMapChange(BoardMap map) {
        gameFrame.getBoardPanel().repaint();
    }
}