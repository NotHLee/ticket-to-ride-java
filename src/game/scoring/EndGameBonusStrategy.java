package scoring;

import actors.Player;

import java.util.List;
import java.util.Map;

/**
 * Strategy interface for calculating player scores
 *
 * @author Hao Yang
 */
public interface EndGameBonusStrategy {
    Map<Player, Integer> calculateScores(List<Player> players);
}
