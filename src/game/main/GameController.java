package main;

import actions.Action;
import actors.Player;
import board.BoardMap;
import decks.FaceUpDisplay;
import decks.TrainCarCardDeck;
import interfaces.listeners.BoardMapListener;
import interfaces.listeners.FaceUpDisplayListener;
import interfaces.listeners.PlayerListener;
import interfaces.listeners.TrainCarDeckListener;
import interfaces.listeners.TurnManagerListener;
import ui.GameFrame;

import javax.swing.*;

public class GameController implements BoardMapListener,
                                       FaceUpDisplayListener,
                                       PlayerListener,
                                       TrainCarDeckListener,
                                       TurnManagerListener {

    private final Game game;
    private GameFrame gameFrame;
    private int turnCostUsed = 0;
    private static final int MAX_TURN_COST = 2;



    public GameController(Game game) {
        this.game = game;

    }

    public void attachFrame(GameFrame gameFrame) {
        this.gameFrame = gameFrame;

        game.getTurnManager().addListener(this);
        game.getFaceUpDisplay().addListener(this);
        game.getTrainCarDeck().addListener(this);
        game.getMaps().addListener(this);
        for (Player p : game.getPlayers()) {
            p.addListener(this);
        }

        gameFrame.getCardDisplayPanel().setPlayer(game.getCurrentPlayer());
        gameFrame.getHeaderPanel().refresh(game.getCurrentPlayer(), turnCostUsed);
        gameFrame.getPlayerPanel().setPlayer(game.getCurrentPlayer());
    }

    // ---- single dispatcher (every action flows through here) ----

    public void execute(Action action) {
        if (action == null) return;
        if (turnCostUsed+action.getTurnCost()> MAX_TURN_COST){
            JOptionPane.showMessageDialog(
                    null,
                    "Choose another non-locomotive train car card from blind deck or face up cards",
                    "Illegal action",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        Player player = game.getCurrentPlayer();
        System.out.println("we gonna validated action neow in controller");
        if (!action.validate(player)) {
            JOptionPane.showMessageDialog(
                    null,
                    "This action has failed to perform because you failed to meet the criteria",
                    "Invalid action",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        int spent = action.execute(player);
        game.settle();

        turnCostUsed += spent;
        if(turnCostUsed>= MAX_TURN_COST){
            endTurn();
        }

    }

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
        JOptionPane.showMessageDialog(
                null,
                currentPlayer.getName()+"'s turn!",
                "Next Turn",
                JOptionPane.INFORMATION_MESSAGE

        );
        gameFrame.getPlayerPanel().setPlayer(currentPlayer);
    }

    @Override
    public void onPlayerChange(Player player) {
        gameFrame.getCardDisplayPanel().setPlayer(player);
        gameFrame.getPlayerPanel().setPlayer(player);
    }

    @Override
    public void onFaceUpChange(FaceUpDisplay faceUpDisplay) {
        gameFrame.getDeckDisplayPanel().getFaceUpDisplayPanel().refresh();
    }

    @Override
    public void onDeckChange(TrainCarCardDeck deck) {
        gameFrame.getDeckDisplayPanel().getTrainCarCardDeckPanel().refresh();
    }

    @Override
    public void onMapChange(BoardMap map) {
        gameFrame.getBoardPanel().repaint();
    }
}