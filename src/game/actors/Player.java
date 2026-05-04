package actors;

import java.util.*;

import board.City;
import board.Route;
import cards.DestinationTicketCard;
import cards.TrainCarCard;
import enums.CardColour;
import enums.TrainColour;

/**
 * A class that represent the player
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
     * constructor for player class
     * @param name name of the player
     * @param trainColor the colour of the players train
     * @param trainCar the number of train car the player have
     */
    public Player(String name, TrainColour trainColor, int trainCar){
        this.name = name;
        this.trainColour = trainColor;
        this.destinationTicketCards = new ArrayList<>();
        this.trainCarCards = new HashMap<>();
        this.claimedRoutes = new ArrayList<>();
        this.trainCar = trainCar;
    }

    /**
     * a method to add players listener
     * @param listener
     */
    public void addListener(PlayerListener listener){
        listeners.add(listener);
    }

    /**
     * a method to notify all the listener to update the ui
     */
    private void notifyListeners(){
        listeners.forEach(l -> l.onPlayerChange(this));
    }

    public void addScore(int score){
        this.score += score;
        notifyListeners();
    }

    /**
     * a method to add train car cards
     * @param card card that need to be added into players inventory
     */
    public void addTrainCarCard(TrainCarCard card){
        List<TrainCarCard> trainList = trainCarCards.getOrDefault(card.getColour(), new ArrayList<>());
        trainList.add(card);
        trainCarCards.put(card.getColour(), trainList);
        notifyListeners();
    }

    /**
     * a method to decrement players train car  amount as it has been used
     * @param amount the amount of train cars that has been used
     */
    public void usedTrainCar(int amount){
        if (amount <= 0) {
            return;
        }
        this.trainCar = Math.max(0, this.trainCar - amount);
        notifyListeners();
    }

    /**
     * a method to remove train car cards by colour
     * @param color colour that want to be removed
     * @param amount the amount of cards that want to be removed
     * @return a list of remove cards
     */
    public List<TrainCarCard> removeTrainCarCardByColour(CardColour color, int amount){
        List<TrainCarCard> trainList = trainCarCards.getOrDefault(color, new ArrayList<>());
        List<TrainCarCard> removeList = new ArrayList<>();
        int removeCount = Math.min(amount, trainList.size());
        for (int i = 0; i < removeCount; i++){
            removeList.add(trainList.removeFirst());
        }
        if (trainList.isEmpty()){
            trainCarCards.remove(color);
        }
        notifyListeners();
        return removeList;
    }

    /**
     * add destination card to players inventory
     * @param card destination ticket card
     */
    public void addDestinationCard(DestinationTicketCard card){

        destinationTicketCards.add(card);
        notifyListeners();
    }

    /**
     * add claim routes
     * @param route route that has been claimed by the player
     */
    public void addClaimRoute(Route route){
        claimedRoutes.add(route);
        notifyListeners();
    }

    public void setHasLongestPathBonus(){
        this.hasLongestPathBonus = true;
      
    }

    public boolean canReach(City start, City end){
        Set<City> visited = new HashSet<>();

        return findTargetCity(start,end,visited);
    }

    public void updateTicketCompleted(){
        this.completedTicketCount = 0;
        for (DestinationTicketCard ticket: destinationTicketCards){
            boolean completed = canReach(ticket.getCityOne(), ticket.getCityTwo());
            ticket.setCompleted(completed);
            if (completed) {
                this.completedTicketCount++;
            }
        }
        notifyListeners();
    }

    private boolean findTargetCity(City current, City target, Set<City> visited){

        if (current.equals(target)) return true;
        visited.add(current);
        // loop through all players claimed route
        for (Route r: claimedRoutes){
            City next = null;
            // check to see if the route contains the current city we on
            if (r.getCity1().equals(current)){
                next = r.getCity2();

            }else if (r.getCity2().equals(current)){
                next = r.getCity1();
            }
            // if next city is not null and has not been visited then we will do a recursive call until we found the
            // target city
            if (next != null && !visited.contains(next)){
                if(findTargetCity(next,target,visited)){
                    return true;
                }
            }
        }
        return false;
    }




    // getters
    public String getName(){
        return name;
    }

    public TrainColour getTrainColour(){
        return trainColour;
    }

    public int getTrainCar(){ return trainCar; }

    public ArrayList<DestinationTicketCard> getDestinationTicketCards(){
        return destinationTicketCards;
    }

    public Map<CardColour,List<TrainCarCard>> getTrainCarCards(){
        return trainCarCards;
    }

    public int getTrainCardCardsCount(){
        int totalCards = 0;
        for (List<TrainCarCard> cards : trainCarCards.values()){
            totalCards += cards.size();
        }
        return totalCards;
    }

    public ArrayList<Route> getClaimedRoutes(){
        return claimedRoutes;
    }

    public int getScore() { return score; }

    public boolean getHasLongestPathBonus() { return hasLongestPathBonus;}

    public int getCompletedTicketCount() {return this.completedTicketCount;}
}
