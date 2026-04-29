package ui;

import main.Game;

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
        CardDisplayPanel cardPanel = new CardDisplayPanel();
        HeaderPanel header = new HeaderPanel();
        DeckDisplayPanel deckDisplay = new DeckDisplayPanel(game.getTrainCarDeck(), game.getFaceUpDisplay());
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
