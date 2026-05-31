package board;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

/**
 * Converts JSON map data into Route instances grouped by Connection.
 *
 * The parser delegates the per-subtype construction to each Route subclass's
 * static factory method, looked up from a string-keyed registry.
 * Adding a new route subtype is one new line in registerRoute()
 */
public class RouteJSONParser {

    private final Function<String, City> cityLookup;
    private final Map<String, RouteJsonFactory<? extends Route>> registry = new HashMap<>();

    /**
     * @param cityLookup resolves a city name to its {@link City} instance
     */
    public RouteJSONParser(Function<String, City> cityLookup) {
        this.cityLookup = cityLookup;
        registerRoute();
    }

    /**
     * Registers the per-type route factories. Adding a new route subtype is a
     * single new entry here.
     */
    private void registerRoute() {
        registry.put("normal", NormalRoute::fromJson);
        registry.put("ferry", FerryRoute::fromJson);
    }

    /**
     * Parses an array of connection objects into a flat list of Route
     * instances. Routes that share a connection object in JSON share a single
     * Connection instance.
     *
     * Connection JSON shape:
     * <pre>
     * { "city1": "...", "city2": "...",
     *   "routes": [ { "type": "...", ... }, ... ] }
     * </pre>
     */
    public List<Route> parseConnections(JSONArray connections) {
        List<Route> all = new ArrayList<>();
        for (int i = 0; i < connections.length(); i++) {
            JSONObject conn = connections.getJSONObject(i);
            City a = cityLookup.apply(conn.getString("city1"));
            City b = cityLookup.apply(conn.getString("city2"));
            JSONArray routesJson = conn.getJSONArray("routes");

            List<Route> connectionRoutes = new ArrayList<>();
            for (int j = 0; j < routesJson.length(); j++) {
                connectionRoutes.add(parseOne(routesJson.getJSONObject(j), a, b));
            }

            Connection connection = new Connection(a, b, connectionRoutes);
            for (Route r : connectionRoutes) {
                r.setConnection(connection);
            }
            all.addAll(connectionRoutes);
        }
        return all;
    }

    /**
     * Builds one route from its JSON object by dispatching to the factory
     * registered for its {@code "type"}.
     *
     * @param routeJson JSON object for a single route
     * @param a         first city endpoint
     * @param b         second city endpoint
     * @return the parsed route
     * @throws IllegalArgumentException if the route type is unknown
     */
    private Route parseOne(JSONObject routeJson, City a, City b) {
        String type = routeJson.getString("type");
        RouteJsonFactory<? extends Route> factory = registry.get(type);
        if (factory == null) {
            throw new IllegalArgumentException("Unknown route type: " + type);
        }
        return factory.fromJson(routeJson, a, b);
    }
}
