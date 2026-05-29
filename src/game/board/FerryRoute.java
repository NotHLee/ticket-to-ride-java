package board;

import actions.exceptions.ClaimRouteException;
import actions.exceptions.InsufficientLocomotiveException;
import actions.exceptions.InvalidCardCountException;
import actors.Player;
import enums.CardColour;
import org.json.JSONObject;
import ui.FerrySpaceRenderer;
import ui.SolidSpaceRenderer;

import java.util.EnumMap;
import java.util.Map;

/**
 * A ferry route. Length is divided into colour spaces (paid via the route's
 * ColourRule) and locomotive icons (paid by locomotive cards 1:1, or
 * by 3 for 1 substitution from any non-locomotive cards if locomotives are
 * short).
 */
public class FerryRoute extends Route {

    private static final int SUBSTITUTION_RATE = 3;
    private final int locomotiveCost;

    public FerryRoute(City city1, City city2, int length, CardColour colour,
                      ColourRule colourRule, int locomotiveCost) {
        super(city1, city2, length, colour, colourRule);
        this.locomotiveCost = locomotiveCost;
        initRenderer();
    }

    /**
     * Static factory used by {@link RouteJSONParser}. Knows how to read a
     * ferry route's JSON shape.
     *
     * Expected JSON fields: length (int), colour (CardColour name),
     * wild (bool), locomotiveCost (int).
     */
    public static FerryRoute fromJson(JSONObject json, City city1, City city2) {
        int length = json.getInt("length");
        CardColour colour = CardColour.valueOf(json.getString("colour"));
        ColourRule rule = json.getBoolean("wild") ? new WildColourRule() : new FixedColourRule();
        int locomotiveCost = json.getInt("locomotiveCost");
        return new FerryRoute(city1, city2, length, colour, rule, locomotiveCost);
    }

    /**
     * Search across all valid allocations of locomotive cards between icon
     * payment and colour-space wilds. For each viable split, use colour rule to determine
     * whether the leftover non-locomotive cards form a legal colour-space payment.
     * If no allocation succeeds, diagnose the best matching reason and throw it.
     */
    @Override
    protected void validateClaimCards(Player player,
                                      Map<CardColour, Integer> cardToSpend,
                                      int playerCount) throws ClaimRouteException {
        int provided = totalCards(cardToSpend);
        if (provided != this.length) {
            throw new InvalidCardCountException(this.length, provided);
        }

        int colourSpaces = this.length - this.locomotiveCost;
        int totalLocos = cardToSpend.getOrDefault(CardColour.LOCOMOTIVE, 0);
        int nonLocoTotal = provided - totalLocos;

        int maxLocosForIcons = Math.min(totalLocos, this.locomotiveCost);
        for (int locosForIcons = 0; locosForIcons <= maxLocosForIcons; locosForIcons++) {
            int iconDeficit = this.locomotiveCost - locosForIcons;
            int subCardsNeeded = iconDeficit * SUBSTITUTION_RATE;

            if (nonLocoTotal < subCardsNeeded) continue;

            int nonLocoForColour = nonLocoTotal - subCardsNeeded;
            int locoForColour = totalLocos - locosForIcons;

            if (nonLocoForColour + locoForColour != colourSpaces) continue;

            if (tryColourSpaceAllocations(cardToSpend, nonLocoForColour, locoForColour, colourSpaces)) {
                return;
            }
        }

        throw diagnoseFailure(cardToSpend, totalLocos, nonLocoTotal, colourSpaces);
    }

    /**
     * Pick the most relevant failure reason. If the player can't even cover the
     * locomotive icons (with the 3-for-1 substitution as a fallback), it's a
     * locomotive shortage; otherwise it's a colour-space payment issue.
     */
    private ClaimRouteException diagnoseFailure(Map<CardColour, Integer> cardToSpend,
                                                int totalLocos,
                                                int nonLocoTotal,
                                                int colourSpaces) {
        int substitutableLocos = nonLocoTotal / SUBSTITUTION_RATE;
        int locoCoverage = totalLocos + substitutableLocos;
        if (locoCoverage < this.locomotiveCost) {
            return new InsufficientLocomotiveException(this.locomotiveCost - locoCoverage);
        }
        int provided4Colour = cardToSpend.getOrDefault(this.colour, 0);
        return colourRule.describeColourShortfall(colourSpaces, this.colour, provided4Colour);
    }

    @Override
    protected void initRenderer() {
        int solidSpaces = length - locomotiveCost;
        rendererMap.put(new FerrySpaceRenderer(), locomotiveCost);
        rendererMap.put(new SolidSpaceRenderer(), solidSpaces);
    }

    /**
     * Probe each candidate colour-space payment. If the rule is fixed-colour
     * only one candidate will pass; if wild, any single non-locomotive colour
     * with enough cards is acceptable.
     */
    private boolean tryColourSpaceAllocations(Map<CardColour, Integer> cardToSpend,
                                              int nonLocoForColour,
                                              int locoForColour,
                                              int colourSpaces) {
        if (nonLocoForColour == 0) {
            return colourRule.canPayColourSpaces(
                    locoOnly(locoForColour), this.colour, colourSpaces);
        }

        for (Map.Entry<CardColour, Integer> e : cardToSpend.entrySet()) {
            if (e.getKey() == CardColour.LOCOMOTIVE) continue;
            if (e.getValue() < nonLocoForColour) continue;

            Map<CardColour, Integer> trial = new EnumMap<>(CardColour.class);
            trial.put(e.getKey(), nonLocoForColour);
            if (locoForColour > 0) trial.put(CardColour.LOCOMOTIVE, locoForColour);

            if (colourRule.canPayColourSpaces(trial, this.colour, colourSpaces)) {
                return true;
            }
        }
        return false;
    }

    private Map<CardColour, Integer> locoOnly(int locoCount) {
        Map<CardColour, Integer> map = new EnumMap<>(CardColour.class);
        if (locoCount > 0) map.put(CardColour.LOCOMOTIVE, locoCount);
        return map;
    }
}