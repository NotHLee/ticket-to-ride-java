package board;

import actors.Player;
import enums.CardColour;

import java.util.Map;

public class ColourRoute extends Route{

    // take in player count here
    public ColourRoute(City city1, City city2, int length, CardColour colour, Boolean wild) {
        super(city1, city2, length, colour, wild);

    }

    @Override
    public boolean canClaim(Player player, Map<CardColour,Integer> cardToSpend, int playerCount) {
        // check if the player have enough cards go through car to spend
        // first check if the total amount of cards in the card to spend is the same as the route it wants to claim
        // then check get the colour from the hash map and also get the wild card coolour if u get and adds up to the route
        // then pass

        // needs the card

        // check if the player previous claim before this route
        if (!super.canClaim(player,cardToSpend, playerCount))return false;

        int owned = cardToSpend.getOrDefault(getColour(),0);
        int wild = cardToSpend.getOrDefault(CardColour.GREY,0);

        int cardClaim = owned + wild;
        if (cardClaim != getLength())return false;

        return true;



    }



}
