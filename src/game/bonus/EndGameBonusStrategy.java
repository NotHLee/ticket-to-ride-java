package bonus;

import actors.Player;

import java.util.List;
import java.util.Map;

/**
 * Strategy interface for calculating player scores
 *
 * @author Hao Yang
 */
public interface EndGameBonusStrategy {
    Map<Player, Integer> calculateBonus(List<Player> players);
}
