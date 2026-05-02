package main;

import actions.DrawDestinationCardAction;
import actors.Player;
import board.BoardMap;
import cards.TrainCarCard;
import decks.DestinationTicketCardDeck;
import decks.DiscardPile;
import decks.FaceUpDisplay;
import decks.TrainCarCardDeck;
import enums.TrainColour;
import interfaces.BoardMapFactory;
import interfaces.DestinationDeckFactory;
import interfaces.TrainCarDeckFactory;
import scoring.EndGameBonusManager;
import scoring.LongestPathBonusStrategy;
import scoring.EndGameBonusStrategy;
import scoring.DestTicketBonusStrategy;
import ui.GameFrame;
import ui.SwingChoiceHandler;

import java.util.ArrayList;
import java.util.List;

public class GameInitializer {

    private final BoardMapFactory boardMapFactory;
    private final DestinationDeckFactory destinationDeckFactory;
    private final TrainCarDeckFactory trainCarDeckFactory;
    public static final int INITIAL_DRAW_AMOUNT = 4;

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
        // 1. Create board map
        BoardMap boardMap = boardMapFactory.createBoardMap();

        // 2. Create player object and assign train color
        ArrayList<Player> players = createPlayers(playerNames);

        // 3. create the train card deck and shuffle
        TrainCarCardDeck trainCarCardDeck = trainCarDeckFactory.createDeck();

        // 4. create destinationTicketCard deck
        DestinationTicketCardDeck destDeck = destinationDeckFactory.createDeck(boardMap);
        for (int i = 0; i< players.size();i++){

            Player player = players.get(i);
            for(int j= 0; j < INITIAL_DRAW_AMOUNT; j++){
                TrainCarCard card = trainCarCardDeck.drawCard();
                player.addTrainCarCard(card);
            }

            DrawDestinationCardAction action = new DrawDestinationCardAction(destDeck,new SwingChoiceHandler(),2);
            action.execute(player);
        }

        FaceUpDisplay faceUpDisplay = new FaceUpDisplay(trainCarCardDeck::drawIfAvailable);

        // create turn manager and register players
        TurnManager turnManager = new TurnManager(players);

        EndGameBonusManager endGameBonusManager = new EndGameBonusManager();
        List<EndGameBonusStrategy> scoringStrategies = new ArrayList<>();
        scoringStrategies.add(new LongestPathBonusStrategy());
        scoringStrategies.add(new DestTicketBonusStrategy());

        DiscardPile discardPile = new DiscardPile();
        trainCarCardDeck.addListener(discardPile);
        faceUpDisplay.addListener(discardPile);

        return new Game(
                boardMap,
                players,
                trainCarCardDeck,
                faceUpDisplay,
                turnManager,
                endGameBonusManager,
                scoringStrategies,
                discardPile,
                destDeck
        );


        // return new Game(boardMap,players,new TrainCarDeck(),destDeck);

    }

    private ArrayList<Player> createPlayers(ArrayList<String> playerNames){
        // TODO: this is hardcode, should change to factory
        int trainCar = 17;
        ArrayList<Player> players = new ArrayList<>();
        TrainColour[] colors = TrainColour.values();
        if (playerNames.size()>colors.length){
            throw new IllegalArgumentException("Too many players");
        }
        for (int i = 0; i<playerNames.size();i++){
            players.add(new Player(playerNames.get(i),colors[i], trainCar));
        }

        return players;
    }

}