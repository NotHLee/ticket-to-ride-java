package actors;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import board.City;
import board.Route;
import cards.DestinationTicketCard;
import cards.TrainCarCard;
import enums.CardColour;
import enums.TrainColour;

/**
 * Represents a player in the game. A player owns a hand of train car cards
 * (bucketed by colour for quick lookup), a list of destination tickets, and a
 * set of routes they have claimed on the board. The player also tracks their
 * remaining train car pieces, current score, and bonus state (longest path,
 * completed tickets).
 *
 * <p>State changes that are visible to the UI fire {@link PlayerListener}
 * notifications via {@link #notifyListeners()}.
 *
 * @author Lim Lay Ean
 */
public class Player {

    private final String name;
    private final TrainColour trainColour;
    private int trainCar;
    private final Map<CardColour, List<TrainCarCard>> trainCarCards;
    private final ArrayList<DestinationTicketCard> destinationTicketCards;
    private final ArrayList<Route> claimedRoutes;
    private int score = 0;
    private boolean hasLongestPathBonus = false;
    private int completedTicketCount = 0;

    private final ArrayList<PlayerListener> listeners = new ArrayList<>();

    /**
     * @param name name of the player
     * @param trainColor the colour of the player's train pieces
     * @param trainCar starting number of train car pieces
     */
    public Player(String name, TrainColour trainColor, int trainCar) {
        this.name = name;
        this.trainColour = trainColor;
        this.destinationTicketCards = new ArrayList<>();
        this.trainCarCards = new HashMap<>();
        this.claimedRoutes = new ArrayList<>();
        this.trainCar = trainCar;
    }

    /**
     * Registers a listener to be notified when this player's state changes.
     *
     * @param listener listener to register
     */
    public void addListener(PlayerListener listener) {
        listeners.add(listener);
    }

    /**
     * Notifies all registered listeners that this player's state has changed.
     */
    private void notifyListeners() {
        listeners.forEach(l -> l.onPlayerChange(this));
    }

    /**
     * Adds points to the player's score.
     *
     * @param score points to add
     */
    public void addScore(int score) {
        this.score += score;
        notifyListeners();
    }

    /**
     * Adds a train car card to the player's hand, bucketed by its colour.
     *
     * @param card card to add to the player's inventory
     */
    public void addTrainCarCard(TrainCarCard card) {
        List<TrainCarCard> trainList = trainCarCards.getOrDefault(card.getColour(), new ArrayList<>());
        trainList.add(card);
        trainCarCards.put(card.getColour(), trainList);
        notifyListeners();
    }

    /**
     * Decrements the player's remaining train car pieces by the given amount.
     *
     * @param amount number of train car pieces consumed
     */
    public void usedTrainCar(int amount) {
        this.trainCar -= amount;
        notifyListeners();
    }

    /**
     * Removes up to {@code amount} train car cards of the given colour from the
     * player's hand. The colour bucket is deleted from the map once empty.
     *
     * @param color colour of cards to remove
     * @param amount number of cards to remove
     * @return the cards that were removed (caller is responsible for disposing
     *     of them, typically into the discard pile)
     */
    public List<TrainCarCard> removeTrainCarCardByColour(CardColour color, int amount) {
        List<TrainCarCard> trainList = trainCarCards.getOrDefault(color, new ArrayList<>());
        List<TrainCarCard> removeList = new ArrayList<>();
        if (!trainList.isEmpty()) {
            for (int i = 0; i < amount; i++) {
                removeList.add(trainList.removeFirst());
            }
        }
        if (trainList.isEmpty()) {
            trainCarCards.remove(color);
        }
        notifyListeners();
        return removeList;
    }

    /**
     * Adds a destination ticket card to the player's inventory.
     *
     * @param card destination ticket card to add
     */
    public void addDestinationCard(DestinationTicketCard card) {
        destinationTicketCards.add(card);
        notifyListeners();
    }

    /**
     * Records a route as claimed by this player. Used by the routing graph
     * when checking destination ticket completion.
     *
     * @param route route just claimed by the player
     */
    public void addClaimRoute(Route route) {
        claimedRoutes.add(route);
    }

    /**
     * Marks this player as the holder of the longest-path bonus.
     */
    public void setHasLongestPathBonus() {
        this.hasLongestPathBonus = true;
    }

    /**
     * Returns whether the player has a connected path between the two cities
     * using only routes they have claimed.
     *
     * @param start starting city
     * @param end destination city
     * @return {@code true} if the player's claimed routes form a path from
     *     {@code start} to {@code end}
     */
    public boolean canReach(City start, City end) {
        Set<City> visited = new HashSet<>();
        return findTargetCity(start, end, visited);
    }

    /**
     * Re-evaluates every destination ticket the player holds, marking each as
     * completed or not based on the player's currently claimed routes, and
     * updates {@code completedTicketCount} accordingly.
     */
    public void updateTicketCompleted() {

        for (DestinationTicketCard ticket : destinationTicketCards) {
            boolean completed = canReach(ticket.getCityOne(), ticket.getCityTwo());
            ticket.setCompleted(completed);
            if (completed) {
                this.completedTicketCount++;
            }
        }
        notifyListeners();
    }

    /**
     * Recursive DFS over the player's claimed routes to determine whether
     * {@code target} is reachable from {@code current}. Each claimed route is
     * treated as an undirected edge between its two cities.
     *
     * @param current city the search is currently at
     * @param target city we are trying to reach
     * @param visited cities already explored on this search (mutated)
     * @return {@code true} if a path exists from {@code current} to
     *     {@code target} using only this player's claimed routes
     */
    private boolean findTargetCity(City current, City target, Set<City> visited) {
        if (current.equals(target)) {
            return true;
        }
        visited.add(current);
        for (Route r : claimedRoutes) {
            City next = null;
            if (r.getCity1().equals(current)) {
                next = r.getCity2();
            } else if (r.getCity2().equals(current)) {
                next = r.getCity1();
            }
            if (next != null && !visited.contains(next)) {
                if (findTargetCity(next, target, visited)) {
                    return true;
                }
            }
        }
        return false;
    }

    // getters

    /**
     * @return the player's name
     */
    public String getName() {
        return name;
    }

    /**
     * @return the colour of the player's train pieces
     */
    public TrainColour getTrainColour() {
        return trainColour;
    }

    /**
     * @return the number of train car pieces the player has left
     */
    public int getTrainCar() {
        return trainCar;
    }

    /**
     * @return the player's destination ticket cards
     */
    public ArrayList<DestinationTicketCard> getDestinationTicketCards() {
        return destinationTicketCards;
    }

    /**
     * @return the player's train car cards, bucketed by colour
     */
    public Map<CardColour, List<TrainCarCard>> getTrainCarCards() {
        return trainCarCards;
    }

    /**
     * @return the total number of train car cards in the player's hand
     */
    public int getTrainCarCardsCount() {
        int totalCards = 0;
        for (List<TrainCarCard> cards : trainCarCards.values()) {
            totalCards += cards.size();
        }
        return totalCards;
    }

    /**
     * @return the routes the player has claimed
     */
    public ArrayList<Route> getClaimedRoutes() {
        return claimedRoutes;
    }

    /**
     * @return the player's current score
     */
    public int getScore() {
        return score;
    }

    /**
     * @return {@code true} if the player holds the longest-path bonus
     */
    public boolean getHasLongestPathBonus() {
        return hasLongestPathBonus;
    }

    /**
     * @return the number of destination tickets the player has completed
     */
    public int getCompletedTicketCount() {
        return this.completedTicketCount;
    }
}