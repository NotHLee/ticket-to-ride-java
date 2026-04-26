import ui.BoardPanel;

import javax.swing.*;
import java.awt.*;

public class GameFrame extends JFrame {
    private Game game;
    private BoardPanel boardPanel;
    
    public GameFrame(Game game){
        this.game = game;

        setTitle("Ticket to Ride -London");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        //For now just the board

        boardPanel = new BoardPanel(game.getMaps());
        add(boardPanel,BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
        setVisible(true);
        
    }
    
}
