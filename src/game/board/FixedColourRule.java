package board;

import actions.exceptions.InsufficientColourCardsException;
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
    public InsufficientColourCardsException describeColourShortfall(int spaces,
                                                                    CardColour routeColour,
                                                                    int providedForColour) {
        return new InsufficientColourCardsException(routeColour, spaces, providedForColour);
    }
}