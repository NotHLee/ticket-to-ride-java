package main;

import actions.Action;
import actors.Player;
import ui.EndGameDialog;
import ui.GameFrame;

import javax.swing.*;
import java.util.List;

public class GameController{

    private final Game game;
    private GameFrame gameFrame;

    private boolean finalRoundNotified = false;

    public GameController(Game game) {
        this.game = game;
    }

    /**
     * Setup all listener relationships and initial view state
     *
     * @param gameFrame frame that contains all game panels
     */
    public void attachFrame(GameFrame gameFrame) {
        this.gameFrame = gameFrame;

        // attach models to views
        // players
        game.getPlayers().forEach(p -> p.addListener(gameFrame.getPlayerPanel()));
        game.getPlayers().forEach(p -> p.addListener(gameFrame.getPlayerHandDisplayPanel()));

        // turn manager
        game.addTurnListener(gameFrame.getHeaderPanel());
        game.addTurnListener(gameFrame.getPlayerPanel());
        game.addTurnListener(gameFrame.getPlayerHandDisplayPanel());

        // face up display
        game.getTrainCarCardCoordinator().getFaceUpDisplay().addListener(gameFrame.getDeckDisplayPanel().getFaceUpDisplayPanel());

        // train car deck
        game.getTrainCarCardCoordinator().getTrainCarCarDeck().addListener(gameFrame.getDeckDisplayPanel().getTrainCarCardDeckPanel());

        // board map
        game.getMaps().addListener(gameFrame.getBoardPanel());

        // set initial player in panels
        gameFrame.getPlayerPanel().setCurrentPlayer(game.getCurrentPlayer());
        gameFrame.getPlayerHandDisplayPanel().setPlayer(game.getCurrentPlayer());
        gameFrame.getHeaderPanel().setCurrentPlayer(game.getCurrentPlayer());
    }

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

        // 1. Explicitly deduct a turn if we are in the final round
        game.advanceFinalTurn();

        // 2. Check if the final round is completely over
        if (game.isFinalRoundOver()){
            endGame();
            return;
        }

        game.nextTurn();
        JOptionPane.showMessageDialog(
                null,
                game.getCurrentPlayer().getName()+"'s turn!",
                "Next Turn",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    private void endGame() {
        List<Player> winners = game.endGame();

        // show end game ui
        EndGameDialog.showFinalScore(game.getPlayers());
        EndGameDialog.showWinner(winners);
        EndGameDialog.showGameOver();
        gameFrame.dispose();
    }

}