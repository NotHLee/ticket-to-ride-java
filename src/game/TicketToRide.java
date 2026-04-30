import factory.DemoTrainCarDeckFactory;
import factory.LondonBoardMapFactory;
import factory.LondonDestinationsFactory;
import factory.LondonTrainCarDeckFactory;
import interfaces.TrainCarDeckFactory;
import main.Game;
import ui.GameFrame;
import main.GameInitializer;

import javax.swing.*;
import java.util.ArrayList;

public class TicketToRide {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {

            // if doing setup, this is some FAQ:
            // 1. for now, ask for player 1 color & player 2 color but preferably make it so you can inject N players
            // 2. for now, hardcode London map and decks, but make it extensible for the GUI can select the map in future
            // 3. the map determines the deck also, so maybe some grouping would be nice
            GameInitializer g = new GameInitializer(
                    new LondonBoardMapFactory(),
                    new LondonDestinationsFactory(),
                    new LondonTrainCarDeckFactory() {
                    }
            );
            ArrayList<String> names = new ArrayList<>();
            names.add("Player 1");
            names.add("Player 2");
            Game game = g.createGame(names);
            GameFrame frame = new GameFrame(game);
        });
    }
}
