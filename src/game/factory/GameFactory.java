package factory;

import actions.DrawDestinationCardAction;
import actors.Player;
import board.BoardMap;
import bonus.DestTicketBonusStrategy;
import bonus.EndGameBonusStrategy;
import bonus.LongestPathBonusStrategy;
import cards.TrainCarCard;
import decks.DestinationTicketCardDeck;
import decks.DiscardPile;
import decks.FaceUpDisplay;
import decks.TrainCarCardDeck;
import decks.TrainCarCardPool;
import enums.CardColour;
import game.Game;
import game.GameController;
import game.TurnManager;
import java.util.ArrayList;
import java.util.List;
import ui.GameFrame;
import ui.TicketChoiceHandler;

/**
 * Builds every component of one Ticket to Ride game. The map-specific data
 * (board topology, deck composition, ticket list, per-player constants) all
 * come from a {@link MapConfig} parsed from JSON, so this class needs no
 * subclasses to add a new map — just ship a new JSON file.
 *
 * @author Lim Lay Ean
 */
public class GameFactory {

    private static final int INITIAL_DEST_TURN_COST = 2;

    private final List<PlayerConfig> playerConfigs;
    private final MapConfig mapConfig;

    /**
     * @param playerConfigs the (name, colour) pairs chosen on the start screen
     * @param mapConfig     the parsed map JSON for the chosen variant
     */
    public GameFactory(List<PlayerConfig> playerConfigs, MapConfig mapConfig) {
        this.playerConfigs = playerConfigs;
        this.mapConfig = mapConfig;
    }

    /**
     * Creates and orchestrates the primary game state, controller, and main window.
     *
     * @return the complete {@link GameFrame} with all panels attached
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
     * @return a fully initialized {@link Game} object
     */
    public Game createGame() {
        BoardMap boardMap = mapConfig.boardMap();
        ArrayList<Player> players = createPlayers();
        TrainCarCardDeck trainCarCardDeck = createTrainCarCardDeck();
        DestinationTicketCardDeck destDeck = createDestinationDeck();

        drawInitialCards(trainCarCardDeck, destDeck, players);

        FaceUpDisplay faceUpDisplay = new FaceUpDisplay(trainCarCardDeck);
        DiscardPile discardPile = new DiscardPile();
        TrainCarCardPool trainCarCardPool = new TrainCarCardPool(trainCarCardDeck, discardPile, faceUpDisplay);

        TurnManager turnManager = new TurnManager(players);

        return new Game(
                boardMap,
                players,
                trainCarCardPool,
                turnManager,
                createEndGameBonusStrategies(),
                destDeck);
    }

    private ArrayList<Player> createPlayers() {
        ArrayList<Player> players = new ArrayList<>();
        for (PlayerConfig cfg : playerConfigs) {
            players.add(new Player(cfg.name(), cfg.colour(), mapConfig.trainPerPlayer()));
        }
        return players;
    }

    private TrainCarCardDeck createTrainCarCardDeck() {
        MapConfig.TrainDeckSpec spec = mapConfig.trainDeck();
        List<TrainCarCard> cards = new ArrayList<>();
        for (CardColour colour : spec.colours()) {
            for (int i = 0; i < spec.perColorAmount(); i++) {
                cards.add(new TrainCarCard(colour, false));
            }
        }
        for (int i = 0; i < spec.locomotiveAmount(); i++) {
            cards.add(new TrainCarCard(CardColour.LOCOMOTIVE, true));
        }
        return new TrainCarCardDeck(cards);
    }

    private DestinationTicketCardDeck createDestinationDeck() {
        return new DestinationTicketCardDeck(new ArrayList<>(mapConfig.destinationTickets()));
    }

    private void drawInitialCards(TrainCarCardDeck trainCarCardDeck,
                                  DestinationTicketCardDeck destDeck,
                                  List<Player> players) {
        for (Player player : players) {
            for (int j = 0; j < mapConfig.initialTrainDraw(); j++) {
                TrainCarCard card = trainCarCardDeck.drawCard();
                player.addTrainCarCard(card);
            }
            DrawDestinationCardAction action = new DrawDestinationCardAction(
                    destDeck,
                    new TicketChoiceHandler(),
                    mapConfig.initialDestDraw(),
                    mapConfig.initialDestMin(),
                    mapConfig.initialDestMax(),
                    INITIAL_DEST_TURN_COST);
            action.execute(player);
        }
    }

    private List<EndGameBonusStrategy> createEndGameBonusStrategies() {
        List<EndGameBonusStrategy> strategies = new ArrayList<>();
        strategies.add(new LongestPathBonusStrategy());
        strategies.add(new DestTicketBonusStrategy());
        return strategies;
    }
}
