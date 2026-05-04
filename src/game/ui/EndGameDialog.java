package ui;

import actors.Player;
import java.util.List;
import javax.swing.JDialog;
import javax.swing.JOptionPane;

/**
 * Provides dialogs for displaying the end game states, including the final round warning,
 * the final scores, the winner, and the game over message.
 *
 * @author Look Wing Yan
 */
public class EndGameDialog {

    /**
     * Shows a dialog informing players that the final round has begun.
     */
    public static void showFinalRound() {
        JOptionPane.showMessageDialog(
                null,
                "Final Round ! Each player gets one last turn.",
                "Final Round",
                JOptionPane.INFORMATION_MESSAGE);
    }

    /**
     * Shows a dialog with the final scores of all players in the game.
     *
     * @param players the list of players to display scores for
     */
    public static void showFinalScore(List<Player> players) {
        StringBuilder message = new StringBuilder("Final Scores: \n\n");

        for (Player player : players) {
            message.append(player.getName())
                    .append(": ")
                    .append(player.getScore())
                    .append("\n");
        }

        JOptionPane.showMessageDialog(
                null,
    /**
     * Shows a dialog announcing the winner or winners of the game.
     *
     * @param players the list of ultimate winners
     */
                message.toString(),
                "Final Score",
                JOptionPane.INFORMATION_MESSAGE);
    }

    public static void showWinner(List<Player> players) {
        StringBuilder message = new StringBuilder("Winner(s): \n\n");

        for (Player player : players) {
            message.append(player.getName())
                    .append("\n");
        }

        JOptionPane.showMessageDialog(
                null,
    /**
     * Shows a generic game over dialog to conclude the game session.
     */
                message.toString(),
                "Winners",
                JOptionPane.INFORMATION_MESSAGE);
    }

    public static void showGameOver() {
        JOptionPane jOptionPane = new JOptionPane("Game Over!",
                JOptionPane.INFORMATION_MESSAGE,
                JOptionPane.DEFAULT_OPTION,
                null,
                new Object[]{},
                null);

        JDialog dialog = jOptionPane.createDialog("Game Over");
        dialog.setModal(true);
        dialog.setVisible(true);
    }

}
