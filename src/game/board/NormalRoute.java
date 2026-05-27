package board;

import actors.Player;
import enums.CardColour;
import ui.SolidSpaceRenderer;

import java.util.Map;

/**
 * A normal route. All length spaces are colour spaces; payment is
 * validated entirely by the route's ColourRule. Route is using FixedColourRule
 * for colored routes, while WildColourRule is used for grey routes.
 */
public class NormalRoute extends Route {

    public NormalRoute(City city1, City city2, int length, CardColour colour, ColourRule colourRule) {
        super(city1, city2, length, colour, colourRule);
        initRenderer();
    }

    @Override
    protected boolean validateClaimCards(Player player,
                                         Map<CardColour, Integer> cardToSpend,
                                         int playerCount) {
        if (totalCards(cardToSpend) != getLength()) return false;
        return colourRule.canPayColourSpaces(cardToSpend, this.colour, this.length);
    }

    @Override
    protected void initRenderer() {
        rendererMap.put(new SolidSpaceRenderer(), length);
    }
}