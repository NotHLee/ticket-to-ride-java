package bonus;

import actors.Player;
import cards.DestinationTicketCard;


import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Scoring rule for completed destination tickets.
 * Calculates destination ticket points for each player at game end.
 *
 * @author Hao Yang Lee
 */
public class DestTicketBonusStrategy implements EndGameBonusStrategy {

    public DestTicketBonusStrategy() {
    }

    /**
     * Calculates bonus or penalty points for each player's completed destination tickets.
     *
     * @param players the players whose tickets are being scored
     * @return map of players to their destination ticket scores
     */
    @Override
    public Map<Player, Integer> calculateBonus(List<Player> players) {
        Map<Player, Integer> scores = new HashMap<>();

        players.forEach(player -> {
            int points = 0;
            // add or subtract points depending on whether each destination ticket is completed
            for (DestinationTicketCard ticket : player.getDestinationTicketCards()) {
                points += ticket.isCompleted() ? ticket.getPoints() : -ticket.getPoints();
            }
            scores.put(player, points);
        });
        return scores;
    }
}
