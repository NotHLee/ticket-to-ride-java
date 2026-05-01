package actors;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import board.Route;
import cards.DestinationTicketCard;
import cards.TrainCarCard;
import enums.CardColour;
import enums.TrainColour;
import interfaces.listeners.PlayerListener;

public class Player {

    private String name;
    private TrainColour trainColour;
    private int trainCar;
    private Map<CardColour, Integer> trainCarCards;
    private ArrayList<DestinationTicketCard> destinationTicketCards;
    private ArrayList<Route> claimedRoute;
    private int score = 0;

    private ArrayList<PlayerListener> listeners = new ArrayList<>();

    public Player(String name, TrainColour trainColor, int trainCar){
        this.name = name;
        this.trainColour = trainColor;
        this.destinationTicketCards = new ArrayList<>();
        this.trainCarCards = new HashMap<>();
        this.claimedRoute = new ArrayList<>();
        this.trainCar = trainCar;
    }

    public String getName() {
        return name;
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

    public Map<CardColour,Integer> getTrainCarCards(){
        return trainCarCards;
    }

    public void removeTrainCarCard(TrainCarCard color, int amount){


        notifyListeners();

    }

    public void addDestinationCard(DestinationTicketCard card){

        destinationTicketCards.add(card);
        notifyListeners();
    }

    public void addClaimRoute(Route route){
        claimedRoute.add(route);
    }

    public ArrayList<Route> getClaimedRoutes(){
        return claimedRoute;
    }

    public ArrayList<DestinationTicketCard> getDestinationTicketCards(){
        return destinationTicketCards;
    }

    public int getScore() {
        return score;

    }

    public int getTrainCarCardByColour(TrainCarCard color){
        // not sure how are we going to store the train car cards for the player
        return 0;
    }




    public int getTrainCardRemaining(){
        return trainCar;
    }










}
