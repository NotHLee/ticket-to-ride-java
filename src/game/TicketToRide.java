import factory.DemoTrainCarDeckFactory;
import factory.LondonBoardMapFactory;
import factory.LondonDestinationsFactory;
import factory.LondonTrainCarDeckFactory;
import main.Game;
import ui.GameFrame;
import main.GameInitializer;

import javax.swing.*;
import java.util.ArrayList;

public class TicketToRide {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            GameInitializer g = new GameInitializer(
                    new LondonBoardMapFactory(),
                    new LondonDestinationsFactory(),
                    new DemoTrainCarDeckFactory()
            );
            ArrayList<String> names = new ArrayList<>();
            names.add("Player 1");
            Game game = g.createGame(names);
            GameFrame frame = new GameFrame(game);

            LondonTrainCarDeckFactory factory = new LondonTrainCarDeckFactory();
           // System.out.println(factory.createDeck().cards.size());

        });
    }
}
