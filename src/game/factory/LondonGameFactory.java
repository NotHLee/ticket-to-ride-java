package factory;

import actions.DrawDestinationCardAction;
import actors.Player;
import board.BoardMap;
import board.BoardMapLoader;
import board.City;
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
import java.util.List;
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

    private static final String MAP_RESOURCE = "/maps/london.json";

    /**
     * Loads the London board map from its JSON resource. Route subtypes are
     * resolved via {@link BoardMapLoader}'s registry-based parser, so
     * adding a new route variant requires no edits here.
     *
     * @return The fully populated representation of the board map.
     */
    @Override
    protected BoardMap createBoardMap() {
        return new BoardMapLoader().load(MAP_RESOURCE);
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
