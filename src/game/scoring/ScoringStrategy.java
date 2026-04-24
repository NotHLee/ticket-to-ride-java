package scoring;

import actors.Player;

import java.util.List;
import java.util.Map;

/**
 * Interface that represents
 */
public interface ScoringStrategy {
    Map<Player, Integer> calculateScores(List<Player> players);
}
