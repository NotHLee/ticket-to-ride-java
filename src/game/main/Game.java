package main;

import actors.Player;
import board.BoardMap;
import decks.DestinationTicketCardDeck;
import decks.DiscardPile;
import decks.FaceUpDisplay;
import decks.TrainCarCardDeck;
import scoring.ScoreManager;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Game {
    private final ArrayList<Player> players;
    private final BoardMap maps;
    private final TrainCarCardDeck trainCarCardDeck;
    private final FaceUpDisplay faceUpDisplay;
    private final TurnManager turnManager;
    private final ScoreManager scoreManager;
    private final DestinationTicketCardDeck destTicketCardDeck;
    private final DiscardPile discardPile;

    public Game(BoardMap maps, ArrayList<Player> players,
                TrainCarCardDeck trainCarCardDeck,
                FaceUpDisplay faceUpDisplay,
                TurnManager turnManager,
                ScoreManager scoreManager,
                DiscardPile discardPile,
                DestinationTicketCardDeck destTicketCardDeck) {
        this.maps = maps;
        this.players = players;
        this.trainCarCardDeck = trainCarCardDeck;
        this.faceUpDisplay = faceUpDisplay;
        this.turnManager = turnManager;
        this.scoreManager = scoreManager;
        this.discardPile = discardPile;
        this.destTicketCardDeck = destTicketCardDeck;
    }

    public DiscardPile getDiscardPile(){
        return discardPile;
    }

    public BoardMap getMaps() {
        return maps;
    }

    public TrainCarCardDeck getTrainCarDeck() {
        return trainCarCardDeck;
    }

    public FaceUpDisplay getFaceUpDisplay() {
        return faceUpDisplay;
    }

    public TurnManager getTurnManager() {
        return turnManager;
    }

    public ScoreManager getScoreManager() {return scoreManager;}

    public DestinationTicketCardDeck getDestTicketCardDeck() {
        return destTicketCardDeck;
    }

    public Player getCurrentPlayer() {
        return turnManager.getCurrentPlayer();
    }

    public List<Player> getPlayers() {
        return Collections.unmodifiableList(players);
    }

    public int getPlayerCount(){
        return players.size();
    }
}
