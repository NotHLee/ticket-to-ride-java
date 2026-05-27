package board;

import actors.Player;
import enums.CardColour;

import java.util.Map;

/**
 * Represents a coloured route that must be claimed with cards matching the route colour.
 *
 * @author Lim Lay Ean
 */
public class ColourRoute extends Route {

    /**
     * a colour route constructor
     * @param city1 one of the cities on the route
     * @param city2 one of the cities on the route
     * @param length length of the route
     * @param colour colour of the route
     */
    public ColourRoute(City city1, City city2, int length, CardColour colour) {
        super(city1, city2, length, colour);

    }

    /**
     * Coloured routes are paid for with cards matching the route's colour,
     * optionally supplemented with locomotives as wilds. Total spend must
     * equal the route's length exactly.
     *
     * @param player player claiming the route
     * @param cardToSpend card use to claim the route
     * @param playerCount number of player in the game
     * @return boolean
     */
    @Override
    protected boolean validateClaimCards(Player player, Map<CardColour, Integer> cardToSpend, int playerCount) {
        if (totalCards(cardToSpend) != getLength()) return false;

        int owned = cardToSpend.getOrDefault(getColour(), 0);
        int wild = cardToSpend.getOrDefault(CardColour.LOCOMOTIVE, 0);
        return owned + wild == getLength();
    }



}
