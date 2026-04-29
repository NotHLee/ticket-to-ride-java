package main;

import actors.Player;
import board.BoardMap;
import decks.DestinationTicketCardDeck;
import decks.FaceUpDisplay;
import decks.TrainCarDeck;
import enums.TrainColour;
import interfaces.BoardMapFactory;
import interfaces.DestinationDeckFactory;
import interfaces.TrainCarDeckFactory;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

public class GameInitializer {

    private final BoardMapFactory boardMapFactory;
    private final DestinationDeckFactory destinationDeckFactory;
    private final TrainCarDeckFactory trainCarDeckFactory;

    public GameInitializer(BoardMapFactory map, DestinationDeckFactory destinationDeckFactory, TrainCarDeckFactory trainCarDeckFactory){
        this.boardMapFactory = map;
        this.destinationDeckFactory = destinationDeckFactory;
        this.trainCarDeckFactory = trainCarDeckFactory;
    }

    public Game createGame(ArrayList<String> playerNames){
        // DestinationTicketCardDeck
        BoardMap boardMap = boardMapFactory.createBoardMap();
        // train card decks
        TrainCarDeck trainCarDeck = trainCarDeckFactory.createDeck();
        FaceUpDisplay faceUpDisplay = new FaceUpDisplay(trainCarDeck);

        // destination ticket card deck
        DestinationTicketCardDeck destDeck = destinationDeckFactory.createDeck(boardMap);

        ArrayList<Player> players = createPlayers(playerNames);
        // create an action object? new DrawAction

        // give player 2 train car card
        // give player 2 destination card
        // for loop all the player

        return new Game(
                boardMap,
                players,
                trainCarDeck,
                faceUpDisplay,
                destDeck
        );
    }

    private ArrayList<Player> createPlayers(ArrayList<String> playerNames){
        ArrayList<Player> players = new ArrayList<>();
        TrainColour[] colors = TrainColour.values();
        if (playerNames.size()>colors.length){
            throw new IllegalArgumentException("Too many players");
        }
        for (int i = 0; i<playerNames.size();i++){
            players.add(new Player(playerNames.get(i),colors[i] ));
        }
        return players;
    }


}
