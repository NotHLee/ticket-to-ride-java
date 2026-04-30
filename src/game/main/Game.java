package main;

import actors.Player;
import decks.DestinationTicketCardDeck;
import decks.FaceUpDisplay;
import decks.TrainCarDeck;
import board.BoardMap;

import java.util.ArrayList;

public class Game {
    private ArrayList<Player> players;
    private BoardMap maps;
    private TrainCarDeck trainCarDeck;
    private FaceUpDisplay faceUpDisplay;
    private TurnManager turnManager;
    DestinationTicketCardDeck destTicketCardDeck;

    public Game(BoardMap maps, ArrayList<Player> players,
                TrainCarDeck trainCarDeck,
                FaceUpDisplay faceUpDisplay,
                TurnManager turnManager,
                DestinationTicketCardDeck destTicketCardDeck) {
        this.maps = maps;
        this.players = players;
        this.trainCarDeck = trainCarDeck;
        this.faceUpDisplay = faceUpDisplay;
        this.turnManager = turnManager;
        this.destTicketCardDeck = destTicketCardDeck;
    }
    public Game(){

    }

    public void addPlayer(Player player){
        players.add(player);
    }

    public BoardMap getMaps() {
        return maps;
    }

    public TrainCarDeck getTrainCarDeck() {
        return this.trainCarDeck;
    }

    public FaceUpDisplay getFaceUpDisplay() {
        return this.faceUpDisplay;
    }

    public TurnManager getTurnManager() {
        return turnManager;
    }

    protected void processPlayerTurn(Player player){
        // notify the ui to update to current player's turn
        // ui to notify is: HeaderPanel, CardHandPanel, DestinationHandPanel, PlayerPanel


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

    public Player getCurrentPlayer(){
       return players.get(0);
    }

    public DestinationTicketCardDeck getDestTicketCardDeck() {
        return destTicketCardDeck;
    }

    private boolean stillRunning(){
        // check if player still have train car cards
        for (Player player: players){
            if (player.getTrainCardRemaining()<3){
                return false;
            }
        }

        return true;
    }


}
