package actors;

import java.util.ArrayList;

import board.Route;
import cards.DestinationTicketCard;
import decks.TrainCarCard;
import enums.TrainColour;
public class Player {

    private String name;
    private TrainColour trainColour;
    private ArrayList<TrainCarCard> trainCarCards;
    private ArrayList<DestinationTicketCard> destinationTicketCards;
    private ArrayList<Route> claimedRoute;
    private int score = 0;



    public Player(String name,TrainColour trainColor){
        this.name = name;
        this.trainColour = trainColor;
    }

    public void addScore(int score){
        this.score+= score;
    }






}
