import actors.Player;
import cards.DestinationTicketCardDeck;
import decks.TrainCarDeck;
import board.BoardMap;

import java.util.ArrayList;

public class Game {
    private ArrayList<Player> players;
    private ArrayList<BoardMap> maps;
    TrainCarDeck trainCarDeck;
    DestinationTicketCardDeck destTicketCardDeck;

    public Game(ArrayList<BoardMap> maps, ArrayList<Player> players,
                TrainCarDeck trainCarDeck, DestinationTicketCardDeck
                        destTicketCardDeck) {
        this.maps = maps;
        this.players = players;
        this.trainCarDeck = trainCarDeck;
        this.destTicketCardDeck = destTicketCardDeck;
    }
    public Game(){

    }
    public void addBoardMap(BoardMap gameMap){
        maps.add(gameMap);

    }

    public void addPlayer(Player player){
        players.add(player);
    }

    protected void processPlayerTurn(Player player){
        // loop through all the actions the player can do
    }

    public void run() {
        if (players.isEmpty())
            throw new IllegalStateException();

        while(stillRunning()){
            for (Player player: players){
                processPlayerTurn(player);
            }
        }




    }

    private boolean stillRunning(){
        // check if player still have train car cards

        return true;
    }


}
