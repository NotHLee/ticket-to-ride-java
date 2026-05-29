
import factory.MapOption;
import ui.StartFrame;

import javax.swing.SwingUtilities;
import java.util.List;

/**
 * main class to run the game
 */
public class TicketToRide {
    public static void main(String[] args) {
        // TODO: in this sprint's implementation, we hardcode it here. however, it is a better solution to save it into a json
        // and read it dynamically too.
        List<MapOption> versions = List.of(
                new MapOption("London", "/maps/london.json"),
                new MapOption("Demo",   "/maps/demo.json")
        );
        SwingUtilities.invokeLater(() -> new StartFrame(versions).setVisible(true));
    }
}
