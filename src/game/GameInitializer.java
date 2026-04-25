import actors.Player;
import board.BoardMap;
import cards.DestinationTicketCardDeck;
import decks.TrainCarDeck;
import enums.TrainColour;
import interfaces.BoardMapFactory;

import java.util.ArrayList;

public class GameInitializer {

    private final BoardMapFactory boardMapFactory;

    public GameInitializer(BoardMapFactory map, BoardMapFactory boardMapFactory){
        this.boardMapFactory = boardMapFactory;

        // train card deck
        // destination ticket card deck




;



    }

    public  Game createGame(ArrayList<String> playerNames){
        // DestinationTicketCardDeck
        BoardMap boardMap = boardMapFactory.createBoardMap();
        ArrayList<Player> players = createPlayers(playerNames);
        return new Game(boardMap,players,new TrainCarDeck(),new DestinationTicketCardDeck());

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
