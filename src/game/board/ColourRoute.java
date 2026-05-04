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
     * @param city1
     * @param city2
     * @param length length of the route
     * @param colour colour of the route
     */
    public ColourRoute(City city1, City city2, int length, CardColour colour) {
        super(city1, city2, length, colour);

    }

    /**
     * method to validate the claim
     * @param player player claiming the route
     * @param cardToSpend card use to claim the route
     * @param playerCount number of player in the game
     * @return boolean
     */
    @Override
    public boolean canClaim(Player player, Map<CardColour, Integer> cardToSpend, int playerCount) {
        // Check if common validation passes.
        if (!super.canClaim(player, cardToSpend, playerCount)) {
            return false;
        }

        int owned = cardToSpend.getOrDefault(getColour(), 0);
        int wild = cardToSpend.getOrDefault(CardColour.LOCOMOTIVE, 0);
        int cardClaim = owned + wild;
        return cardClaim == getLength();
    }



}
