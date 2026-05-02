package ui;

import actions.ClaimRouteAction;
import actions.DrawDestinationCardAction;
import actions.DrawFaceUpCardAction;
import actions.DrawFromDeckAction;
import cards.TrainCarCard;
import enums.CardColour;
import main.Game;
import main.GameController;
import scoring.ScoreManager;

import javax.swing.*;
import java.awt.*;
import java.util.Map;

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


        boardPanel = new BoardPanel(game.getMaps(), (route) -> {
            // Player clicked a route
            SwingRouteChoiceHandler routeHandler = new SwingRouteChoiceHandler();
            Map<CardColour, Integer> cards = routeHandler.chooseCardsToSpend(
                    game.getCurrentPlayer(), route
            );

            // Player cancelled
            if (cards == null) return;
            System.out.println("erm suppose im clicking u");


            controller.execute(new ClaimRouteAction(game.getMaps(),route,cards,game.getDiscardPile(),new ScoreManager(),2,game.getPlayerCount()));
        });

        cardDisplayPanel = new CardDisplayPanel(  ()-> controller.execute(new DrawDestinationCardAction(game.getDestTicketCardDeck(),new SwingChoiceHandler(),3,1,3,2)));

        playerPanel = new PlayerPanel(game.getPlayers());

        headerPanel = new HeaderPanel();
        deckDisplayPanel = new DeckDisplayPanel(
                game.getFaceUpDisplay(),
                game.getTrainCarDeck(),
                (cardIndex) -> controller.execute(new DrawFaceUpCardAction(game.getFaceUpDisplay(),cardIndex)),
                () -> controller.execute(new DrawFromDeckAction(game.getTrainCarDeck(), 1))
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