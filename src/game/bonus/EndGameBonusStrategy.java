package bonus;

import actors.Player;

import java.util.List;
import java.util.Map;

/**
 * Strategy interface for calculating end-of-game bonus scores.
 * Implementations determine how bonus points are assigned to players.
 *
 * @author Hao Yang
 */
public interface EndGameBonusStrategy {

    /**
     * Calculates bonus points for the provided players.
     *
     * @param players the players to score
     * @return map of players to their bonus points
     */
    Map<Player, Integer> calculateBonus(List<Player> players);
}
