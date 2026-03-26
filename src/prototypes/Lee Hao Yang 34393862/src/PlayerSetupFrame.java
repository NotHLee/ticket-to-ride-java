import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Main window that steps through each player's setup in sequence.
 */
public class PlayerSetupFrame extends JFrame {

    private final int numPlayers = 2;
    private final List<Player> players = new ArrayList<>();
    private final List<PlayerColor> availableColors = new ArrayList<>(List.of(PlayerColor.values()));
    private int currentPlayer = 1;

    public PlayerSetupFrame() {
        setTitle("Ticket to Ride - Player Setup");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);
        setMinimumSize(new Dimension(360, 300));
        showPlayerStep();
        setLocationRelativeTo(null);
    }

    private void showPlayerStep() {
        setTitle("Ticket to Ride - Player " + currentPlayer + " Setup");

        PlayerSetupPanel panel = new PlayerSetupPanel(currentPlayer, availableColors, this::onPlayerConfirmed);

        setContentPane(panel);
        pack();
        setVisible(true);
    }

    private void onPlayerConfirmed(Player player) {
        players.add(player);
        availableColors.remove(player.getColor());
        currentPlayer++;

        if (currentPlayer <= numPlayers) {
            showPlayerStep();
        } else {
            showSummary();
        }
    }

    private void showSummary() {
        StringBuilder sb = new StringBuilder("<html><b style='font-size:15px'>Game Ready!</b><br><br>Players:<br>");
        for (Player p : players) {
            sb.append("&nbsp;&nbsp;• ").append(p).append("<br>");
        }
        sb.append("<br>Each player receives <b>45 train cars</b> and <b>4 train car cards</b>.<br>Let the game begin!</html>");

        JOptionPane.showMessageDialog(this, new JLabel(sb.toString()), "Setup Complete", JOptionPane.INFORMATION_MESSAGE);
        System.exit(0);
    }
}