package board;

import actors.Player;
import common.Result;
import enums.CardColour;
import org.json.JSONObject;
import ui.SolidSpaceRenderer;

import java.util.Map;

/**
 * A normal route. All length spaces are colour spaces; payment is
 * validated entirely by the route's ColourRule. Route is using FixedColourRule
 * for colored routes, while WildColourRule is used for grey routes.
 */
public class NormalRoute extends Route {

    /**
     * @param city1      first city endpoint
     * @param city2      second city endpoint
     * @param length     number of spaces on the route
     * @param colour     the route's colour
     * @param colourRule rule deciding which cards may pay the colour spaces
     */
    public NormalRoute(City city1, City city2, int length, CardColour colour, ColourRule colourRule) {
        super(city1, city2, length, colour, colourRule);
        initRenderer();
    }

    /**
     * Static factory used by {@link RouteJSONParser}. Knows how to read a
     * normal route's JSON shape.
     *
     * Expected JSON fields: length (int), colour (CardColour name), wild (bool).
     */
    public static NormalRoute fromJson(JSONObject json, City city1, City city2) {
        int length = json.getInt("length");
        CardColour colour = CardColour.valueOf(json.getString("colour"));
        ColourRule rule = json.getBoolean("wild") ? new WildColourRule() : new FixedColourRule();
        return new NormalRoute(city1, city2, length, colour, rule);
    }

    @Override
    protected Result validateClaimCards(Player player,
                                        Map<CardColour, Integer> cardToSpend,
                                        int playerCount) {
        int provided = totalCards(cardToSpend);
        if (provided != getLength()) {
            return Result.failure("This route needs exactly " + getLength()
                    + " cards, but you provided " + provided + ".");
        }
        if (!colourRule.canPayColourSpaces(cardToSpend, this.colour, this.length)) {
            return Result.failure(colourRule.describeRejection(this.length, this.colour, cardToSpend));
        }
        return Result.ok();
    }

    @Override
    protected void initRenderer() {
        rendererMap.put(new SolidSpaceRenderer(), length);
    }
}