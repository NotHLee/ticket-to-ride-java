package board;

import org.json.JSONArray;
import org.json.JSONObject;
import org.json.JSONTokener;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/**
 * Loads a BoardMap definition from a JSON resource on the classpath.
 *
 * Expected JSON shape:
 * <pre>
 * {
 *   "cities": [ { "name": "...", "x": 0, "y": 0 }, ... ],
 *   "connections": [
 *     { "city1": "...", "city2": "...",
 *       "routes": [ { "type": "normal|ferry", ... }, ... ] }
 *   ]
 * }
 * </pre>
 */
public class BoardMapLoader {

    /**
     * Loads a BoardMap from a classpath resource path (e.g. "/maps/london.json").
     */
    public BoardMap load(String resourcePath) {
        JSONObject root = readJson(resourcePath);

        Map<String, City> cityMap = parseCities(root.getJSONArray("cities"));
        ArrayList<City> cities = new ArrayList<>(cityMap.values());

        RouteJSONParser parser = new RouteJSONParser(name -> {
            City c = cityMap.get(name);
            if (c == null) throw new IllegalArgumentException("Unknown city: " + name);
            return c;
        });
        ArrayList<Route> routes = new ArrayList<>(parser.parseConnections(root.getJSONArray("connections")));

        return new BoardMap(cities, routes);
    }

    private JSONObject readJson(String resourcePath) {
        try (InputStream in = BoardMapLoader.class.getResourceAsStream(resourcePath)) {
            if (in == null) {
                throw new IllegalArgumentException("Map resource not found on classpath: " + resourcePath);
            }
            return new JSONObject(new JSONTokener(in));
        } catch (java.io.IOException e) {
            throw new RuntimeException("Failed to read map resource: " + resourcePath, e);
        }
    }

    private Map<String, City> parseCities(JSONArray arr) {
        Map<String, City> map = new HashMap<>();
        for (int i = 0; i < arr.length(); i++) {
            JSONObject c = arr.getJSONObject(i);
            String name = c.getString("name");
            map.put(name, new City(c.getInt("x"), c.getInt("y"), name));
        }
        return map;
    }
}
