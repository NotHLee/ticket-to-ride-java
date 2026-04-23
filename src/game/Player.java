import java.util.ArrayList;
import java.util.List;
import Enum.TrainColour;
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
