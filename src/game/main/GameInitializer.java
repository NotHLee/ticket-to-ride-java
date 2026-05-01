package main;

import actions.DrawDestinationCardAction;
import actors.Player;
import board.BoardMap;
import cards.TrainCarCard;
import decks.DestinationTicketCardDeck;
import decks.DiscardPile;
import decks.FaceUpDisplay;
import decks.TrainCarDeck;
import enums.TrainColour;
import interfaces.BoardMapFactory;
import interfaces.DestinationDeckFactory;
import interfaces.TrainCarDeckFactory;
import ui.GameFrame;
import ui.SwingChoiceHandler;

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
        GameController controller = new GameController(game);
        GameFrame frame = new GameFrame(game, controller);
        controller.attachFrame(frame);
        return frame;
    }

    public Game createGame(ArrayList<String> playerNames){
        int initialDraw = 4;
        // 1. Create board map
        BoardMap boardMap = boardMapFactory.createBoardMap();

        // 2. Create player object and assign train color
        ArrayList<Player> players = createPlayers(playerNames);

        // 3. create the train card deck and shuffle
        TrainCarDeck trainCarDeck = trainCarDeckFactory.createDeck();

        // 4. create destinationTicketCard deck
        DestinationTicketCardDeck destDeck = destinationDeckFactory.createDeck(boardMap);
        for (int i = 0; i< players.size();i++){

            Player player = players.get(i);
            for(int j= 0; j<initialDraw;j++){
                TrainCarCard card = trainCarDeck.drawCard();
                player.addTrainCarCard(card);

            }


            DrawDestinationCardAction action = new DrawDestinationCardAction(destDeck,new SwingChoiceHandler(),2);
            action.execute(player);
        }

        FaceUpDisplay faceUpDisplay = new FaceUpDisplay(trainCarDeck);

        // create turn manager and register players
        TurnManager turnManager = new TurnManager(players);

        DiscardPile discardPile = new DiscardPile();


        return new Game(
                boardMap,
                players,
                trainCarDeck,
                faceUpDisplay,
                turnManager,
                discardPile,
                destDeck
        );


        // return new Game(boardMap,players,new TrainCarDeck(),destDeck);

    }

    private ArrayList<Player> createPlayers(ArrayList<String> playerNames){
        int trainCar = 17;
        ArrayList<Player> players = new ArrayList<>();
        TrainColour[] colors = TrainColour.values();
        if (playerNames.size()>colors.length){
            throw new IllegalArgumentException("Too many players");
        }
        for (int i = 0; i<playerNames.size();i++){
            players.add(new Player(playerNames.get(i),colors[i], trainCar));
        }

        // DEBUG:
//        players.getFirst().addTrainCarCard(new TrainCarCard(Color.BLUE));
//        players.getLast().addTrainCarCard(new TrainCarCard(Color.RED));
//        players.get(0).addTrainCarCard(new TrainCarCard(Color.BLUE));
//        players.get(0).addTrainCarCard(new TrainCarCard(Color.RED));

        return players;
    }

}