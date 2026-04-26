import factory.LondonBoardMapFactory;
import interfaces.BoardMapFactory;

import javax.swing.*;
import java.util.ArrayList;

public class TicketToRide {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
        BoardMapFactory mapFactory = new LondonBoardMapFactory();
        GameInitializer g = new GameInitializer(mapFactory);
        ArrayList<String> names = new ArrayList<>();
        names.add("Player 1");
        Game game = g.createGame(names);
        GameFrame frame = new GameFrame(game);




    });
    }
}
