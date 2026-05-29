package game;

import actions.Action;
import actions.ActionResult;
import actors.Player;
import java.util.List;
import javax.swing.JOptionPane;
import log.ActionLogEntry;
import ui.EndGameDialog;
import ui.GameFrame;

/**
 * Controller orchestrating interactions between the view (UI components) and the main Game model.
 */
public class GameController {

    private final Game game;
    private GameFrame gameFrame;

    private boolean finalRoundNotified = false;

    /**
     * Constructs a GameController.
     *
     * @param game The primary Game state model.
     */
    public GameController(Game game) {
        this.game = game;
    }

    /**
     * Attaches the main game frame and binds UI components to game event listeners.
     *
     * @param gameFrame The primary GUI frame that contains all game panels.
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

    /**
     * Executes the requested action for the active player, handles failure UI reporting, and advances turns if required.
     *
     * @param action The Action attempting to be processed.
     */
    public void execute(Action action) {
        if (game.isGameEnd() || action == null) {
            return;
        }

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
        ActionResult result = action.validate(player);
        if (!result.isSuccess()) {
            JOptionPane.showMessageDialog(
                    null,
                    result.getMessage(),
                    "Invalid action",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        action.execute(player);

        game.getActionLog().append(new ActionLogEntry(
                game.getRoundNumber(),
                player.getName(),
                action.describeForLog(player)));

        if (game.checkTurnEnd(action) || game.isPlayerStuck()) {
            player.updateTicketCompleted();
            nextTurn();
        }
    }

    /**
     * Advances to the next player's turn and triggers the final round notifications if relevant.
     */
    public void nextTurn() {
        game.checkFinalRound(game.getCurrentPlayer());
        game.resetTurnCost();

        if (game.isFinalRound() && !finalRoundNotified) {
            EndGameDialog.showFinalRound();
            finalRoundNotified = true;
        }

        // 1. Explicitly deduct a turn if we are in the final round
        game.advanceFinalTurn();

        // 2. Check if the final round is completely over
        if (game.isFinalRoundOver()) {
            endGame();
            return;
        }

        game.nextTurn();
        JOptionPane.showMessageDialog(
                null,
                game.getCurrentPlayer().getName() + "'s turn!",
                "Next Turn",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    /**
     * Ends the game and displays the relevant Game Over UIs.
     */
    private void endGame() {
        List<Player> winners = game.endGame();

        // show end game ui
        EndGameDialog.showFinalScore(game.getPlayers());
        EndGameDialog.showWinner(winners);
        EndGameDialog.showGameOver();
        gameFrame.dispose();
    }
}