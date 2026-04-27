package scoring;

import actors.Player;
import cards.DestinationTicketCard;


import java.util.HashMap;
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

        Map<Player, Integer> scores = new HashMap<>();

        players.forEach(player -> {
            // add points as score if ticket completed, else deduct score amounting to points
            int points = ticket.getPoints();
            points = ticket.isCompleted() ? points : -points;

            scores.put(player, points);
        });
        return scores;
    }
}
