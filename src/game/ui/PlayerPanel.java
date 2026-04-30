package ui;

import actors.Player;

import javax.swing.*;
import java.awt.*;
import java.util.List;


public class PlayerPanel extends JPanel {

    private List<Player> players;

    public PlayerPanel(List<Player> players){

        this.players = players;

        this.setPreferredSize(new Dimension(270,100));
        this.setBackground(new Color(180, 151, 78));

    }

    @Override
    protected void paintComponent(Graphics g){
        super.paintComponent(g);

        int boxWidth = 250;
        int boxHeight = 75;

        int x = (getWidth() - boxWidth)/2;
        int y = 10;

        for (Player p : players) {

            // draw rectangle
            g.setColor(new Color(255, 248, 220));
            g.fillRoundRect(x, y, boxWidth, boxHeight, 8, 8);

            g.setColor(Color.BLACK);
            g.drawRoundRect(x, y, boxWidth, boxHeight, 8, 8);

            // text in box
            g.setFont(new Font("Arial", Font.BOLD, 30));
            g.drawString(p.getName(), x + 10, y + 10);

//            g.setFont(new Font("Arial", Font.BOLD, 30));
//            g.drawString(p.get, x + 10, y + 10);

            // move down for next player's box
            y += (boxHeight + 10);
        }
    }
}
