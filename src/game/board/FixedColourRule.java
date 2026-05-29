package board;

import enums.CardColour;

import java.util.Map;

/**
 * Colour-space rule for routes with a specific (non-grey) colour. Cards spent on
 * colour spaces must be either the route's colour or locomotive wilds
 */
public class FixedColourRule implements ColourRule {

    @Override
    public boolean canPayColourSpaces(Map<CardColour, Integer> spendForColour,
                                      CardColour routeColour,
                                      int spaces) {
        int matching = spendForColour.getOrDefault(routeColour, 0);
        int wild = spendForColour.getOrDefault(CardColour.LOCOMOTIVE, 0);

        for (Map.Entry<CardColour, Integer> e : spendForColour.entrySet()) {
            if (e.getKey() == routeColour || e.getKey() == CardColour.LOCOMOTIVE) continue;
            if (e.getValue() > 0) return false;
        }
        return matching + wild == spaces;
    }

    @Override
    public String describeColourShortfall(int spaces,
                                          CardColour routeColour,
                                          Map<CardColour, Integer> cardToSpend) {
        return "This route needs " + spaces + " "
                + routeColour.name().toLowerCase() + " (or locomotive) cards, but you provided "
                + ColourRule.describeSpend(cardToSpend) + ".";
    }
}