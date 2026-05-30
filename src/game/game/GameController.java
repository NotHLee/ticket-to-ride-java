package game;

import actions.Action;
import actors.Player;
import common.Result;
import java.util.List;
import javax.swing.JOptionPane;
import log.ActionLogEntry;
import ui.EndGameDialog;
import ui.GameFrame;

/**
 * Controller orchestrating interactions between the view (UI components) and the
 * game model. It owns the turn flow ({@link TurnManager}) and the end-game
 * lifecycle ({@link EndGameManager}), driving them against the shared
 * {@link Game} state.
 */
public class GameController {

    private final Game game;
    private final TurnManager turnManager;
    private final EndGameManager endGameManager;
    private GameFrame gameFrame;

    private boolean finalRoundNotified = false;

    /**
     * Constructs a GameController.
     *
     * @param game The primary Game state model.
     * @param turnManager The manager responsible for rotating turns.
     * @param endGameManager The manager responsible for the final round, scoring and winners.
     */
    public GameController(Game game, TurnManager turnManager, EndGameManager endGameManager) {
        this.game = game;
        this.turnManager = turnManager;
        this.endGameManager = endGameManager;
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
        turnManager.addListener(gameFrame.getHeaderPanel());
        turnManager.addListener(gameFrame.getPlayerPanel());
        turnManager.addListener(gameFrame.getPlayerHandDisplayPanel());

        // face up display
        game.getTrainCarCardCoordinator().getFaceUpDisplay().addListener(gameFrame.getDeckDisplayPanel().getFaceUpDisplayPanel());

        // train car deck
        game.getTrainCarCardCoordinator().getTrainCarCarDeck().addListener(gameFrame.getDeckDisplayPanel().getTrainCarCardDeckPanel());

        // board map
        game.getMaps().addListener(gameFrame.getBoardPanel());

        // set initial player in panels
        gameFrame.getPlayerPanel().setCurrentPlayer(turnManager.getCurrentPlayer());
        gameFrame.getPlayerHandDisplayPanel().setPlayer(turnManager.getCurrentPlayer());
        gameFrame.getHeaderPanel().setCurrentPlayer(turnManager.getCurrentPlayer());
    }

    /**
     * Executes the requested action for the active player, handles failure UI reporting, and advances turns if required.
     *
     * @param action The Action attempting to be processed.
     */
    public void execute(Action action) {
        if (endGameManager.isGameEnd() || action == null) {
            return;
        }

        // insufficient cost
        if (!turnManager.canExecuteAction(action)) {
            JOptionPane.showMessageDialog(
                    null,
                    "Choose another action:\n1. Draw non-locomotive train car card from face up cards\n2. Draw from blind deck",
                    "Illegal action",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        // failed to perform action
        Player player = turnManager.getCurrentPlayer();
        Result result = action.validate(player);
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
                turnManager.getRoundNumber(),
                player.getName(),
                action.describeForLog(player)));

        if (turnManager.consumeTurnCostAndCheckEnd(action) || isPlayerStuck()) {
            player.updateTicketCompleted();
            nextTurn();
        }
    }

    /**
     * Advances to the next player's turn and triggers the final round notifications if relevant.
     */
    public void nextTurn() {
        endGameManager.checkFinalRound(turnManager.getCurrentPlayer());
        turnManager.resetTurnCost();

        if (endGameManager.isFinalRound() && !finalRoundNotified) {
            EndGameDialog.showFinalRound();
            finalRoundNotified = true;
        }

        // 1. Explicitly deduct a turn if we are in the final round
        endGameManager.advanceFinalTurn();

        // 2. Check if the final round is completely over
        if (endGameManager.isFinalRoundOver()) {
            endGame();
            return;
        }

        turnManager.nextTurn();
        JOptionPane.showMessageDialog(
                null,
                turnManager.getCurrentPlayer().getName() + "'s turn!",
                "Next Turn",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    /**
     * Ends the game and displays the relevant Game Over UIs.
     */
    private void endGame() {
        List<Player> winners = endGameManager.endGame();

        // show end game ui
        EndGameDialog.showFinalScore(game.getPlayers());
        EndGameDialog.showWinner(winners);
        EndGameDialog.showGameOver();
        gameFrame.dispose();
    }

    /**
     * @return the player whose turn it currently is.
     */
    public Player getCurrentPlayer() {
        return turnManager.getCurrentPlayer();
    }

    /**
     * Detects a draw soft-lock during a player's turn.
     * A soft-lock occurs if a player has spent some turn cost (e.g., drawing one card) but no
     * valid cost-1 draw actions remain available in the train car card pool.
     *
     * @return true if the player is stuck and their turn must end forcibly, false otherwise.
     */
    private boolean isPlayerStuck() {
        if (turnManager.getTurnCostUsed() == 0) {
            return false;
        }
        return !game.getTrainCarCardCoordinator().canPerformAnyCostOneDraw();
    }
}