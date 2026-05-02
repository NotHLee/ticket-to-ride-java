
import factory.*;
import factory.GameFactory;
import ui.GameFrame;
import ui.StartFrame;

import javax.swing.*;
import java.util.ArrayList;

public class TicketToRide {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {

            ArrayList<String> names = new ArrayList<>();
            names.add("Player 1");
            names.add("Player 2");
            StartFrame startFrame = new StartFrame(names);
            startFrame.setVisible(true);

        });
    }
}