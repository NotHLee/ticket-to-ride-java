package actors;

import java.util.ArrayList;

import board.Route;
import cards.DestinationTicketCard;
import cards.TrainCarCard;
import enums.TrainColour;
public class Player {

    private String name;
    private TrainColour trainColour;
    private int trainCar;
    private ArrayList<TrainCarCard> trainCarCards;
    private ArrayList<DestinationTicketCard> destinationTicketCards;
    private ArrayList<Route> claimedRoute;
    private int score = 0;



    public Player(String name,TrainColour trainColor){
        this.name = name;
        this.trainColour = trainColor;
        this.destinationTicketCards = new ArrayList<>();
        this.trainCarCards = new ArrayList<>();
        this.claimedRoute = new ArrayList<>();
    }

    public void addScore(int score){
        this.score+= score;
    }

    public void addTrainCarCard(TrainCarCard card){
        trainCarCards.add(card);

    }

    public void removeTrainCarCard(TrainCarCard color, int amount){

    }

    public void addDestinationCard(DestinationTicketCard card){
        destinationTicketCards.add(card);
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
