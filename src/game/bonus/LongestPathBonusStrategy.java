package bonus;

import actors.Player;
import board.City;
import board.Route;

import java.util.*;

/**
 * Awards bonus points to the player with the longest continuous path of claimed routes.
 * If multiple players tie for longest path, they all receive the bonus.
 *
 * @author Hao Yang
 */
public class LongestPathBonusStrategy implements EndGameBonusStrategy {

    private static final int LONGEST_PATH_BONUS = 10;

    public LongestPathBonusStrategy() {
    }

    /**
     * Calculates longest-path bonus points for the players.
     *
     * @param players the players to score
     * @return map of players to their longest path bonus points
     */
    @Override
    public Map<Player, Integer> calculateBonus(List<Player> players) {
        int maxLength = 0;
        List<Player> winners = new ArrayList<>();

        for (Player player : players) {
            int length = findLongestPath(player.getClaimedRoutes());

            if (length > maxLength) {
                maxLength = length;
                winners.clear();
                winners.add(player);
            } else if (length == maxLength) {
                winners.add(player);
            }
        }

        Map<Player, Integer> result = new HashMap<>();

        for (Player player : winners) {
            result.put(player, LONGEST_PATH_BONUS);
            player.setHasLongestPathBonus();
        }

        return result;
    }

    /**
     * Finds the longest continuous path length from the given routes.
     *
     * @param routes the claimed routes for a player
     * @return the maximum path length
     */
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

    /**
     * Depth-first search that computes the longest path from the current city.
     *
     * @param currentCity   current endpoint city
     * @param routes        available routes
     * @param visitedRoutes routes already traversed
     * @return longest path length from current city
     */
    private int dfs(City currentCity, List<Route> routes, Set<Route> visitedRoutes) {
        int maxLength = 0;

         for (Route route : routes) {

             // route not visited
             if (visitedRoutes.contains(route)) continue;

             // route connects to current city
             if (route.getCity1().equals(currentCity) || route.getCity2().equals(currentCity)) {

                 // mark route as visited
                 visitedRoutes.add(route);

                 // move to next city
                 City nextCity = route.getCity1().equals(currentCity) ? route.getCity2() : route.getCity1();

                 int length = route.getLength() + dfs(nextCity, routes, visitedRoutes);

                 maxLength = Math.max(maxLength, length);

                 visitedRoutes.remove(route);
             }

         }

        return maxLength;
    }
}
