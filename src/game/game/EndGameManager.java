package game;

import actors.Player;
import bonus.EndGameBonusStrategy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Manages the end-game lifecycle of a Ticket to Ride game: detecting and
 * tracking the final round, applying the end-game bonus strategies, and
 * determining the winner(s).
 */
public class    EndGameManager {

    private final List<Player> players;
    private final List<EndGameBonusStrategy> endGameBonusStrategies;

    private boolean finalRound = false;
    private int finalTurns;
    private boolean gameEnd = false;

    /**
     * @param players the players in the game, used to size the final round and to score
     * @param endGameBonusStrategies the strategies used to calculate extra points at game end
     */
    public EndGameManager(List<Player> players, List<EndGameBonusStrategy> endGameBonusStrategies) {
        this.players = players;
        this.endGameBonusStrategies = endGameBonusStrategies;
    }

    /**
     * Checks whether the current game state triggers the final round condition.
     *
     * <p>The final round is triggered when a player's remaining train cars fall to 2 or fewer.
     *
     * @param player The current player who recently finished an action.
     */
    public void checkFinalRound(Player player) {
        if (!finalRound && player.getTrainCar() <= 2) {
            finalRound = true;
            finalTurns = players.size();
        }
    }

    /**
     * Decrements the remaining final turn count if the game is in the final round.
     */
    public void advanceFinalTurn() {
        if (finalRound) {
            finalTurns--;
        }
    }

    /**
     * Determines whether the final round itself has entirely concluded.
     *
     * @return true if all final turns have been exhausted, false otherwise.
     */
    public boolean isFinalRoundOver() {
        return finalRound && finalTurns < 0;
    }

    /**
     * Formally ends the game, applying all bonus strategies and finding the winner(s).
     *
     * @return A list of players who have tied for the win, or a single winner.
     */
    public List<Player> endGame() {
        calculateFinalScore();
        gameEnd = true;
        return findWinners();
    }

    /**
     * Computes the final scores by executing all end-game bonus strategies.
     */
    private void calculateFinalScore() {
        Map<Player, Integer> results = new HashMap<>();

        for (EndGameBonusStrategy strategy : endGameBonusStrategies) {
            Map<Player, Integer> scores = strategy.calculateBonus(players);

            // merge hash maps to one
            for (Map.Entry<Player, Integer> entry : scores.entrySet()) {
                results.merge(entry.getKey(), entry.getValue(), Integer::sum);
            }
        }

        // update score of players according to bonus hash map
        for (Map.Entry<Player, Integer> entry : results.entrySet()) {
            entry.getKey().addScore(entry.getValue());
        }
    }

    /**
     * Finds the winner(s) of the game according to score and tie-breaker rules.
     *
     * @return A list of the winning player(s).
     */
    private List<Player> findWinners() {

        // highest score
        int highestScore = Integer.MIN_VALUE;
        List<Player> candidates = new ArrayList<>();

        for (Player player : players) {
            if (player.getScore() > highestScore) {
                highestScore = player.getScore();
                candidates.clear();
                candidates.add(player);
            } else if (player.getScore() == highestScore) {
                candidates.add(player);
            }
        }

        // tie breaker 1 - completed most destination tickets
        if (candidates.size() > 1) {
            int mostTickets = Integer.MIN_VALUE;
            List<Player> filtered = new ArrayList<>();
            for (Player player : candidates) {
                if (player.getCompletedTicketCount() > mostTickets) {
                    mostTickets = player.getCompletedTicketCount();
                    filtered.clear();
                    filtered.add(player);
                } else if (player.getCompletedTicketCount() == mostTickets) {
                    filtered.add(player);
                }
            }

            candidates = filtered;
        }

        // tie breaker 2 - longest path bonus
        if (candidates.size() > 1) {
            List<Player> filtered = new ArrayList<>();

            for (Player player : candidates) {
                if (player.getHasLongestPathBonus()) {
                    filtered.add(player);
                }
            }

            if (!filtered.isEmpty()) {
                candidates = filtered;
            }
        }
        return candidates;
    }

    // getters

    /**
     * @return {@code true} once the final round has been triggered
     */
    public boolean isFinalRound() {
        return finalRound;
    }

    /**
     * @return {@code true} once the game has ended and final scores are applied
     */
    public boolean isGameEnd() {
        return gameEnd;
    }
}