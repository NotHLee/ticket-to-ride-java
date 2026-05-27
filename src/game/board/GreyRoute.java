package board;

import actors.Player;
import enums.CardColour;

import java.util.HashMap;
import java.util.Map;

/**
 * Represents a grey route that can be claimed with any single colour plus locomotives.
 *
 * @author Lim Lay Ean
 */
public class GreyRoute extends Route {
    /**
     * constructor for grey route
     * @param city1   the first city endpoint of the route
     * @param city2   the second city endpoint of the route
     * @param length  the number of train cards required to claim this route
     * @param colour  the colour designation of the route (should be GREY)
     */
    public GreyRoute(City city1, City city2, int length, CardColour colour) {
        super(city1, city2, length, colour);


    }

    /**
     * Grey routes accept any single colour plus locomotives. Total spend
     * must equal the route's length exactly, and at most one non-locomotive
     * colour may appear in the payment.
     *
     * @param player player claiming the route
     * @param cardToSpend card use to claim the route
     * @param playerCount number of player in the game
     * @return boolean
     */
    @Override
    protected boolean validateClaimCards(Player player, Map<CardColour, Integer> cardToSpend, int playerCount) {
        if (totalCards(cardToSpend) != getLength()) return false;

        Map<CardColour, Integer> noWild = new HashMap<>(cardToSpend);
        noWild.remove(CardColour.LOCOMOTIVE);
        int wildCard = cardToSpend.getOrDefault(CardColour.LOCOMOTIVE, 0);
        int colourType = 0;
        // Count how many distinct non-zero colour types are being used
        for (CardColour color: noWild.keySet()){
            if (noWild.get(color)>0){
                colourType++;
            }
        }
        // Grey routes must be claimed with exactly one colour (multi-colour is not allowed)
        if (colourType > 1) return false;

        // If no colour cards are used, the player must cover the full route length with Locomotives only
        if (colourType == 0) {
            return wildCard == getLength();
        }

        // Check if the single chosen colour combined with Locomotives equals the required route length
        for (CardColour colour : noWild.keySet()) {
            int amount = noWild.get(colour);
            if (wildCard + amount == getLength()) return true;
        }

        return false;
    }
}
