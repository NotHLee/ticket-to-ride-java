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

/**
 * A class that represents the Game
 * @author Lee Hao Yang, Look Wing Yan
 */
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

    /**
     * Constructor for Game
     * @param maps The map of the game
     * @param players The players of the game
     * @param trainCarCardCoordinator coordinator for all train car cardholder
     * @param turnManager The turn manager
     * @param endGameBonusManager The end game bonus manager
     * @param endGameBonusStrategies The end game bonus' of the game
     * @param destTicketCardDeck The destination ticket card deck of the game
     */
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


    /**
     * A method that makes the game move on to the next turn
     */
    public void nextTurn(){
        turnManager.nextTurn();
    }

    /**
     * A method that checks whether the action can be executed
     * @param action The action to be checked
     * @return boolean Result of whether the action can be executed
     */
    public boolean canExecuteAction(Action action){
        return turnManager.canExecuteAction(action);
    }

    /**
     * A method that checks whether the game turn has ended after an action was executed
     * @param action The action executed
     * @return boolean Result of whether the game turn has ended
     */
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

    /**
     * A method that checks whether it is the final round of the game
     * @param player The current player
     */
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
        if (isFinalRound()) {
            finalTurns--;
        }
    }

    private Map<Player, Integer> calculateFinalBonus(){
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

    private List<Player> getWinners(){

        // highest score
        int highestScore = Integer.MIN_VALUE;
        List<Player> candidates = new ArrayList<>();

        for (Player player : players){
            if (player.getScore() > highestScore){
                highestScore = player.getScore();
                candidates.clear();
                candidates.add(player);
            } else if (player.getScore() == highestScore){
                candidates.add(player);
            }
        }

        // tie breaker 1 - completed most destination tickets
        if (candidates.size() > 1){
            int mostTickets = Integer.MIN_VALUE;
            List<Player> filtered =  new ArrayList<>();
            for (Player player : candidates){
                if (player.getCompletedTicketCount() > mostTickets){
                    mostTickets = player.getCompletedTicketCount();
                    filtered.clear();
                    filtered.add(player);
                } else if (player.getCompletedTicketCount() == mostTickets){
                    filtered.add(player);
                }
            }

            candidates = filtered;
        }

        // tie breaker 2 - longest path bonus
        if (candidates.size() > 1){
            List<Player> filtered = new ArrayList<>();

            for (Player player : candidates){
                if (player.getHasLongestPathBonus()){
                    filtered.add(player);
                }
            }

            if (!filtered.isEmpty()){
                candidates = filtered;
            }
        }
        return candidates;
    }

    public List<Player> endGame(){
        Map<Player, Integer> bonus = calculateFinalBonus();
        endGameBonusManager.updateScores(bonus);
        gameEnd = true;
        return getWinners();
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
