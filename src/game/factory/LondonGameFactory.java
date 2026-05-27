package factory;

import actions.DrawDestinationCardAction;
import actors.Player;
import board.BoardMap;
import board.City;
import board.ColourRule;
import board.Connection;
import board.FerryRoute;
import board.FixedColourRule;
import board.NormalRoute;
import board.Route;
import board.WildColourRule;
import bonus.DestTicketBonusStrategy;
import bonus.EndGameBonusStrategy;
import bonus.LongestPathBonusStrategy;
import cards.DestinationTicketCard;
import cards.TrainCarCard;
import decks.DestinationTicketCardDeck;
import decks.TrainCarCardDeck;
import enums.CardColour;
import enums.TrainColour;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import ui.TicketChoiceHandler;

/**
 * A factory subclass responsible for initializing the London Map variation of Ticket to Ride.
 *
 * <p>Creates all game elements following London-specific distributions (e.g., total cards, ticket deck).
 *
 * @author Lim Lay Ean
 */
public class LondonGameFactory extends GameFactory {

    public static final int PER_COLOR_TRAIN_AMOUNT = 6;
    public static final int LOCOMOTIVE_AMOUNT = 8;
    public static final int INITIAL_DRAW_AMOUNT = 4;
    public static final int TRAIN_PER_PLAYER = 17;
    public static final int INITIAL_DEST_DRAW = 3;
    public static final int INITIAL_DEST_MIN = 2;
    public static final int INITIAL_DEST_MAX = 3;

    /**
     * Constructs a LondonGameFactory.
     *
     * @param playerNames The list of participating player names.
     */
    public LondonGameFactory(List<String> playerNames) {
        super(playerNames);
    }

    /**
     * Distributes the initial train car cards and destination ticket cards to players dynamically.
     *
     * @param trainCarCardDeck The main train car drawing deck.
     * @param destDeck The destination ticket card deck.
     * @param players The players receiving cards.
     */
    @Override
    protected void drawInitialCards(TrainCarCardDeck trainCarCardDeck, DestinationTicketCardDeck destDeck, List<Player> players) {
        for (Player player : players) {
            for (int j = 0; j < INITIAL_DRAW_AMOUNT; j++) {
                TrainCarCard card = trainCarCardDeck.drawCard();
                player.addTrainCarCard(card);
            }

            DrawDestinationCardAction action = new DrawDestinationCardAction(destDeck, new TicketChoiceHandler(), INITIAL_DEST_DRAW, INITIAL_DEST_MIN, INITIAL_DEST_MAX, 2);
            action.execute(player);
        }
    }

    /**
     * Constructs the standard deck of train car cards tailored to the London scale.
     *
     * @return The populated {@link TrainCarCardDeck}.
     */
    @Override
    public TrainCarCardDeck createTrainCarCardDeck() {
        List<TrainCarCard> cards = new ArrayList<>();
        List<CardColour> trainColours = List.of(
                CardColour.PINK, CardColour.BLUE, CardColour.YELLOW,
                CardColour.ORANGE, CardColour.BLACK, CardColour.GREEN);

        trainColours.forEach(colour -> {
            for (int i = 0; i < PER_COLOR_TRAIN_AMOUNT; i++) {
                cards.add(new TrainCarCard(colour, false));
            }
        });

        for (int i = 0; i < LOCOMOTIVE_AMOUNT; i++) {
            cards.add(new TrainCarCard(CardColour.LOCOMOTIVE, true));
        }

        return new TrainCarCardDeck(cards);
    }

    /**
     * Constructs and shuffles the deck of destination tickets referencing the London map.
     *
     * @param map The context BoardMap for resolving city references.
     * @return A constructed and shuffled {@link DestinationTicketCardDeck}.
     */
    @Override
    protected DestinationTicketCardDeck createDestinationDeck(BoardMap map) {
        ArrayList<DestinationTicketCard> tickets = createTickets(map);
        Collections.shuffle(tickets);
        return new DestinationTicketCardDeck(tickets);
    }

    /**
     * Helper logic to instantiate a singular destination ticket card payload.
     *
     * @param map The board representing cities.
     * @param city1 The origin city name.
     * @param city2 The destination city name.
     * @param points The point values rewarded upon completion.
     * @return A newly built {@link DestinationTicketCard}.
     */
    private DestinationTicketCard createDestinationTicket(BoardMap map, String city1, String city2, int points) {
        City cityOne = map.getCityByName(city1);
        City cityTwo = map.getCityByName(city2);

        return new DestinationTicketCard(cityOne, cityTwo, points);
    }

    /**
     * Prepares and provides all destination tickets active in the London variation.
     *
     * @param boardMap The configured map to query city objects from.
     * @return A standard array of valid London destination tickets.
     */
    private ArrayList<DestinationTicketCard> createTickets(BoardMap boardMap) {
        ArrayList<DestinationTicketCard> tickets = new ArrayList<>();

        tickets.add(createDestinationTicket(boardMap, "Baker Street", "Brick Lane", 4));
        tickets.add(createDestinationTicket(boardMap, "Baker Street", "St Paul's", 9));
        tickets.add(createDestinationTicket(boardMap, "St Paul's", "Big Ben", 5));
        tickets.add(createDestinationTicket(boardMap, "King's Cross", "Waterloo", 8));
        tickets.add(createDestinationTicket(boardMap, "Buckingham Palace", "British Museum", 4));
        tickets.add(createDestinationTicket(boardMap, "Buckingham Palace", "Tower of London", 5));
        tickets.add(createDestinationTicket(boardMap, "Buckingham Palace", "Globe Theatre", 5));
        tickets.add(createDestinationTicket(boardMap, "Hyde Park", "Globe Theatre", 5));
        tickets.add(createDestinationTicket(boardMap, "Hyde Park", "Elephant & Castle", 5));
        tickets.add(createDestinationTicket(boardMap, "Waterloo", "Brick Lane", 4));
        tickets.add(createDestinationTicket(boardMap, "Waterloo", "Tower of London", 6));
        tickets.add(createDestinationTicket(boardMap, "Trafalgar Square", "Brick Lane", 7));
        tickets.add(createDestinationTicket(boardMap, "Big Ben", "Brick Lane", 5));
        tickets.add(createDestinationTicket(boardMap, "Covent Garden", "Elephant & Castle", 6));
        tickets.add(createDestinationTicket(boardMap, "Regent's Park", "Tower of London", 12));
        tickets.add(createDestinationTicket(boardMap, "The Charterhouse", "Elephant & Castle", 5));
        tickets.add(createDestinationTicket(boardMap, "Piccadilly Circus", "Elephant & Castle", 11));
        tickets.add(createDestinationTicket(boardMap, "British Museum", "Globe Theatre", 6));
        tickets.add(createDestinationTicket(boardMap, "Brick Lane", "Covent Garden", 11));
        tickets.add(createDestinationTicket(boardMap, "King's Cross", "Waterloo", 8));

        return tickets;
    }

    /**
     * Constructs the board map comprising the interconnected city map node-web.
     *
     * @return The fully populated representation of the board map.
     */
    @Override
    protected BoardMap createBoardMap() {
        Map<String, City> city = createCities();

        ArrayList<City> cityList = new ArrayList<>(city.values());
        ArrayList<Route> routes = createRoutes(city);

        return new BoardMap(cityList, routes);
    }

    /**
     * Helper function resolving the initial geographic configurations representing London graph boundaries.
     *
     * @return A map dictionary grouping strings of names tied to generated actual Map instances.
     */
    private Map<String, City> createCities() {
        Map<String, City> cities = new HashMap<>();

        cities.put("Regent's Park", new City(250, 80, "Regent's Park"));
        cities.put("King's Cross", new City(480, 80, "King's Cross"));
        cities.put("Baker Street", new City(180, 220, "Baker Street"));
        cities.put("The Charterhouse", new City(530, 220, "The Charterhouse"));
        cities.put("Brick Lane", new City(730, 180, "Brick Lane"));
        cities.put("British Museum", new City(340, 280, "British Museum"));
        cities.put("St Paul's", new City(540, 330, "St Paul's"));
        cities.put("Tower of London", new City(750, 310, "Tower of London"));
        cities.put("Piccadilly Circus", new City(230, 390, "Piccadilly Circus"));
        cities.put("Covent Garden", new City(410, 380, "Covent Garden"));
        cities.put("Globe Theatre", new City(640, 390, "Globe Theatre"));
        cities.put("Trafalgar Square", new City(350, 450, "Trafalgar Square"));
        cities.put("Waterloo", new City(470, 470, "Waterloo"));
        cities.put("Hyde Park", new City(150, 480, "Hyde Park"));
        cities.put("Buckingham Palace", new City(270, 540, "Buckingham Palace"));
        cities.put("Big Ben", new City(390, 540, "Big Ben"));
        cities.put("Elephant & Castle", new City(570, 550, "Elephant & Castle"));

        return cities;
    }

    /**
     * Constructs all connection route spans between the previously configured map nodes.
     *
     * @param c A hash map index matching exact string names directly to the previously formed memory layout entities.
     * @return A collection list compiling every independent segment required.
     */
    protected ArrayList<Route> createRoutes(Map<String, City> c) {
        ArrayList<Route> routes = new ArrayList<>();

        addConnection(routes, c.get("Regent's Park"), c.get("Baker Street"), 2, false, CardColour.BLUE);
        addConnection(routes, c.get("Regent's Park"), c.get("King's Cross"), 3, false, CardColour.GREEN);
        addConnection(routes, c.get("Regent's Park"), c.get("British Museum"), 3, false, CardColour.YELLOW);

        addConnection(routes, c.get("Baker Street"), c.get("British Museum"), 4, false, CardColour.ORANGE);
        addConnection(routes, c.get("Baker Street"), c.get("Hyde Park"), 4, false, CardColour.BLACK);

        addConnection(routes, c.get("Baker Street"), c.get("Piccadilly Circus"), 4, true, CardColour.GREY);

        // DOUBLE
        addConnection(routes, c.get("Hyde Park"), c.get("Piccadilly Circus"), 2, true,
                CardColour.GREY, CardColour.GREY);

        // DOUBLE
        addConnection(routes, c.get("Hyde Park"), c.get("Buckingham Palace"), 1, false,
                CardColour.YELLOW, CardColour.ORANGE);

        addConnection(routes, c.get("Buckingham Palace"), c.get("Piccadilly Circus"), 2, false, CardColour.PINK);
        addConnection(routes, c.get("Buckingham Palace"), c.get("Trafalgar Square"), 2, true, CardColour.GREY);
        addConnection(routes, c.get("Buckingham Palace"), c.get("Big Ben"), 2, false, CardColour.GREEN);

        // Ferry routes
        addFerry(routes, c.get("Big Ben"), c.get("Waterloo"), 1, 1, false, CardColour.BLUE);
        addFerry(routes, c.get("Big Ben"), c.get("Elephant & Castle"), 3, 1, false, CardColour.ORANGE);    // this is orignal blue, ferry and grey for demo only
        addConnection(routes, c.get("Big Ben"), c.get("Trafalgar Square"), 1, true, CardColour.GREY);

        // DOUBLE
        addConnection(routes, c.get("Trafalgar Square"), c.get("Covent Garden"), 1, false,
                CardColour.BLACK, CardColour.PINK);

        // DOUBLE
        addConnection(routes, c.get("Trafalgar Square"), c.get("Piccadilly Circus"), 1, false,
                CardColour.BLUE, CardColour.ORANGE);

        addConnection(routes, c.get("Trafalgar Square"), c.get("Waterloo"), 2, true, CardColour.GREY);

        // DOUBLE
        addConnection(routes, c.get("Covent Garden"), c.get("British Museum"), 1, true,
                CardColour.GREY, CardColour.GREY);

        // DOUBLE
        addConnection(routes, c.get("Covent Garden"), c.get("Piccadilly Circus"), 1, false,
                CardColour.GREEN, CardColour.YELLOW);

        // DOUBLE
        addConnection(routes, c.get("Covent Garden"), c.get("St Paul's"), 3, true,
                CardColour.GREY, CardColour.GREY);

        addConnection(routes, c.get("British Museum"), c.get("Piccadilly Circus"), 2, true, CardColour.GREY);
        addConnection(routes, c.get("British Museum"), c.get("King's Cross"), 2, false, CardColour.BLACK);
        addConnection(routes, c.get("British Museum"), c.get("The Charterhouse"), 4, false, CardColour.BLUE);

        addConnection(routes, c.get("King's Cross"), c.get("The Charterhouse"), 2, false, CardColour.PINK);

        addConnection(routes, c.get("Waterloo"), c.get("Globe Theatre"), 2, false, CardColour.PINK);
        addConnection(routes, c.get("Waterloo"), c.get("Elephant & Castle"), 2, false, CardColour.ORANGE);

        addConnection(routes, c.get("Globe Theatre"), c.get("Tower of London"), 3, true, CardColour.GREY);
        addConnection(routes, c.get("Globe Theatre"), c.get("Elephant & Castle"), 2, false, CardColour.GREEN);

        // DOUBLE
        addConnection(routes, c.get("Globe Theatre"), c.get("St Paul's"), 1, true,
                CardColour.GREY, CardColour.GREY);

        addConnection(routes, c.get("Elephant & Castle"), c.get("Tower of London"), 4, false, CardColour.BLACK);

        // DOUBLE
        addConnection(routes, c.get("St Paul's"), c.get("Tower of London"), 3, false,
                CardColour.PINK, CardColour.YELLOW);

        addConnection(routes, c.get("St Paul's"), c.get("Brick Lane"), 3, false, CardColour.ORANGE);
        addConnection(routes, c.get("St Paul's"), c.get("The Charterhouse"), 1, false, CardColour.BLACK);
        addConnection(routes, c.get("The Charterhouse"), c.get("Brick Lane"), 3, false, CardColour.GREEN);
        addConnection(routes, c.get("Brick Lane"), c.get("Tower of London"), 3, false, CardColour.BLUE);

        return routes;
    }

    /**
     * Internal framework utility used strictly generating route link objects while resolving object dependencies
     * linking the internal route data backwards reflecting corresponding connections map entries.
     *
     * @param routes Expanding list pointer that the created map ties into appending onto sequentially.
     * @param a Primary endpoint origin point.
     * @param b Target ending map object location.
     * @param length The expected integer node length representing total cars necessary spanning exactly.
     * @param isWild Identifying specific parameter signifying whether wild elements resolve or direct colored specific variants.
     * @param colours Varargs array mapping any array values corresponding exact to requested colour definitions.
     */
    private void addConnection(List<Route> routes,
                               City a,
                               City b,
                               int length,
                               boolean isWild,
                               CardColour... colours) {
        List<Route> connectionRoutes = new ArrayList<>();

        for (CardColour colour : colours) {
            ColourRule rule = isWild ? new WildColourRule() : new FixedColourRule();
            connectionRoutes.add(new NormalRoute(a, b, length, colour, rule));
        }

        Connection conn = new Connection(a, b, connectionRoutes);

        for (Route r : connectionRoutes) {
            r.setConnection(conn);
            routes.add(r);
        }
    }

    /**
     * Adds a single ferry route between two cities, wrapped in its own Connection.
     *
     * @param routes accumulator that the new route is appended to
     * @param a one endpoint city
     * @param b other endpoint city
     * @param length total length of the route (colour spaces + locomotive spaces)
     * @param locomotiveCost number of locomotive icons on the route
     * @param colour colour of the route's non-locomotive spaces
     */
    private void addFerry(List<Route> routes,
                          City a,
                          City b,
                          int length,
                          int locomotiveCost,
                          boolean isWild,
                          CardColour colour) {
        FerryRoute ferry;
        if (isWild) {
            ferry = new FerryRoute(a, b, length, colour, new WildColourRule(), locomotiveCost);
        } else {
            ferry = new FerryRoute(a, b, length, colour, new FixedColourRule(), locomotiveCost);
        }
        List<Route> connectionRoutes = new ArrayList<>();
        connectionRoutes.add(ferry);
        Connection conn = new Connection(a, b, connectionRoutes);
        ferry.setConnection(conn);
        routes.add(ferry);
    }

    /**
     * Recreates exactly all registered entities returning a mapping representation holding individual player instance states.
     *
     * @param playerNames String list carrying provided identities.
     * @return Generated active configured elements carrying individual colors assigned implicitly sequentially.
     */
    @Override
    protected ArrayList<Player> createPlayers(List<String> playerNames) {
        ArrayList<Player> players = new ArrayList<>();
        TrainColour[] colors = TrainColour.values();
        if (playerNames.size() > colors.length) {
            throw new IllegalArgumentException("Too many players");
        }
        for (int i = 0; i < playerNames.size(); i++) {
            players.add(new Player(playerNames.get(i), colors[i], TRAIN_PER_PLAYER));
        }

        return players;
    }

    /**
     * Constructs the end-game algorithms evaluated typically upon completion referencing specifics toward London variant map structure.
     *
     * @return An aggregated list returning the exact combination tracking bonus elements evaluated globally across final scores.
     */
    @Override
    protected List<EndGameBonusStrategy> createEndGameBonusStrategies() {
        List<EndGameBonusStrategy> endGameBonusStrategies = new ArrayList<>();
        endGameBonusStrategies.add(new LongestPathBonusStrategy());
        endGameBonusStrategies.add(new DestTicketBonusStrategy());
        return endGameBonusStrategies;
    }
}
