package board;

import actions.exceptions.InsufficientColourCardsException;
import enums.CardColour;

import java.util.Map;

/**
 * Colour-space rule for grey routes. Accepts any single non-locomotive colour
 * supplemented by locomotive wilds.
 */
public class WildColourRule implements ColourRule {

    @Override
    public boolean canPayColourSpaces(Map<CardColour, Integer> spendForColour,
                                      CardColour routeColour,
                                      int spaces) {
        int wild = spendForColour.getOrDefault(CardColour.LOCOMOTIVE, 0);
        int distinctColours = 0;
        int colourCount = 0;

        for (Map.Entry<CardColour, Integer> e : spendForColour.entrySet()) {
            if (e.getKey() == CardColour.LOCOMOTIVE) continue;
            if (e.getValue() > 0) {
                distinctColours++;
                colourCount = e.getValue();
            }
        }

        if (distinctColours > 1) return false;
        return wild + colourCount == spaces;
    }

    @Override
    public InsufficientColourCardsException describeColourShortfall(int spaces,
                                                                    CardColour routeColour,
                                                                    int providedForColour) {
        return InsufficientColourCardsException.wildMismatch(spaces);
    }
}