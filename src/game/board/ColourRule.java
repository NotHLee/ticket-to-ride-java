package board;

import enums.CardColour;

import java.util.Map;

/**
 * Strategy that decides whether a set of cards is a valid payment for a route's
 * colour spaces. Decoupled from route mechanic so the same rule (e.g. wild)
 * can be reused across all route types.
 */
public interface ColourRule {

    /**
     * @param spendForColour cards spent for the colour-space portion of a route's payment
     * @param routeColour    the route's primary colour
     * @param spaces         number of colour-space cells to pay for
     * @return true if spendForColour pays for the spaces
     */
    boolean canPayColourSpaces(Map<CardColour, Integer> spendForColour,
                               CardColour routeColour,
                               int spaces);

    /**
     * Builds the message describing why this rule rejected the colour-space
     * payment. Each rule owns its own failure message.
     *
     * @param spaces      number of colour-space cells that went unpaid
     * @param routeColour the route's primary colour
     * @param cardToSpend the full set of cards the player offered for the claim
     * @return the reason explaining the rejected claim
     */
    String describeColourShortfall(int spaces,
                                   CardColour routeColour,
                                   Map<CardColour, Integer> cardToSpend);

    /**
     * Formats a card spend as a human-readable list, e.g. {@code "3 green, 1 black"}.
     *
     * @param cardToSpend the cards offered (zero/absent counts are skipped)
     * @return a comma-separated listing, or {@code "no cards"} if none
     */
    static String describeSpend(Map<CardColour, Integer> cardToSpend) {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<CardColour, Integer> entry : cardToSpend.entrySet()) {
            if (entry.getValue() == null || entry.getValue() == 0) continue;
            if (!sb.isEmpty()) sb.append(", ");
            sb.append(entry.getValue()).append(' ').append(entry.getKey().name().toLowerCase());
        }
        return sb.isEmpty() ? "no cards" : sb.toString();
    }
}