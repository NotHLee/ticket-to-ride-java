package factory;

import actors.Player;
import board.BoardMap;
import bonus.EndGameBonusStrategy;
import decks.DestinationTicketCardDeck;
import decks.DiscardPile;
import decks.FaceUpDisplay;
import decks.TrainCarCardDeck;
import decks.TrainCarCardPool;
import game.Game;
import game.GameController;
import game.TurnManager;
import java.util.ArrayList;
import java.util.List;
import ui.GameFrame;

/**
 * An abstract factory responsible for creating all elements needed for a game of Ticket to Ride.
 *
 * <p>Provides standard methods to set up players, UI components, and common decks while leaving
 * concrete variant rules (such as board maps and deck configurations) to specific game version subclasses.
 *
 * @author Lim Lay Ean
 */
public abstract class GameFactory {

    private final List<PlayerConfig> playerConfigs;

    /**
     * Constructs the factory with the participating players.
     *
     * @param playerConfigs The (name, colour) pairs chosen on the start screen.
     */
    public GameFactory(List<PlayerConfig> playerConfigs) {
        this.playerConfigs = playerConfigs;
    }

    /**
     * Creates and orchestrates the primary game state, controller, and main window.
     *
     * @return The complete {@link GameFrame} with all panels attached.
     */
    public GameFrame createApp() {
        Game game = createGame();
        GameController controller = new GameController(game);
        GameFrame frame = new GameFrame(game, controller);
        controller.attachFrame(frame);
        return frame;
    }

    /**
     * Instantiates and connects all the critical inner components needed for a new game.
     *
     * @return A fully initialized {@link Game} object.
     */
    public Game createGame() {
        // Create board map
        BoardMap boardMap = createBoardMap();

        // Create player object and assign train color
        ArrayList<Player> players = createPlayers(playerConfigs);

        // create the train card deck and shuffle cards
        TrainCarCardDeck trainCarCardDeck = createTrainCarCardDeck();

        // create destinationTicketCard deck
        DestinationTicketCardDeck destDeck = createDestinationDeck(boardMap);

        // give players initial destination cards
        drawInitialCards(trainCarCardDeck, destDeck, players);

        // create train car card coordinator
        FaceUpDisplay faceUpDisplay = new FaceUpDisplay(trainCarCardDeck);
        DiscardPile discardPile = new DiscardPile();
        TrainCarCardPool trainCarCardPool = new TrainCarCardPool(trainCarCardDeck, discardPile, faceUpDisplay);

        // create turn manager
        TurnManager turnManager = new TurnManager(players);

        List<EndGameBonusStrategy> endGameBonusStrategies = createEndGameBonusStrategies();

        return new Game(
                boardMap,
                players,
                trainCarCardPool,
                turnManager,
                endGameBonusStrategies,
                destDeck);
    }

    /**
     * Draws and distributes initial cards and tickets to players according to typical game variant rules.
     *
     * @param trainCarCardDeck The main train car drawing deck.
     * @param destDeck The destination ticket drawing deck.
     * @param players The players receiving cards.
     */
    protected abstract void drawInitialCards(TrainCarCardDeck trainCarCardDeck, DestinationTicketCardDeck destDeck, List<Player> players);

    /**
     * Instantiates the map topology for the concrete game version.
     *
     * @return The populated {@link BoardMap}.
     */
    protected abstract BoardMap createBoardMap();

    /**
     * Converts the chosen (name, colour) configs into player objects.
     *
     * @param playerConfigs List of player configurations from the start screen.
     * @return A constructed list of valid {@link Player} entities.
     */
    protected abstract ArrayList<Player> createPlayers(List<PlayerConfig> playerConfigs);

    /**
     * Configures the total standard deck of train car cards appropriate for the specific format.
     *
     * @return A populated {@link TrainCarCardDeck}.
     */
    protected abstract TrainCarCardDeck createTrainCarCardDeck();

    /**
     * Provides the list of end-game bonus strategies for standard map rules (e.g., longest path).
     *
     * @return The relevant list of {@link EndGameBonusStrategy}.
     */
    protected abstract List<EndGameBonusStrategy> createEndGameBonusStrategies();

    /**
     * Configures the destination tickets appropriately aligned to the particular board map.
     *
     * @param map The respective board map from which tickets originate.
     * @return A shuffled {@link DestinationTicketCardDeck}.
     */
    protected abstract DestinationTicketCardDeck createDestinationDeck(BoardMap map);

}
