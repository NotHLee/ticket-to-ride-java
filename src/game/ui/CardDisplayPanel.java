package ui;

import actors.Player;
import actors.PlayerHandListener;
import main.TurnManager;
import main.TurnManagerListener;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

public class CardDisplayPanel extends JPanel implements TurnManagerListener, PlayerHandListener {

    private DestinationHandPanel destinationHandPanel;
    private CardHandPanel cardHandPanel;
    private TurnManager turnManager;
    private Player player;

    public CardDisplayPanel(TurnManager turnManager){
        this.setPreferredSize(new Dimension(300,700));
        this.setBackground(new Color(239, 239, 239));
        JLabel label = new JLabel("Player Card information");

        this.turnManager = turnManager;
        this.player = turnManager.getCurrentPlayer();
        player.addListener(this);
        turnManager.addListener(this);
        destinationHandPanel = new DestinationHandPanel();
        cardHandPanel = new CardHandPanel();
        cardHandPanel.setPlayer(turnManager.getCurrentPlayer());
        cardHandPanel.updateCards();
        destinationHandPanel.setPlayer(turnManager.getCurrentPlayer());

        JButton btn = new JButton("debug");
        btn.setPreferredSize(new Dimension(50,50));
        btn.setVisible(true);
        btn.addActionListener(e -> {
            turnManager.nextTurn();
        });

        this.add(btn);
        this.add(label);
        this.add(cardHandPanel);
        this.add(destinationHandPanel);
    }

    @Override
    public void onTurnChange(Player currentPlayer) {
        destinationHandPanel.setPlayer(currentPlayer);
        cardHandPanel.setPlayer(currentPlayer);
    }

    @Override
    public void onHandChanged() {
        destinationHandPanel.setPlayer(player);
        cardHandPanel.setPlayer(player);



    }
}
