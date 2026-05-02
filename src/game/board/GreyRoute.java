package board;

import actors.Player;
import enums.CardColour;

import java.util.HashMap;
import java.util.Map;

/**
 * a class represent a Grey Route
 * @author Lim Lay Ean
 */
public class GreyRoute extends Route{
    /**
     * constructor for grey route
     * @param city1
     * @param city2
     * @param length length of the route
     * @param colour colour of the route
     */
    public GreyRoute(City city1, City city2, int length, CardColour colour) {
        super(city1, city2, length, colour);


    }

    /**
     * validated if the player can claim this route with the cards it has
     * @param player player claiming the route
     * @param cardToSpend card use to claim the route
     * @param playerCount number of player in the game
     * @return boolean
     */
    @Override
    public boolean canClaim(Player player, Map<CardColour, Integer> cardToSpend, int playerCount) {

        // check if the player previous claim before this route
        if (!super.canClaim(player,cardToSpend, playerCount))return false;
        Map<CardColour, Integer> noWild = new HashMap<>(cardToSpend);
        noWild.remove(CardColour.LOCOMOTIVE);
        int wildCard = cardToSpend.getOrDefault(CardColour.LOCOMOTIVE,0);
        int colourType = 0;
        for (CardColour color: noWild.keySet()){
            if (noWild.get(color)>0){
                colourType++;

            }
        }
        // cannot claim a route with more than one colour
        if (colourType>1) return false;
        if (colourType == 0){
            return wildCard== getLength();
        }


        for (CardColour colour: noWild.keySet()){
            int amount = noWild.get(colour);
            if(wildCard+amount == getLength()) return true;
        }

        return false;
    }
}
