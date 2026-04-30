package ui;

import actors.Player;
import board.City;
import cards.DestinationTicketCard;
import cards.TrainCarCard;
import enums.TrainColour;
import main.Game;
import main.GameController;

import javax.swing.*;
import java.awt.*;

public class GameFrame extends JFrame {
    private Game game;
    private BoardPanel boardPanel;
    
    public GameFrame(Game game){
        this.game = game;

        this.setTitle("Ticket to Ride -London");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLayout(new BorderLayout());

        //For now just the board
        boardPanel = new BoardPanel(game.getMaps());
        PlayerPanel playerPanel = new PlayerPanel();
        //Player l = new Player("ur mom", TrainColour.RED);
//        l.addDestinationCard(new DestinationTicketCard(new City(2,3," kl"),new City(2,3,"jb"),45));
        Player l = game.getCurrentPlayer();

        l.addTrainCarCard(new TrainCarCard(Color.lightGray));
        l.addTrainCarCard(new TrainCarCard(Color.blue));
        l.addTrainCarCard(new TrainCarCard(Color.green));
        l.addTrainCarCard(new TrainCarCard(Color.yellow));
        l.addTrainCarCard(new TrainCarCard(Color.orange));
        l.addTrainCarCard(new TrainCarCard(Color.pink));
        l.addTrainCarCard(new TrainCarCard(Color.BLACK));
        GameController controller = new GameController(game,new SwingChoiceHandler() );

        CardDisplayPanel cardPanel = new CardDisplayPanel(l);
        HeaderPanel header = new HeaderPanel();
        DeckDisplayPanel deckDisplay = new DeckDisplayPanel(game.getTrainCarDeck(), game.getFaceUpDisplay(),controller);
        this.add(boardPanel,BorderLayout.CENTER);
        this.add(playerPanel,BorderLayout.WEST);
        this.add(cardPanel,BorderLayout.EAST);
        this.add(header,BorderLayout.NORTH);
        this.add(deckDisplay,BorderLayout.SOUTH);

        this.pack();
        this.setLocationRelativeTo(null);
        this.setVisible(true);
        
    }
    
}
