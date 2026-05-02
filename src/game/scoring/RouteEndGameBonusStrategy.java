package scoring;

import actors.Player;
import board.Route;

import java.util.List;
import java.util.Map;

/**
 * Scoring rule for claimed routes
 *
 * @author Hao Yang
 */
public class RouteEndGameBonusStrategy implements EndGameBonusStrategy {

    private final Route route;
    private static final int[] ROUTE_SCORES = {0, 1, 2, 4, 7, 10, 15};

    public RouteEndGameBonusStrategy(Route route) {
        this.route = route;
    }

    @Override
    public Map<Player, Integer> calculateScores(List<Player> players) {
        Player player = players.get(0);//players.getFirst();


        int length = route.getLength();
        if (length < 1 || length >= ROUTE_SCORES.length) {
            throw new IllegalStateException("Invalid route length: " + length);
        }
        return Map.of(player, ROUTE_SCORES[length]);
    }
}
