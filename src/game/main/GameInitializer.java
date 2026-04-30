package main;

import actors.Player;
import board.BoardMap;
import cards.TrainCarCard;
import decks.DestinationTicketCardDeck;
import decks.FaceUpDisplay;
import decks.TrainCarDeck;
import enums.TrainColour;
import interfaces.BoardMapFactory;
import interfaces.DestinationDeckFactory;
import interfaces.TrainCarDeckFactory;
import ui.GameFrame;
import ui.SwingChoiceHandler;

import java.awt.*;
import java.util.ArrayList;

public class GameInitializer {

    private final BoardMapFactory boardMapFactory;
    private final DestinationDeckFactory destinationDeckFactory;
    private final TrainCarDeckFactory trainCarDeckFactory;

    public GameInitializer(BoardMapFactory map,
                           DestinationDeckFactory destinationDeckFactory,
                           TrainCarDeckFactory trainCarDeckFactory) {
        this.boardMapFactory = map;
        this.destinationDeckFactory = destinationDeckFactory;
        this.trainCarDeckFactory = trainCarDeckFactory;
    }

    public GameFrame createApp(ArrayList<String> playerNames) {
        Game game = createGame(playerNames);
        GameController controller = new GameController(game, new SwingChoiceHandler());
        GameFrame frame = new GameFrame(game, controller);
        controller.attachFrame(frame);
        return frame;
    }

    public Game createGame(ArrayList<String> playerNames) {
        BoardMap boardMap = boardMapFactory.createBoardMap();

        TrainCarDeck trainCarDeck = trainCarDeckFactory.createDeck();
        FaceUpDisplay faceUpDisplay = new FaceUpDisplay(trainCarDeck);

        DestinationTicketCardDeck destDeck = destinationDeckFactory.createDeck(boardMap);

        ArrayList<Player> players = createPlayers(playerNames);

        TurnManager turnManager = new TurnManager(players);

        return new Game(
                boardMap,
                players,
                trainCarDeck,
                faceUpDisplay,
                turnManager,
                destDeck
        );
    }

    private ArrayList<Player> createPlayers(ArrayList<String> playerNames) {
        ArrayList<Player> players = new ArrayList<>();
        TrainColour[] colors = TrainColour.values();
        if (playerNames.size() > colors.length) {
            throw new IllegalArgumentException("Too many players");
        }
        for (int i = 0; i < playerNames.size(); i++) {
            players.add(new Player(playerNames.get(i), colors[i]));
        }

        // DEBUG:
        players.getFirst().addTrainCarCard(new TrainCarCard(Color.BLUE));
        players.getLast().addTrainCarCard(new TrainCarCard(Color.RED));

        return players;
    }
}