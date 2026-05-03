package ui;

import actions.ClaimRouteAction;
import actions.DrawDestinationCardAction;
import actions.DrawFaceUpCardAction;
import actions.DrawFromDeckAction;
import enums.CardColour;
import main.Game;
import main.GameController;

import javax.swing.*;
import java.awt.*;
import java.util.Map;

public class GameFrame extends JFrame {
    private final BoardPanel boardPanel;
    private final PlayerPanel playerPanel;
    private final PlayerHandDisplayPanel playerHandDisplayPanel;
    private final HeaderPanel headerPanel;
    private final DeckDisplayPanel deckDisplayPanel;

    public GameFrame(Game game, GameController controller) {
        this.setTitle("Ticket to Ride - London");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLayout(new BorderLayout());


        boardPanel = new BoardPanel(game.getMaps(), (route) -> {
            // Player clicked a route
            SwingRouteChoiceHandler routeHandler = new SwingRouteChoiceHandler();
            Map<CardColour, Integer> cards = routeHandler.chooseCardsToSpend(
                    game.getCurrentPlayer()
            );

            // Player cancelled
            if (cards == null) return;
            System.out.println("erm suppose im clicking u");


            controller.execute(new ClaimRouteAction(game.getMaps(),route,cards,game.getTrainCarCardCoordinator().getDiscardPile(), 2,game.getPlayers().size()));
        });

        playerHandDisplayPanel = new PlayerHandDisplayPanel(  ()-> controller.execute(new DrawDestinationCardAction(game.getDestTicketCardDeck(),new SwingChoiceHandler(),3,1,3,2)));

        playerPanel = new PlayerPanel(game.getPlayers());

        headerPanel = new HeaderPanel();
        deckDisplayPanel = new DeckDisplayPanel(
                game.getTrainCarCardCoordinator().getFaceUpDisplay(),
                game.getTrainCarCardCoordinator().getTrainCarCarDeck(),
                (cardIndex) -> controller.execute(new DrawFaceUpCardAction(game.getTrainCarCardCoordinator().getFaceUpDisplay(), cardIndex)),
                () -> controller.execute(new DrawFromDeckAction(game.getTrainCarCardCoordinator().getTrainCarCarDeck(), 1))
            );

        this.add(boardPanel, BorderLayout.CENTER);
        this.add(playerPanel, BorderLayout.WEST);
        this.add(playerHandDisplayPanel, BorderLayout.EAST);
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

    public PlayerHandDisplayPanel getPlayerHandDisplayPanel() {
        return playerHandDisplayPanel;
    }

    public HeaderPanel getHeaderPanel() {
        return headerPanel;
    }

    public DeckDisplayPanel getDeckDisplayPanel() {
        return deckDisplayPanel;
    }
}