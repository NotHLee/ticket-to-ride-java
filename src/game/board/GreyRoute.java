package board;

import actors.Player;
import enums.CardColour;

import java.util.HashMap;
import java.util.Map;

public class GreyRoute extends Route{

    public GreyRoute(City city1, City city2, int length, CardColour colour, Boolean wild) {
        super(city1, city2, length, colour, wild);


    }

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
