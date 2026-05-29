package board;

import actions.exceptions.InsufficientColourCardsException;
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
     * Builds the exception describing why this rule rejected the colour-space
     * payment. Each rule owns its own failure message.
     *
     * @param spaces            number of colour-space cells that went unpaid
     * @param routeColour       the route's primary colour
     * @param providedForColour number of cards the player offered toward the colour spaces
     * @return the typed exception to throw for the rejected claim
     */
    InsufficientColourCardsException describeColourShortfall(int spaces,
                                                            CardColour routeColour,
                                                            int providedForColour);
}