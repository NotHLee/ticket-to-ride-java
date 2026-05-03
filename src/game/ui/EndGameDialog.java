package ui;

import actors.Player;

import javax.swing.*;
import java.util.List;

public class EndGameDialog {

    public static void showFinalRound() {
        JOptionPane.showMessageDialog(
                null,
                "Final Round ! Each player gets one last turn.",
                "Final Round",
                JOptionPane.INFORMATION_MESSAGE);
    }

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
