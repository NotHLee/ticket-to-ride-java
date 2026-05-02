package actors;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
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
    private Map<CardColour, List<TrainCarCard>> trainCarCards;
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
        List<TrainCarCard> trainList = trainCarCards.getOrDefault(card.getColour(),new ArrayList<>());
        trainList.add(card);
        trainCarCards.put(card.getColour(),trainList);
        notifyListeners();

    }


    public void usedTrainCar(int amount){
        this.trainCar-=amount;
    }

    public void removeTrainCarCard(TrainCarCard card){

        List<TrainCarCard> trainList = trainCarCards.getOrDefault(card.getColour(),new ArrayList<>());
        if (trainList.size()!=0){
            trainList.remove(card);

        }

        notifyListeners();

    }

    public List<TrainCarCard> removeTrainCarCardByColour(CardColour color, int amount){
        List<TrainCarCard> trainList = trainCarCards.getOrDefault(color,new ArrayList<>());
        List<TrainCarCard> removeList = new ArrayList<>();
        if (!trainList.isEmpty()){
            for (int i=0; i<amount;i++){
                removeList.add(trainList.removeFirst());
            }
        }
        if(trainList.isEmpty()){
            trainCarCards.remove(color);
        }




        return  removeList;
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

    public int getTrainCarCardByColour(TrainCarCard color){
        // not sure how are we going to store the train car cards for the player
        return 0;
    }

    public int getTrainCardRemaining(){
        return trainCar;
    }

}
