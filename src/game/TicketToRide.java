
import factory.GameVersionOption;
import factory.LondonGameFactory;
import ui.StartFrame;

import javax.swing.SwingUtilities;
import java.util.List;

/**
 * main class to run the game
 */
public class TicketToRide {
    public static void main(String[] args) {
        List<GameVersionOption> versions = List.of(
                new GameVersionOption("London", LondonGameFactory::new)
        );
        SwingUtilities.invokeLater(() -> new StartFrame(versions).setVisible(true));
    }
}
