
import factory.MapOption;
import ui.StartFrame;

import javax.swing.SwingUtilities;
import java.util.List;

/**
 * main class to run the game
 */
public class TicketToRide {
    public static void main(String[] args) {
        List<MapOption> versions = List.of(
                new MapOption("London", "/maps/london.json"),
                new MapOption("Demo",   "/maps/demo.json")
        );
        SwingUtilities.invokeLater(() -> new StartFrame(versions).setVisible(true));
    }
}
