package main;

import actions.Action;
import actors.Player;
import board.BoardMap;
import cards.TrainCarCard;
import decks.*;
import listeners.TurnListener;
import scoring.EndGameBonusManager;
import scoring.EndGameBonusStrategy;

import java.util.*;

public class Game {

    // game components
    private final ArrayList<Player> players;
    private final BoardMap maps;
    private final DestinationTicketCardDeck destTicketCardDeck;
    private final TrainCarCardCoordinator trainCarCardCoordinator;
    private final TurnManager turnManager;
    private final EndGameBonusManager endGameBonusManager;
    private final List<EndGameBonusStrategy> endGameBonusStrategies;

    // end game flags & variables
    private boolean finalRound = false;
    private int finalTurns;
    private boolean gameEnd = false;

    public Game(BoardMap maps, ArrayList<Player> players,
                TrainCarCardCoordinator trainCarCardCoordinator,
                TurnManager turnManager,
                EndGameBonusManager endGameBonusManager,
                List<EndGameBonusStrategy> endGameBonusStrategies,
                DestinationTicketCardDeck destTicketCardDeck) {
        this.maps = maps;
        this.players = players;
        this.trainCarCardCoordinator = trainCarCardCoordinator;
        this.turnManager = turnManager;
        this.endGameBonusManager = endGameBonusManager;
        this.endGameBonusStrategies = endGameBonusStrategies;
        this.destTicketCardDeck = destTicketCardDeck;

    }
    
    public void nextTurn(){
        turnManager.nextTurn();
    }

    public boolean canExecuteAction(Action action){
        return turnManager.canExecuteAction(action);
    }

    public boolean checkTurnEnd(Action action){
        return turnManager.consumeTurnCostAndCheckEnd(action);
    }

    /**
     * Detect a draw soft-lock: player has spent some turn cost but no cost-1 draw action is available.
     * At turnCostUsed == 0 the player still has cost-2 options (claim route, destination draw, face-up locomotive), so there's no soft-lock to force-end.
     * At turnCostUsed >= 1 the only legal action types are cost-1 draws (face-up non-locomotive, blind deck).
     * If both are impossible, the player is stuck and the turn must end.
     */
    public boolean isPlayerStuck(){
        if (turnManager.getTurnCostUsed() == 0) return false;
        return !trainCarCardCoordinator.canPerformAnyCostOneDraw();
    }

    /**
     * Settle the train car cards to the correct holder based on game rules
     */
    public void settleCards() {
        trainCarCardCoordinator.settleCards();
    }

    public void checkFinalRound(Player player){
        if (!finalRound && player.getTrainCar() <= 2){
            finalRound = true;
            finalTurns = players.size();
        }
    }

    public void addTurnListener(TurnListener listener) {
        turnManager.addListener(listener);
    }

    public void resetTurnCost(){
        turnManager.resetTurnCost();
    }

    public boolean isFinalRoundOver(){
        return finalRound && finalTurns < 0;
    }

    public void advanceFinalTurn() {
        if (finalRound) {
            finalTurns--;
        }
    }

    public Map<Player, Integer> calculateFinalScores(){
        Map<Player, Integer> results =  new HashMap<>();

        for (EndGameBonusStrategy strategy : endGameBonusStrategies) {
            endGameBonusManager.setStrategy(strategy);
            Map<Player, Integer> scores = endGameBonusManager.calculateScores(players);

            for (Map.Entry<Player, Integer> entry : scores.entrySet()) {
                results.merge(entry.getKey(), entry.getValue(), Integer::sum);
            }
        }
        return results;
    }

    public void endGame(){
        Map<Player, Integer> scores = calculateFinalScores();
        endGameBonusManager.updateScores(scores);
        gameEnd = true;
    }

    public boolean isFinalRound() {
        return finalRound;
    }

    public boolean isGameEnd(){
        return gameEnd;
    }

    public TrainCarCardCoordinator getTrainCarCardCoordinator() {
        return trainCarCardCoordinator;
    }

    public BoardMap getMaps() {
        return maps;
    }

    public DestinationTicketCardDeck getDestTicketCardDeck() {
        return destTicketCardDeck;
    }

    public Player getCurrentPlayer() {
        return turnManager.getCurrentPlayer();
    }

    public List<Player> getPlayers() {
        return Collections.unmodifiableList(players);
    }
}
