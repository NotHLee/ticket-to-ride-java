package main;

import actions.Action;
import actors.Player;
import board.BoardMap;
import cards.TrainCarCard;
import decks.DestinationTicketCardDeck;
import decks.DiscardPile;
import decks.FaceUpDisplay;
import decks.TrainCarCardDeck;
import scoring.EndGameBonusManager;
import scoring.EndGameBonusStrategy;

import java.util.*;

/**
 * A class that represents the Game
 * @author Lee Hao Yang, Look Wing Yan
 */
public class Game {
    private final ArrayList<Player> players;
    private final BoardMap maps;
    private final TrainCarCardDeck trainCarCardDeck;
    private final FaceUpDisplay faceUpDisplay;
    private final TurnManager turnManager;
    private final EndGameBonusManager endGameBonusManager;
    private final List<EndGameBonusStrategy> endGameBonusStrategies;
    private final DestinationTicketCardDeck destTicketCardDeck;
    private final DiscardPile discardPile;

    private static final int MAX_TURN_COST = 2;
    private int turnCostUsed = 0;

    private boolean finalRound = false;
    private int finalTurns;
    private boolean gameEnd = false;

    /**
     * Constructor for Game
     * @param maps The map of the game
     * @param players The players of the game
     * @param trainCarCardDeck The train car card deck of the game
     * @param faceUpDisplay The face up display
     * @param turnManager The turn manager
     * @param endGameBonusManager The end game bonus manager
     * @param endGameBonusStrategies The end game bonus' of the game
     * @param discardPile The discard pile of the game
     * @param destTicketCardDeck The destination ticket card deck of the game
     */
    public Game(BoardMap maps, ArrayList<Player> players,
                TrainCarCardDeck trainCarCardDeck,
                FaceUpDisplay faceUpDisplay,
                TurnManager turnManager,
                EndGameBonusManager endGameBonusManager,
                List<EndGameBonusStrategy> endGameBonusStrategies,
                DiscardPile discardPile,
                DestinationTicketCardDeck destTicketCardDeck) {
        this.maps = maps;
        this.players = players;
        this.trainCarCardDeck = trainCarCardDeck;
        this.faceUpDisplay = faceUpDisplay;
        this.turnManager = turnManager;
        this.endGameBonusManager = endGameBonusManager;
        this.endGameBonusStrategies = endGameBonusStrategies;
        this.discardPile = discardPile;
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
        return turnCostUsed + action.getTurnCost() <= MAX_TURN_COST;
    }

    /**
     * A method that checks whether the game turn has ended after an action was executed
     * @param action The action executed
     * @return boolean Result of whether the game turn has ended
     */
    public boolean checkTurnEnd(Action action){
        turnCostUsed += action.getTurnCost();
        return turnCostUsed >= MAX_TURN_COST;
    }

    /**
     * Detect a draw soft-lock: player has spent some turn cost but no
     * cost-1 draw action is available. At turnCostUsed == 0 the player
     * still has cost-2 options (claim route, destination draw, face-up
     * locomotive), so there's no soft-lock to force-end. At
     * turnCostUsed >= 1 the only legal action types are cost-1 draws
     * (face-up non-locomotive, blind deck) — if both are impossible the
     * player is stuck and the turn must end.
     */
    public boolean isPlayerStuck(){
        if (turnCostUsed == 0) return false;
        boolean canDrawFaceUpNonLoco = faceUpDisplay.countNonLocomotives() > 0;
        boolean canDrawFromDeck = !trainCarCardDeck.isEmpty() || !discardPile.isEmpty();
        return !canDrawFaceUpNonLoco && !canDrawFromDeck;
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

    public void resetTurnCost(){
        turnCostUsed = 0;
    }

    public boolean isFinalRound(){
        return finalRound;
    }

    public boolean finalRoundEnd(){
        if (!finalRound){return false;}

        finalTurns-- ;
        return finalTurns < 0;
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

    public boolean isGameEnd(){
        return gameEnd;
    }

    public DiscardPile getDiscardPile(){
        return discardPile;
    }

    public BoardMap getMaps() {
        return maps;
    }

    public TrainCarCardDeck getTrainCarDeck() {
        return trainCarCardDeck;
    }

    public FaceUpDisplay getFaceUpDisplay() {
        return faceUpDisplay;
    }

    public TurnManager getTurnManager() {
        return turnManager;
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

    public int getPlayerCount(){
        return players.size();
    }

    /**
     * Run the card-flow cascade after a player action:
     *   A. empty deck + non-empty discard → recycle discard into deck
     *   B. face-up has null slot + deck non-empty → fill from deck
     *   C. ≥3 locomotives face-up + enough cards available → discard face-up, refill
     *
     * Rule C fires at most once per settle. Cards in the pool (deck + discard +
     * face-up) are invariant during settle, so if Rule C re-checked itself in a
     * loop it could trigger forever (e.g. a deck where every 5-card window has
     * ≥3 locomotives). Bounding it to one firing per action makes termination
     * trivial and matches the natural game pacing — the next action gets to see
     * the post-rule state.
     */
    public void settle() {
        refillCascade();

        if (shouldTriggerLocomotiveRule()) {
            discardPile.addCards(faceUpDisplay.discard());
            refillCascade();
        }
    }

    /** Run Rules A + B to a fixed point. Always terminates: each iteration
     *  strictly reduces (deck-non-empty-with-null-slots OR empty-deck-with-discard). */
    private void refillCascade() {
        boolean changed = true;
        while (changed) {
            changed = false;

            if (trainCarCardDeck.isEmpty() && !discardPile.isEmpty()) {
                discardPile.replenish(trainCarCardDeck);
                changed = true;
            }

            TrainCarCard[] visible = faceUpDisplay.getVisibleCards();
            for (int i = 0; i < visible.length; i++) {
                if (visible[i] == null && !trainCarCardDeck.isEmpty()) {
                    faceUpDisplay.setSlot(i, trainCarCardDeck.drawCard());
                    changed = true;
                }
            }
        }
    }

    private boolean shouldTriggerLocomotiveRule() {
        if (faceUpDisplay.countLocomotives() < FaceUpDisplay.LOCOMOTIVE_THRESHOLD) {
            return false;
        }

        long poolSize = trainCarCardDeck.getSize()
                + discardPile.getSize()
                + faceUpDisplay.getSize();
        long poolNonLocomotives = trainCarCardDeck.getNonLocomotiveSize()
                + discardPile.getNonLocomotiveSize()
                + faceUpDisplay.countNonLocomotives();

        return poolSize >= FaceUpDisplay.NUM_DISPLAY_CARDS
                && poolNonLocomotives >= 3;
    }
}
