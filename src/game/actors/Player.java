package actors;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import board.Route;
import cards.DestinationTicketCard;
import cards.TrainCarCard;
import enums.CardColour;
import enums.RouteColour;
import enums.TrainColour;
import interfaces.listeners.PlayerListener;

public class Player {

    private String name;
    private TrainColour trainColour;
    private int trainCar;
    private Map<RouteColour, Integer> trainCarCards;
    private ArrayList<DestinationTicketCard> destinationTicketCards;
    private ArrayList<Route> claimedRoutes;
    private int score = 0;

    private ArrayList<PlayerListener> listeners = new ArrayList<>();

    public Player(String name, TrainColour trainColor, int trainCar){
        this.name = name;
        this.trainColour = trainColor;
        this.destinationTicketCards = new ArrayList<>();
        this.trainCarCards = new HashMap<>();
        this.claimedRoutes = new ArrayList<>();
        this.trainCar = trainCar;
    }

    public void addListener(PlayerListener listener){
        listeners.add(listener);
    }

    private void notifyListeners(){

        listeners.forEach(l -> l.onPlayerChange(this));
    }

    public void addScore(int score){
        this.score+= score;
    }

    public void addTrainCarCard(TrainCarCard card){
        int amount = trainCarCards.getOrDefault(card.getColour(),0);

        trainCarCards.put(card.getColour(),amount+1);
        notifyListeners();

    }


    public void usedTrainCar(int amount){
        this.trainCar-=amount;
    }

    public void removeTrainCarCard(RouteColour color, int amount){

        int current = trainCarCards.getOrDefault(color,0);
        int remaining = current - amount;
        if (remaining <= 0){
            trainCarCards.remove(color);
        }else{
            trainCarCards.put(color,remaining);
        }
        notifyListeners();

    }

    public void addDestinationCard(DestinationTicketCard card){

        destinationTicketCards.add(card);
        notifyListeners();
    }

    public void addClaimRoute(Route route){
        claimedRoutes.add(route);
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

    public Map<RouteColour,Integer> getTrainCarCards(){
        return trainCarCards;
    }

    public int getTrainCardCardsCount(){
        int totalCards = 0;
        for (int count : trainCarCards.values()){
            totalCards += count;
        }
        return totalCards;
    }

    public ArrayList<Route> getClaimedRoutes(){
        return claimedRoutes;
    }

    public int getScore() { return score; }

    public int getTrainCarCardByColour(TrainCarCard color){
        // not sure how are we going to store the train car cards for the player
        return 0;
    }

    public int getTrainCardRemaining(){
        return trainCar;
    }

}
