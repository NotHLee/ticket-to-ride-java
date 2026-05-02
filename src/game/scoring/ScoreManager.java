package scoring;

import actors.Player;

import java.util.List;
import java.util.Map;

/**
 * Class to calculate manage the score of the players and update scoring UI state.
 *
 * @author Hao Yang
 */
public class ScoreManager {

    private ScoringStrategy strategy;

    public ScoreManager() {}

    public void setStrategy(ScoringStrategy strategy) {
        this.strategy = strategy;
    }

    public void updateScores(List<Player> players) {
        // calculate score based on scoring strategy
        Map<Player, Integer> scores = strategy.calculateScores(players);

        for (Map.Entry<Player, Integer> entry : scores.entrySet()) {
            entry.getKey().addScore(entry.getValue());
        }
    }
}
