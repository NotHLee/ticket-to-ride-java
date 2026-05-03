package ui;

import factory.GameFactory;
import factory.LondonGameFactory;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

/**
 * A class that represent the start game frame
 * @author Lim Lay Ean
 */
public class StartFrame extends JFrame {
    /**
     * a constructor for start frame
     * @param playerName a list of player name
     */
    public StartFrame(ArrayList<String> playerName){

        setTitle("Ticket To Ride");
        setSize(1100, 800);
        setLayout(new BorderLayout());
        setBackground(new Color(223, 214, 192));
        JButton startButton = new JButton("Start Game");
        startButton.setFocusable(false);

        JPanel centerPanel = new JPanel(new GridBagLayout());
        centerPanel.add(startButton);


        add(centerPanel, BorderLayout.CENTER);
        startButton.addActionListener(e->{
            GameFactory factory = new LondonGameFactory(playerName);
            GameFrame frame = factory.createApp();

            frame.setVisible(true);
            this.setVisible(false);
            this.dispose();


        });



        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

    }
}
