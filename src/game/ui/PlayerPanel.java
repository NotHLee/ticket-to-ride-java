package ui;

import actors.Player;
import listeners.PlayerListener;
import listeners.TurnListener;

import javax.swing.*;
import java.awt.*;
import java.util.List;


public class PlayerPanel extends JPanel implements PlayerListener, TurnListener {

    private final List<Player> players;
    private Player currentPlayer;

    public PlayerPanel(List<Player> players) {

        this.players = players;

        this.setPreferredSize(new Dimension(270,100));
        this.setBackground(new Color(180, 151, 78));

    }

    public void setCurrentPlayer(Player currentPlayer) {
        this.currentPlayer = currentPlayer;
        repaint();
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
            g.setColor(p.getTrainColour().getColor());
            g.fillRoundRect(x, y, boxWidth, boxHeight, 8, 8);

            // border
            if (p.equals(currentPlayer)) {
                g.setColor(Color.WHITE);
                g.drawRoundRect(x - 2, y - 2, boxWidth + 4, boxHeight + 4, 12, 12);
            }

            g.setColor(Color.BLACK);
            g.drawRoundRect(x, y, boxWidth, boxHeight, 8, 8);

            // text in box
            // name
            g.setFont(new Font("Arial", Font.BOLD, 12));
            g.drawString(p.getName(), x + 10, y + 20);

            // info
            g.setFont(new Font("Arial", Font.PLAIN, 10));

            int infoY = y + 45;

            // train car count
            g.drawString("Train Cars: " + String.valueOf(p.getTrainCar()), x + 10, infoY);
            // train car card count
            g.drawString("Train Cards: " + String.valueOf(p.getTrainCardCardsCount()), x + 80, infoY);
            // destination ticket card count
            g.drawString("Destination Cards: " + String.valueOf(p.getDestinationTicketCards().size()), x + 150, infoY);
            // score
            g.drawString("Score: " + String.valueOf(p.getScore()), x + 10, infoY + 15);

            // move down for next player's box
            y += (boxHeight + 10);
        }
    }


    @Override
    public void onPlayerChange(Player player) {
        repaint();
    }

    @Override
    public void onTurnChange(Player currentPlayer) {
        setCurrentPlayer(currentPlayer);
    }
}
