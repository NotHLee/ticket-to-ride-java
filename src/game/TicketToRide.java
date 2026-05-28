
import ui.StartFrame;

import javax.swing.SwingUtilities;

/**
 * main class to run the game
 */
public class TicketToRide {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new StartFrame().setVisible(true));
    }
}
