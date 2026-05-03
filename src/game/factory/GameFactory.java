package factory;


import actors.Player;
import board.BoardMap;
import decks.DestinationTicketCardDeck;
import decks.DiscardPile;
import decks.FaceUpDisplay;
import decks.TrainCarCardDeck;
import main.Game;
import main.GameController;
import main.TurnManager;
import scoring.EndGameBonusManager;
import scoring.EndGameBonusStrategy;
import ui.GameFrame;

import java.util.ArrayList;
import java.util.List;

/**
 * A class representing game factory
 * @author Lim Lay Ean
 */
public abstract class GameFactory {

    private final List<String> playerNames;

    /**
     * a constructor for game factory
     * @param playerNames a list of player names
     */
    public GameFactory(List<String> playerNames) {
        this.playerNames = playerNames;


    }

    /**
     * create the game frame of the game
     * @return main game frame
     */
    public GameFrame createApp() {
        Game game = createGame();
        GameController controller = new GameController(game);
        GameFrame frame = new GameFrame(game, controller);
        controller.attachFrame(frame);
        return frame;
    }

    /**
     * method to create all the game components
     * @return Game object
     */
    public Game createGame(){
        // 1. Create board map
        BoardMap boardMap = createBoardMap();

        // 2. Create player object and assign train color
        ArrayList<Player> players = createPlayers(playerNames);

        // 3. create the train card deck and shuffle
        TrainCarCardDeck trainCarCardDeck = createTrainCarCardDeck();

        // 4. create destinationTicketCard deck
        DestinationTicketCardDeck destDeck = createDestinationDeck(boardMap);
        drawInitialCards(trainCarCardDeck,destDeck,players);

        FaceUpDisplay faceUpDisplay = new FaceUpDisplay(trainCarCardDeck);

        // create turn manager and register players
        TurnManager turnManager = new TurnManager(players);
        DiscardPile discardPile = new DiscardPile();


        EndGameBonusManager endGameBonusManager= new EndGameBonusManager();
        List<EndGameBonusStrategy> endGameBonusStrategies = createEndGameBonusStrategies();

        return new Game(
                boardMap,
                players,
                trainCarCardDeck,
                faceUpDisplay,
                turnManager,
                endGameBonusManager,
                endGameBonusStrategies,
                discardPile,
                destDeck);

    }

    protected abstract void drawInitialCards(TrainCarCardDeck trainCarCardDeck, DestinationTicketCardDeck destDeck,List<Player> players);
    protected abstract BoardMap createBoardMap();
    protected abstract ArrayList<Player> createPlayers(List<String> playerNames);
    protected abstract TrainCarCardDeck createTrainCarCardDeck();
    protected abstract DestinationTicketCardDeck createDestinationDeck(BoardMap map);
    protected abstract List<EndGameBonusStrategy> createEndGameBonusStrategies();


}
