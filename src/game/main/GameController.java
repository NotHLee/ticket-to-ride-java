package main;

import actions.Action;
import actors.Player;
import board.BoardMap;
import decks.FaceUpDisplay;
import decks.TrainCarCardDeck;
import listeners.*;
import ui.EndGameDialog;
import ui.GameFrame;

import javax.swing.*;
import java.util.List;

public class GameController implements BoardMapListener,
        FaceUpDisplayListener,
        PlayerListener,
        TrainCarDeckListener,
        TurnManagerListener {

    private final Game game;
    private GameFrame gameFrame;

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
        gameFrame.getHeaderPanel().refresh(game.getCurrentPlayer());
        gameFrame.getPlayerPanel().setPlayer(game.getCurrentPlayer());
    }

    // ---- single dispatcher (every action flows through here) ----

    public void execute(Action action) {

        //
        if (game.isGameEnd() || action == null) return;

        // insufficient cost
        if (!game.canExecuteAction(action)) {
            JOptionPane.showMessageDialog(
                    null,
                    "Choose another action:\n1. Draw non-locomotive train car card from face up cards\n2. Draw from blind deck",
                    "Illegal action",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        // failed to perform action
        Player player = game.getCurrentPlayer();
        if (!action.validate(player)) {
            JOptionPane.showMessageDialog(
                    null,
                    "This action has failed to perform because you failed to meet the criteria",
                    "Invalid action",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        action.execute(player);

        game.settle();

        if (game.checkTurnEnd(action) || game.isPlayerStuck()) {
            player.updateTicketCompleted();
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
        List<Player> winners = game.endGame();

        // show end game ui
        EndGameDialog.showFinalScore(game.getPlayers());
        EndGameDialog.showWinner(winners);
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
        gameFrame.getHeaderPanel().refresh(currentPlayer);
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