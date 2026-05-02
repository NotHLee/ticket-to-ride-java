package scoring;

import actors.Player;

import java.util.List;
import java.util.Map;

/**
 * Class to calculate manage the score of the players and update scoring UI state.
 *
 * @author Hao Yang
 */
public class EndGameBonusManager {

    private EndGameBonusStrategy strategy;

    public EndGameBonusManager() {}

    public void setStrategy(EndGameBonusStrategy strategy) {
        this.strategy = strategy;
    }

    public Map<Player, Integer> calculateScores(List<Player> players) {
        // calculate score based on scoring strategy
        Map<Player, Integer> scores = strategy.calculateScores(players);
        return scores;
    }

    public void updateScores(Map<Player, Integer> scores) {
        for (Map.Entry<Player, Integer> entry : scores.entrySet()) {
            entry.getKey().addScore(entry.getValue());
        }
    }
}
