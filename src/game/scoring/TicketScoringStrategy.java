package scoring;

import actors.Player;
import cards.DestinationTicketCard;


import java.util.List;
import java.util.Map;

/**
 * Scoring rule for completed destination tickets
 *
 * @author Hao Yang Lee
 */
public class TicketScoringStrategy implements ScoringStrategy {

    private final DestinationTicketCard ticket;

    public TicketScoringStrategy(DestinationTicketCard ticket) {
        this.ticket = ticket;
    }

    @Override
    public Map<Player, Integer> calculateScores(List<Player> players) {
        // TODO: same issue as route scoring strategy
        Player player = players.get(0);

        // add points as score if ticket completed, else deduct score amounting to points
        int points = ticket.getPoints();
        points = ticket.isCompleted() ? points : -points;

        return Map.of(player, points);
    }
}
