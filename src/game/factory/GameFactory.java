package factory;


import actions.DrawDestinationCardAction;
import actors.Player;
import board.BoardMap;
import cards.TrainCarCard;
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
import ui.SwingChoiceHandler;

import java.util.ArrayList;
import java.util.List;

public abstract class GameFactory {

    private List<String> playerNames;


    public GameFactory(List<String> playerNames) {
        this.playerNames = playerNames;
        System.out.println(playerNames);

    }

    public GameFrame createApp() {
        Game game = createGame();
        GameController controller = new GameController(game);
        GameFrame frame = new GameFrame(game, controller);
        controller.attachFrame(frame);
        return frame;
    }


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

        FaceUpDisplay faceUpDisplay = new FaceUpDisplay(trainCarCardDeck::drawIfAvailable);

        // create turn manager and register players
        TurnManager turnManager = new TurnManager(players);
        DiscardPile discardPile = new DiscardPile();
        trainCarCardDeck.addListener(discardPile);
        faceUpDisplay.addListener(discardPile);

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


    public List<String> getPlayerNames() {
        return playerNames;
    }


    public abstract void drawInitialCards(TrainCarCardDeck trainCarCardDeck, DestinationTicketCardDeck destDeck,List<Player> players);
    protected abstract BoardMap createBoardMap();
    protected abstract ArrayList<Player> createPlayers(List<String> playerNames);
    protected abstract TrainCarCardDeck createTrainCarCardDeck();
    protected abstract DestinationTicketCardDeck createDestinationDeck(BoardMap map);
    protected abstract List<EndGameBonusStrategy> createEndGameBonusStrategies();


}
