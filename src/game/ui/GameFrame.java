package ui;

import main.Game;
import main.GameController;

import javax.swing.*;
import java.awt.*;

public class GameFrame extends JFrame {
    private final BoardPanel boardPanel;
    private final PlayerPanel playerPanel;
    private final CardDisplayPanel cardDisplayPanel;
    private final HeaderPanel headerPanel;
    private final DeckDisplayPanel deckDisplayPanel;

    public GameFrame(Game game, GameController controller) {
        this.setTitle("Ticket to Ride - London");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLayout(new BorderLayout());

        boardPanel = new BoardPanel(game.getMaps());
        playerPanel = new PlayerPanel();
        cardDisplayPanel = new CardDisplayPanel();
        headerPanel = new HeaderPanel(controller::nextTurn);
        deckDisplayPanel = new DeckDisplayPanel(
                game.getFaceUpDisplay().getVisibleCards(),
                game.getTrainCarDeck().isEmpty(),
                controller::drawFaceUp,
                controller::drawFromDeck,
                controller::drawDestinationTickets
        );

        this.add(boardPanel, BorderLayout.CENTER);
        this.add(playerPanel, BorderLayout.WEST);
        this.add(cardDisplayPanel, BorderLayout.EAST);
        this.add(headerPanel, BorderLayout.NORTH);
        this.add(deckDisplayPanel, BorderLayout.SOUTH);

        this.pack();
        this.setLocationRelativeTo(null);
    }

    public BoardPanel getBoardPanel() {
        return boardPanel;
    }

    public PlayerPanel getPlayerPanel() {
        return playerPanel;
    }

    public CardDisplayPanel getCardDisplayPanel() {
        return cardDisplayPanel;
    }

    public HeaderPanel getHeaderPanel() {
        return headerPanel;
    }

    public DeckDisplayPanel getDeckDisplayPanel() {
        return deckDisplayPanel;
    }
}