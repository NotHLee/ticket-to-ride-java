package ui;

import factory.GameFactory;
import factory.LondonGameFactory;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.GridBagLayout;
import java.util.ArrayList;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;

/**
 * Represents the initial startup window where the user begins the game.
 *
 * <p>Transitions into the main {@link GameFrame} upon pressing the start button.
 *
 * @author Lim Lay Ean
 */
public class StartFrame extends JFrame {

    /**
     * Constructs the start view containing a "Start Game" trigger.
     *
     * @param playerName A sequence of names correlating to the target players.
     */
    public StartFrame(ArrayList<String> playerName) {

        setTitle("Ticket To Ride");
        setSize(1100, 800);
        setLayout(new BorderLayout());
        setBackground(new Color(223, 214, 192));
        JButton startButton = new JButton("Start Game");
        startButton.setFocusable(false);

        JPanel centerPanel = new JPanel(new GridBagLayout());
        centerPanel.add(startButton);

        add(centerPanel, BorderLayout.CENTER);
        startButton.addActionListener(e -> {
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
