package factory;

import actions.DrawDestinationCardAction;
import actors.Player;
import board.BoardMap;
import board.City;
import board.Route;
import board.RouteJSONParser;
import bonus.DestTicketBonusStrategy;
import bonus.EndGameBonusStrategy;
import bonus.LongestPathBonusStrategy;
import cards.DestinationTicketCard;
import cards.TrainCarCard;
import decks.DestinationTicketCardDeck;
import decks.DiscardPile;
import decks.FaceUpDisplay;
import decks.TrainCarCardDeck;
import decks.TrainCarCardPool;
import enums.CardColour;
import game.EndGameManager;
import game.Game;
import game.GameController;
import game.TurnManager;
import org.json.JSONArray;
import org.json.JSONObject;
import org.json.JSONTokener;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

import ui.GameFrame;
import ui.TicketChoiceHandler;

/**
 * Builds every component of one Ticket to Ride game. The map-specific data
 * (board topology, deck composition, ticket list, per-player constants) is
 * parsed directly from the map JSON resource by the {@code create} methods.
 * The JSON carries cities, connections, deck composition, ticket list and
 * per-map constants.
 */
public class GameFactory {

    private static final int INITIAL_DEST_TURN_COST = 2;

    private final List<PlayerConfig> playerConfigs;
    private final JSONObject root;

    /**
     * @param playerConfigs the (name, colour) pairs chosen on the start screen
     * @param mapResource   classpath path to the map JSON, e.g. {@code "/maps/london.json"}
     */
    public GameFactory(List<PlayerConfig> playerConfigs, String mapResource) {
        this.playerConfigs = playerConfigs;
        this.root = readJson(mapResource);
    }

    /**
     * Creates and orchestrates the primary game state, controller, and main window.
     *
     * @return the complete {@link GameFrame} with all panels attached
     */
    public GameFrame createApp() {
        Game game = createGame();
        TurnManager turnManager = new TurnManager(game.getPlayers());
        EndGameManager endGameManager = new EndGameManager(game.getPlayers(), createEndGameBonusStrategies());
        GameController controller = new GameController(game, turnManager, endGameManager);
        GameFrame frame = new GameFrame(game, controller);
        controller.attachFrame(frame);
        return frame;
    }

    /**
     * Instantiates and connects all the inner components needed for a new game.
     *
     * @return a fully initialized {@link Game} object
     */
    public Game createGame() {
        Map<String, City> cityMap = createCitiesLookup(root.getJSONArray("cities"));
        Function<String, City> cityLookup = name -> {
            City c = cityMap.get(name);
            if (c == null) throw new IllegalArgumentException("Unknown city: " + name);
            return c;
        };

        BoardMap boardMap = createBoardMap(cityMap, root.getJSONArray("connections"), cityLookup);
        ArrayList<Player> players = createPlayers(root.getInt("trainPerPlayer"));
        TrainCarCardDeck trainCarCardDeck = createTrainCarCardDeck(root.getJSONObject("trainDeck"));
        DestinationTicketCardDeck destDeck =
                createDestinationDeck(root.getJSONArray("destinationTickets"), cityLookup);

        drawInitialCards(trainCarCardDeck, destDeck, players,
                root.getInt("initialTrainDraw"),
                root.getInt("initialDestDraw"),
                root.getInt("initialDestMin"),
                root.getInt("initialDestMax"));

        FaceUpDisplay faceUpDisplay = new FaceUpDisplay(trainCarCardDeck);
        DiscardPile discardPile = new DiscardPile();
        TrainCarCardPool trainCarCardPool = new TrainCarCardPool(trainCarCardDeck, discardPile, faceUpDisplay);

        return new Game(
                boardMap,
                players,
                trainCarCardPool,
                destDeck);
    }

    /**
     * Builds the board map: collects the cities and parses the connection JSON
     * into route instances via {@link RouteJSONParser}.
     *
     * @param cityMap     resolved cities keyed by name
     * @param connections JSON array of connection objects
     * @param cityLookup  resolves city names to {@link City} instances
     * @return the assembled {@link BoardMap}
     */
    private BoardMap createBoardMap(Map<String, City> cityMap, JSONArray connections,
                                    Function<String, City> cityLookup) {
        ArrayList<City> cities = new ArrayList<>(cityMap.values());
        ArrayList<Route> routes = new ArrayList<>(
                new RouteJSONParser(cityLookup).parseConnections(connections));
        return new BoardMap(cities, routes);
    }

    /**
     * Creates one {@link Player} per start-screen config, each seeded with the
     * given number of train car pieces.
     *
     * @param trainPerPlayer starting train car pieces for every player
     * @return the list of players
     */
    private ArrayList<Player> createPlayers(int trainPerPlayer) {
        ArrayList<Player> players = new ArrayList<>();
        for (PlayerConfig cfg : playerConfigs) {
            players.add(new Player(cfg.name(), cfg.colour(), trainPerPlayer));
        }
        return players;
    }

    /**
     * Builds the train car card deck from the JSON deck spec: the per-colour
     * count for each listed colour plus the locomotive cards.
     *
     * @param obj the {@code trainDeck} JSON object
     * @return the assembled (and shuffled) train car card deck
     */
    private TrainCarCardDeck createTrainCarCardDeck(JSONObject obj) {
        int perColor = obj.getInt("perColorAmount");
        int locos = obj.getInt("locomotiveAmount");
        JSONArray coloursArr = obj.getJSONArray("colours");
        List<TrainCarCard> cards = new ArrayList<>();
        for (int i = 0; i < coloursArr.length(); i++) {
            CardColour colour = CardColour.valueOf(coloursArr.getString(i));
            for (int j = 0; j < perColor; j++) {
                cards.add(new TrainCarCard(colour, false));
            }
        }
        for (int i = 0; i < locos; i++) {
            cards.add(new TrainCarCard(CardColour.LOCOMOTIVE, true));
        }
        return new TrainCarCardDeck(cards);
    }

    /**
     * Builds the destination ticket deck by parsing each ticket entry in the
     * JSON array.
     *
     * @param arr        JSON array of destination ticket objects
     * @param cityLookup resolves city names to {@link City} instances
     * @return the assembled destination ticket deck
     */
    private DestinationTicketCardDeck createDestinationDeck(JSONArray arr, Function<String, City> cityLookup) {
        List<DestinationTicketCard> tickets = new ArrayList<>();
        for (int i = 0; i < arr.length(); i++) {
            tickets.add(DestinationTicketCard.fromJson(arr.getJSONObject(i), cityLookup));
        }
        return new DestinationTicketCardDeck(tickets);
    }

    /**
     * Deals each player their opening hand: a fixed number of train car cards
     * plus an initial destination ticket draw they must partly keep.
     *
     * @param trainCarCardDeck deck dealt the initial train car cards
     * @param destDeck         deck dealt the initial destination tickets
     * @param players          players receiving the opening hands
     * @param initialTrainDraw number of train car cards dealt to each player
     * @param initialDestDraw  number of destination tickets offered to each player
     * @param initialDestMin   minimum tickets each player must keep
     * @param initialDestMax   maximum tickets each player may keep
     */
    private void drawInitialCards(TrainCarCardDeck trainCarCardDeck,
                                  DestinationTicketCardDeck destDeck,
                                  List<Player> players,
                                  int initialTrainDraw,
                                  int initialDestDraw,
                                  int initialDestMin,
                                  int initialDestMax) {
        for (Player player : players) {
            for (int j = 0; j < initialTrainDraw; j++) {
                TrainCarCard card = trainCarCardDeck.drawCard();
                player.addTrainCarCard(card);
            }
            DrawDestinationCardAction action = new DrawDestinationCardAction(
                    destDeck,
                    new TicketChoiceHandler(),
                    initialDestDraw,
                    initialDestMin,
                    initialDestMax,
                    INITIAL_DEST_TURN_COST);
            action.execute(player);
        }
    }

    /**
     * Builds the end-game bonus strategies applied when scoring: longest path
     * and completed destination tickets.
     *
     * @return the ordered list of end-game bonus strategies
     */
    private List<EndGameBonusStrategy> createEndGameBonusStrategies() {
        List<EndGameBonusStrategy> strategies = new ArrayList<>();
        strategies.add(new LongestPathBonusStrategy());
        strategies.add(new DestTicketBonusStrategy());
        return strategies;
    }

    /**
     * Parses the cities JSON array into a name-keyed lookup used to resolve
     * city references elsewhere in the map data.
     *
     * @param arr JSON array of city objects
     * @return cities keyed by name
     */
    private Map<String, City> createCitiesLookup(JSONArray arr) {
        Map<String, City> map = new HashMap<>();
        for (int i = 0; i < arr.length(); i++)   {
            JSONObject c = arr.getJSONObject(i);
            String cityName = c.getString("name");
            map.put(cityName, City.fromJson(c));
        }
        return map;
    }

    /**
     * Reads and parses a map JSON resource from the classpath.
     *
     * @param resourcePath classpath path to the map JSON
     * @return the parsed root JSON object
     * @throws IllegalArgumentException if the resource is not found
     * @throws RuntimeException         if the resource cannot be read
     */
    private JSONObject readJson(String resourcePath) {
        try (InputStream in = GameFactory.class.getResourceAsStream(resourcePath)) {
            if (in == null) {
                throw new IllegalArgumentException("Map resource not found on classpath: " + resourcePath);
            }
            return new JSONObject(new JSONTokener(in));
        } catch (java.io.IOException e) {
            throw new RuntimeException("Failed to read map resource: " + resourcePath, e);
        }
    }
}