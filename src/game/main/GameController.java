package main;

import actions.Action;
import actors.Player;
import board.BoardMap;
import decks.FaceUpDisplay;
import decks.TrainCarCardDeck;
import interfaces.listeners.BoardMapListener;
import interfaces.listeners.FaceUpDisplayListener;
import interfaces.listeners.PlayerListener;
import interfaces.listeners.TrainCarDeckListener;
import interfaces.listeners.TurnManagerListener;
import scoring.EndGameBonusStrategy;
import ui.EndGameDialog;
import ui.GameFrame;

import javax.swing.*;
import java.util.HashMap;
import java.util.Map;

public class GameController implements BoardMapListener,
                                       FaceUpDisplayListener,
                                       PlayerListener,
                                       TrainCarDeckListener,
                                       TurnManagerListener {

    private final Game game;
    private GameFrame gameFrame;
    private int turnCostUsed = 0;
    private static final int MAX_TURN_COST = 2;
    private boolean finalRound = false;
    private boolean finalRoundNotified = false;
    private int finalTurns;
    private boolean gameEnd = false;



    public GameController(Game game) {
        this.game = game;

    }

    public void attachFrame(GameFrame gameFrame) {
        this.gameFrame = gameFrame;

        game.getTurnManager().addListener(this);
        game.getFaceUpDisplay().addListener(this);
        game.getTrainCarDeck().addListener(this);
        game.getMaps().addListener(this);
        for (Player p : game.getPlayers()) {
            p.addListener(this);
        }

        gameFrame.getCardDisplayPanel().setPlayer(game.getCurrentPlayer());
        gameFrame.getHeaderPanel().refresh(game.getCurrentPlayer(), turnCostUsed);
        gameFrame.getPlayerPanel().setPlayer(game.getCurrentPlayer());
    }

    // ---- single dispatcher (every action flows through here) ----

    public void execute(Action action) {
        if (gameEnd) return;

        if (action == null) return;
        if (turnCostUsed+action.getTurnCost()> MAX_TURN_COST){
            return;
        }

        Player player = game.getCurrentPlayer();
        System.out.println("we gonna validated action neow in controller");
        if (!action.validate(player)) {
            JOptionPane.showMessageDialog(
                    null,
                    "Invalid Action selection!"
            );
            return;
        }

        action.execute(player);

        turnCostUsed+= action.getTurnCost();
        if(turnCostUsed>= MAX_TURN_COST){
            endTurn();
        }

    }

    // ---- click handlers (views close over these — each builds an Action) ----

//    public void drawFaceUp(int cardIndex) {
//
//        execute(new DrawFaceUpCardAction(game.getFaceUpDisplay(), cardIndex));
//    }
//
//    public void drawFromDeck() {
//
//        execute(new DrawFromDeckAction(game.getTrainCarDeck()));
//    }
//
//    public void drawDestinationTickets() {
//        if(hasChosenAction) return;
//        hasChosenAction= true;
//        execute(new DrawDestinationCardAction(game.getDestTicketCardDeck(), ticketChoiceHandler));
//        endTurn();
//    }

    public void endTurn(){

        Player player = game.getCurrentPlayer();
        if (!finalRound && player.getTrainCar() <= 2){
            finalRound = true;
            finalTurns = game.getPlayers().size();
        }

        turnCostUsed = 0;
        nextTurn();
    }


    public void nextTurn() {

        if (finalRound && !finalRoundNotified){
            EndGameDialog.showFinalRound();
            finalRoundNotified = true;
        }

        if (finalRound){
            finalTurns--;
            if (finalTurns < 0){
                endGame();
                return;
            }
        }

        game.getTurnManager().nextTurn();
    }

    private void endGame() {

        // TODO move this
        Map<Player, Integer> results =  new HashMap<>();

        for (EndGameBonusStrategy endGameBonusStrategy : game.getScoringStrategies()) {
            game.getScoreManager().setStrategy(endGameBonusStrategy);
            Map<Player, Integer> scores = game.getScoreManager().calculateScores(game.getPlayers());

            for (Map.Entry<Player, Integer> entry : scores.entrySet()) {
                results.merge(entry.getKey(), entry.getValue(), Integer::sum);
            }
        }

        // update player scores
        game.getScoreManager().updateScores(results);

        // show end game ui
        EndGameDialog.showFinalScore(game.getPlayers());
        EndGameDialog.showGameOver();
        gameFrame.dispose();
        gameEnd = true;
    }

    // ---- model listeners (push fresh state into views) ----

    @Override
    public void onTurnChange(Player currentPlayer) {

        gameFrame.getCardDisplayPanel().setPlayer(currentPlayer);
        JOptionPane.showMessageDialog(
                null,
                currentPlayer.getName()+"'s turn!",
                "Next Turn",
                JOptionPane.INFORMATION_MESSAGE

        );
        gameFrame.getPlayerPanel().setPlayer(currentPlayer);
    }

    @Override
    public void onPlayerChange(Player player) {
        if (player == game.getCurrentPlayer()) {
            gameFrame.getCardDisplayPanel().setPlayer(player);
            gameFrame.getPlayerPanel().setPlayer(player);
        }
    }

    @Override
    public void onFaceUpChange(FaceUpDisplay faceUpDisplay) {
        gameFrame.getDeckDisplayPanel().getFaceUpDisplayPanel().refresh();
    }

    @Override
    public void onDeckChange(TrainCarCardDeck deck) {
        gameFrame.getDeckDisplayPanel().getTrainCarCardDeckPanel().refresh();
    }

    @Override
    public void onMapChange(BoardMap map) {
        gameFrame.getBoardPanel().repaint();
    }
}