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

    public TicketScoringStrategy(DestinationTicketCard ticket) {}

    @Override
    public Map<Player, Integer> calculateScores(List<Player> players) {

        Map<Player, Integer> scores = new HashMap<>();

        players.forEach(player -> {
            int points = 0;
            // add points if destination card is complete, else minus points
            for (DestinationTicketCard ticket : player.getDestinationTicketCards()) {
                points += ticket.isCompleted() ? ticket.getPoints() : -ticket.getPoints();
            }
            scores.put(player, points);
        });
        return scores;
    }
}
