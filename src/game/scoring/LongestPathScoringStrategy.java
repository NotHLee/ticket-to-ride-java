package scoring;

import actors.Player;
import board.BoardMap;
import board.City;
import board.Route;

import java.util.*;

/**
 * Awards bonus points to the player with the longest continuous path of claimed routes.
 *
 * @author Hao Yang
 */
public class LongestPathScoringStrategy implements ScoringStrategy {

    private final BoardMap map;

    public LongestPathScoringStrategy(BoardMap map) {
        this.map = map;
    }

    public final static int LONGEST_PATH_BONUS = 10;

    // TODO: implement logic
    // 1. calculate each player's longest path length
    // 2. get the player with largest longest path length
    // 3. return 10 points to player
    @Override
    public Map<Player, Integer> calculateScores(List<Player> players) {

        // calculate each player's longest path length
        int maxLength = 0;

        List<Player> winners = new ArrayList<>(); // winner list

        for (Player player : players) {
            int length = findLongestPath(player.getClaimedRoutes()); // find longest path length of each player

            if (length > maxLength) {
                maxLength = length;
                winners.clear();
                winners.add(player);

            } else if (length == maxLength) { // players have same longest path length
                winners.add(player);
            }
        }

        Map<Player, Integer> result = new HashMap<>();

        for  (Player player : winners) {
            result.put(player, LONGEST_PATH_BONUS);
        }

        return result;
    }


    private int findLongestPath(List<Route> routes) {
        int maxLength = 0;

        Set<City> cities = new HashSet<>();

        for (Route route : routes) {
            cities.add(route.getCity1());
            cities.add(route.getCity2());
        }

        for (City city : cities) {
            maxLength = Math.max(maxLength, dfs(city, routes, new HashSet<>()));
        }

        return maxLength;
    }

    private int dfs (City currentCity, List<Route> routes, Set<Route> visitedRoutes) {

        int maxLength = 0;

         for (Route route : routes) {

             // route not visited
             if (!visitedRoutes.contains(route)) {

                 // route connects to current city
                 if (route.getCity1().equals(currentCity) || route.getCity2().equals(currentCity)) {

                     // mark route as visited
                     Set<Route> newVisitedRoutes = new HashSet<>(visitedRoutes);
                     newVisitedRoutes.add(route);

                     // move to next city
                     City nextCity = route.getCity1().equals(currentCity) ? route.getCity2() : route.getCity1();

                     int length = route.getLength() + dfs(nextCity, routes, newVisitedRoutes);

                     maxLength = Math.max(maxLength, length);
                 }
             }
         }

         return maxLength;
    }

}
