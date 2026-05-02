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

    public void nextTurn(){
        turnManager.nextTurn();
    }

    public boolean canExecuteAction(Action action){
        return turnCostUsed + action.getTurnCost() <= MAX_TURN_COST;
    }

    public boolean checkTurnEnd(Action action){
        turnCostUsed += action.getTurnCost();
        return turnCostUsed >= MAX_TURN_COST;
    }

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
     * Run the card-flow cascade until it reaches a fixed point:
     *   A. empty deck + non-empty discard → recycle discard into deck
     *   B. face-up has null slot + deck non-empty → fill from deck
     *   C. ≥3 locomotives face-up + enough cards available → discard face-up, refill
     *
     * Each rule mutates state via silent setters; no observer cascade re-enters.
     * Call this once after every top-level player action.
     */
    public void settle() {
        boolean changed = true;
        while (changed) {
            changed = false;

            // Rule A: recycle discard into empty deck
            if (trainCarCardDeck.isEmpty() && !discardPile.isEmpty()) {
                discardPile.replenish(trainCarCardDeck);
                changed = true;
            }

            // Rule B: refill face-up nulls from deck
            TrainCarCard[] visible = faceUpDisplay.getVisibleCards();
            for (int i = 0; i < visible.length; i++) {
                if (visible[i] == null && !trainCarCardDeck.isEmpty()) {
                    faceUpDisplay.setSlot(i, trainCarCardDeck.drawCard());
                    changed = true;
                }
            }

            // Rule C: locomotive rule — clear visible if too many locomotives
            if (shouldTriggerLocomotiveRule()) {
                discardPile.addCards(faceUpDisplay.discard());
                changed = true;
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
