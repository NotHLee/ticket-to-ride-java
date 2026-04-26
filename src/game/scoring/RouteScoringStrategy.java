package scoring;

import actors.Player;
import board.Route;

import java.util.List;
import java.util.Map;

/**
 * Scoring rule for claimed routes
 *
 * @author Hao Yang Lee
 */
public class RouteScoringStrategy implements ScoringStrategy {

    private final Route route;

    public RouteScoringStrategy(Route route) {
        this.route = route;
    }

    @Override
    public Map<Player, Integer> calculateScores(List<Player> players) {
        // TODO: code smell, maybe this configuration can be put elsewhere
        // as this scoring rule might be extended to 7,8,9... in the future

        // TODO: another code smell, we always assume a single player is being scored for routing
        // perhaps this is a design flaw?
        Player player = players.get(0);
        return switch(route.getLength()) {
            case 1 -> Map.of(player, 1);
            case 2 -> Map.of(player, 2);
            case 3 -> Map.of(player, 4);
            case 4 -> Map.of(player, 7);
            case 5 -> Map.of(player, 10);
            case 6 -> Map.of(player, 15);
            default -> throw new IllegalStateException();
        };
    }
}
