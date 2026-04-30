package main;

import actors.Player;
import board.BoardMap;
import decks.DestinationTicketCardDeck;
import decks.FaceUpDisplay;
import decks.TrainCarDeck;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Game {
    private final ArrayList<Player> players;
    private final BoardMap maps;
    private final TrainCarDeck trainCarDeck;
    private final FaceUpDisplay faceUpDisplay;
    private final TurnManager turnManager;
    private final DestinationTicketCardDeck destTicketCardDeck;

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

    public BoardMap getMaps() {
        return maps;
    }

    public TrainCarDeck getTrainCarDeck() {
        return trainCarDeck;
    }

    public FaceUpDisplay getFaceUpDisplay() {
        return faceUpDisplay;
    }

    public TurnManager getTurnManager() {
        return turnManager;
    }

    public DestinationTicketCardDeck getDestTicketCardDeck() {
        return destTicketCardDeck;
    }

    public Player getCurrentPlayer() {
        return turnManager.getCurrentPlayer();
    }

    public List<Player> getPlayers() {
        return Collections.unmodifiableList(players);
    }
}
