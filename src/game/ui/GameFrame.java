package ui;

import actions.ClaimRouteAction;
import actions.DrawDestinationCardAction;
import actions.DrawFaceUpCardAction;
import actions.DrawFromDeckAction;
import enums.CardColour;
import game.Game;
import game.GameController;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.GraphicsEnvironment;
import java.awt.Rectangle;
import java.util.Map;
import javax.swing.JFrame;

/**
 * Represents the main graphical user interface framework for the game.
 *
 * @author Lim Lay Ean
 */
public class GameFrame extends JFrame {
    private final BoardPanel boardPanel;
    private final PlayerPanel playerPanel;
    private final PlayerHandDisplayPanel playerHandDisplayPanel;
    private final HeaderPanel headerPanel;
    private final DeckDisplayPanel deckDisplayPanel;

    /**
     * Constructs a GameFrame for displaying the Ticket to Ride game.
     *
     * @param game       the current game state
     * @param controller the game controller to handle actions
     */
    public GameFrame(Game game, GameController controller) {
        this.setTitle("Ticket to Ride - London");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLayout(new BorderLayout());

        boardPanel = new BoardPanel(game.getMaps(), (route) -> {
            // Player clicked a route
            SwingRouteChoiceHandler routeHandler = new SwingRouteChoiceHandler();
            Map<CardColour, Integer> cards = routeHandler.chooseCardsToSpend(
                    controller.getCurrentPlayer()
            );

            // Player cancelled
            if (cards == null) {
                return;
            }

            controller.execute(new ClaimRouteAction(game.getMaps(), route, cards, game.getTrainCarCardCoordinator(), 2, game.getPlayers().size()));
        });

        playerHandDisplayPanel = new PlayerHandDisplayPanel(() -> controller.execute(new DrawDestinationCardAction(game.getDestTicketCardDeck(), new TicketChoiceHandler(), 3, 1, 3, 2)));

        playerPanel = new PlayerPanel(game.getPlayers());

        headerPanel = new HeaderPanel();
        headerPanel.getViewLogButton().addActionListener(
                e -> ActionLogDialog.show(this, game.getActionLog()));
        deckDisplayPanel = new DeckDisplayPanel(
                game.getTrainCarCardCoordinator().getFaceUpDisplay(),
                game.getTrainCarCardCoordinator().getTrainCarCarDeck(),
                (cardIndex) -> controller.execute(new DrawFaceUpCardAction(game.getTrainCarCardCoordinator(), cardIndex, 1, 2)),
                () -> controller.execute(new DrawFromDeckAction(game.getTrainCarCardCoordinator(), 1))
        );

        this.add(boardPanel, BorderLayout.CENTER);
        this.add(playerPanel, BorderLayout.WEST);
        this.add(playerHandDisplayPanel, BorderLayout.EAST);
        this.add(headerPanel, BorderLayout.NORTH);
        this.add(deckDisplayPanel, BorderLayout.SOUTH);

        this.pack();
        // Give the window a sensible size that fits the usable screen
        Rectangle screen = GraphicsEnvironment.getLocalGraphicsEnvironment()
                .getMaximumWindowBounds();
        Dimension packed = this.getSize();
        this.setSize(Math.min(packed.width, screen.width),
                Math.min(packed.height, screen.height));
        this.setLocationRelativeTo(null);
        // Then open maximised so the board fills the whole screen on launch.
        // The board panel re-fits its contents to whatever size it has, so the
        // entire map stays visible at any resolution.
        this.setExtendedState(JFrame.MAXIMIZED_BOTH);
    }

    /**
     * Gets the board panel.
     *
     * @return the board panel component
     */
    public BoardPanel getBoardPanel() {
        return boardPanel;
    }

    /**
     * Gets the player panel.
     *
     * @return the player panel component
     */
    public PlayerPanel getPlayerPanel() {
        return playerPanel;
    }

    /**
     * Gets the player hand display panel.
     *
     * @return the player hand display panel component
     */
    public PlayerHandDisplayPanel getPlayerHandDisplayPanel() {
        return playerHandDisplayPanel;
    }

    /**
     * Gets the header panel.
     *
     * @return the header panel component
     */
    public HeaderPanel getHeaderPanel() {
        return headerPanel;
    }

    /**
     * Gets the deck display panel.
     *
     * @return the deck display panel component
     */
    public DeckDisplayPanel getDeckDisplayPanel() {
        return deckDisplayPanel;
    }
}
