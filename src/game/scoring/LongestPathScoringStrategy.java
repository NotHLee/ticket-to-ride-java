package scoring;

import actors.Player;
import board.BoardMap;

import java.util.List;
import java.util.Map;

/**
 * Awards bonus points to the player with the longest continuous path of claimed routes.
 *
 * @author Hao Yang
 */
public class LongestPathScoringStrategy implements ScoringStrategy {

    private final BoardMap map;

    public LongestPathScoringStrategy(BoardMap map) {
        this.map = map;
    }

    public final static int LONGEST_PATH_BONUS = 10;

    // TODO: implement logic
    // 1. calculate each player's longest path length
    // 2. get the player with largest longest path length
    // 3. return 10 points to player
    @Override
    public Map<Player, Integer> calculateScores(List<Player> players) {

        // calculate each player's longest path length


        // get the player with largest longest path length
        Player playerWithLongestPath = players.get(0);//players.getFirst();

        // return 10 points to player
        return Map.of(playerWithLongestPath, LONGEST_PATH_BONUS);
    }
}
