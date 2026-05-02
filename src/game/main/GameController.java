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
import scoring.EndGameBonusStrategy;
import ui.EndGameDialog;
import ui.GameFrame;

import javax.swing.*;
import java.util.HashMap;
import java.util.Map;

public class GameController implements BoardMapListener,
                                       FaceUpDisplayListener,
                                       PlayerListener,
                                       TrainCarDeckListener,
                                       TurnManagerListener {

    private final Game game;
    private GameFrame gameFrame;
    private static final int MAX_TURN_COST = 2;

    private boolean finalRoundNotified = false;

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
        gameFrame.getHeaderPanel().refresh(game.getCurrentPlayer(), game.getTurnCost());
        gameFrame.getPlayerPanel().setPlayer(game.getCurrentPlayer());
    }

    // ---- single dispatcher (every action flows through here) ----

    public void execute(Action action) {

        if (game.isGameEnd() || action == null) return;

        Player player = game.getCurrentPlayer();
        if (!action.validate(player)) {
            JOptionPane.showMessageDialog(
                    null,
                    "Invalid Action selection!"
            );
            return;
        }

        if (!game.canExecuteAction(action)) {return;}

        action.execute(player);

        if(game.checkTurnEnd(action)){
            nextTurn();
        }

    }

    public void nextTurn(){
        game.checkFinalRound(game.getCurrentPlayer());
        game.resetTurnCost();

        if (game.isFinalRound() && !finalRoundNotified){
            EndGameDialog.showFinalRound();
            finalRoundNotified = true;
        }

        if (game.finalRoundEnd()){
            endGame();
            return;
        }

        game.nextTurn();
    }

    private void endGame() {
        game.endGame();

        // show end game ui
        EndGameDialog.showFinalScore(game.getPlayers());
        EndGameDialog.showGameOver();
        gameFrame.dispose();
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
    public void onDeckChange(TrainCarCardDeck deck) {
        gameFrame.getDeckDisplayPanel().getTrainCarCardDeckPanel().refresh();
    }

    @Override
    public void onMapChange(BoardMap map) {
        gameFrame.getBoardPanel().repaint();
    }
}