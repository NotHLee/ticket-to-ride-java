package main;

import actors.Player;
import board.BoardMap;
import decks.DestinationTicketCardDeck;
import decks.DiscardPile;
import decks.FaceUpDisplay;
import decks.TrainCarCardDeck;
import scoring.EndGameBonusManager;
import scoring.EndGameBonusStrategy;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Game {
    private final ArrayList<Player> players;
    private final BoardMap maps;
    private final TrainCarCardDeck trainCarCardDeck;
    private final FaceUpDisplay faceUpDisplay;
    private final TurnManager turnManager;
    private final EndGameBonusManager endGameBonusManager;
    private final List<EndGameBonusStrategy> scoringStrategies;
    private final DestinationTicketCardDeck destTicketCardDeck;
    private final DiscardPile discardPile;

    private boolean finalRound = false;
    private boolean finalRoundNotified = false;
    private int finalTurns;
    private boolean gameEnd = false;

    public Game(BoardMap maps, ArrayList<Player> players,
                TrainCarCardDeck trainCarCardDeck,
                FaceUpDisplay faceUpDisplay,
                TurnManager turnManager,
                EndGameBonusManager endGameBonusManager,
                List<EndGameBonusStrategy> scoringStrategies,
                DiscardPile discardPile,
                DestinationTicketCardDeck destTicketCardDeck) {
        this.maps = maps;
        this.players = players;
        this.trainCarCardDeck = trainCarCardDeck;
        this.faceUpDisplay = faceUpDisplay;
        this.turnManager = turnManager;
        this.endGameBonusManager = endGameBonusManager;
        this.scoringStrategies = scoringStrategies;
        this.discardPile = discardPile;
        this.destTicketCardDeck = destTicketCardDeck;

    }

    public void nextTurn(){
        turnManager.nextTurn();
    }

    public boolean finalRound(){
        if (!finalRound())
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

    public EndGameBonusManager getScoreManager() {return endGameBonusManager;}

    public List<EndGameBonusStrategy> getScoringStrategies() {return scoringStrategies;}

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
