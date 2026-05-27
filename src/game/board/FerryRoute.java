package board;

import actors.Player;
import enums.CardColour;

import java.util.Map;

/**
 * Class that represents a ferry route
 *
 * @author Hao Yang
 */
public class FerryRoute extends Route {

    private static final int SUBSTITUTION_RATE = 3;
    private final int locomotiveCost;

    /**
     * A ferry route constructor
     *
     * @param city1  city one
     * @param city2  city two
     * @param length length between two city
     * @param colour colour of the route
     * @param locomotiveCost number of required locomotives to claim the route
     */
    public FerryRoute(City city1, City city2, int length, CardColour colour, int locomotiveCost) {
        super(city1, city2, length, colour);
        this.locomotiveCost = locomotiveCost;
    }

    /**
     * Ferry routes are only claimable if the player spends:
     * - Locomotive cards equal to the required locomotives (1 required locomotive can be
     *   substituted with 3 of any color card if locomotives are insufficient)
     * - Color cards equal to the remaining color spaces
     * - Cards spent must be exact, no leftover cards in cardToSpend.
     *
     * @param player player claiming the route
     * @param cardToSpend cards used to claim the route
     * @param playerCount number of players in the game
     * @return boolean
     */
    @Override
    public boolean canClaim(Player player, Map<CardColour, Integer> cardToSpend, int playerCount) {
        if (!super.canClaim(player, cardToSpend, playerCount)) {
            return false;
        }

        int colorCost = this.length - this.locomotiveCost;
        int colorCards = cardToSpend.getOrDefault(this.colour, 0);
        int locomotiveCards = cardToSpend.getOrDefault(CardColour.LOCOMOTIVE, 0);
        int otherColorCards = countOtherColorCards(cardToSpend);

        // Pay color spaces with matching color cards, then locomotives as wilds.
        int colorAfterColorSpaces = colorCards;
        int locomotivesAfterColorSpaces = locomotiveCards;
        int colorSpacesUnpaid = colorCost;

        int fromColor = Math.min(colorAfterColorSpaces, colorSpacesUnpaid);
        colorAfterColorSpaces -= fromColor;
        colorSpacesUnpaid -= fromColor;

        int fromLocomotives = Math.min(locomotivesAfterColorSpaces, colorSpacesUnpaid);
        locomotivesAfterColorSpaces -= fromLocomotives;
        colorSpacesUnpaid -= fromLocomotives;

        if (colorSpacesUnpaid > 0) {
            return false;
        }

        // Pay locomotive icons with remaining locomotive cards.
        int locomotivesUsedForIcons = Math.min(locomotivesAfterColorSpaces, this.locomotiveCost);
        int locomotivesRemaining = locomotivesAfterColorSpaces - locomotivesUsedForIcons;
        int locomotiveIconDeficit = this.locomotiveCost - locomotivesUsedForIcons;

        // Cover any locomotive deficit using 3-for-1 substitution.
        int substitutionCardsRequired = locomotiveIconDeficit * SUBSTITUTION_RATE;
        int substitutionCardsAvailable = colorAfterColorSpaces + otherColorCards;

        if (substitutionCardsAvailable < substitutionCardsRequired) {
            return false;
        }

        // Payment must be exact with no leftover cards.
        return isExactPayment(locomotivesRemaining, substitutionCardsAvailable, substitutionCardsRequired);
    }

    /**
     * Count cards in cardToSpend that are neither the route's color nor locomotives.
     * These are only useful as substitution cards.
     *
     * @param cardToSpend cards used to claim the route
     * @return int
     */
    private int countOtherColorCards(Map<CardColour, Integer> cardToSpend) {
        int total = 0;
        for (Map.Entry<CardColour, Integer> entry : cardToSpend.entrySet()) {
            CardColour c = entry.getKey();
            if (c == CardColour.LOCOMOTIVE || c == this.colour) continue;
            total += entry.getValue();
        }
        return total;
    }

    /**
     * Verify the player paid exactly the right amount. Leftover locomotives or
     * leftover substitution-eligible cards beyond what's needed both fail.
     *
     * @param locomotivesRemaining remaining locomotive after spending it on claiming this route
     * @param substitutionCardsAvailable the substitution cards available after performing 3 to 1 color card to locomotive conversion
     * @param substitutionCardsRequired the substitution cards required to claim this route
     */
    private boolean isExactPayment(int locomotivesRemaining,
                                   int substitutionCardsAvailable,
                                   int substitutionCardsRequired) {
        return locomotivesRemaining == 0
                && substitutionCardsAvailable == substitutionCardsRequired;
    }


}
