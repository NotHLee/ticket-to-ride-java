package factory;

import board.BoardMap;
import board.City;
import board.Route;
import board.RouteJSONParser;
import cards.DestinationTicketCard;
import enums.CardColour;
import org.json.JSONArray;
import org.json.JSONObject;
import org.json.JSONTokener;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

/**
 * Loads a {@link MapConfig} from a JSON resource on the classpath. The JSON
 * carries cities, connections, deck composition, ticket list and per-map
 * constants
 */
public class MapConfigLoader {

    /**
     * Loads and parses a map JSON resource into a {@link MapConfig}.
     *
     * @param resourcePath classpath path, e.g. {@code "/maps/london.json"}
     * @return the populated MapConfig
     */
    public MapConfig load(String resourcePath) {
        JSONObject root = readJson(resourcePath);

        Map<String, City> cityMap = parseCities(root.getJSONArray("cities"));
        Function<String, City> cityLookup = name -> {
            City c = cityMap.get(name);
            if (c == null) throw new IllegalArgumentException("Unknown city: " + name);
            return c;
        };

        ArrayList<City> cities = new ArrayList<>(cityMap.values());
        ArrayList<Route> routes = new ArrayList<>(
                new RouteJSONParser(cityLookup).parseConnections(root.getJSONArray("connections")));
        BoardMap boardMap = new BoardMap(cities, routes);

        List<DestinationTicketCard> tickets = parseTickets(root.getJSONArray("destinationTickets"), cityLookup);

        return new MapConfig(
                boardMap,
                root.getInt("trainPerPlayer"),
                root.getInt("initialTrainDraw"),
                root.getInt("initialDestDraw"),
                root.getInt("initialDestMin"),
                root.getInt("initialDestMax"),
                parseTrainDeck(root.getJSONObject("trainDeck")),
                tickets
        );
    }

    private JSONObject readJson(String resourcePath) {
        try (InputStream in = MapConfigLoader.class.getResourceAsStream(resourcePath)) {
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

    private List<DestinationTicketCard> parseTickets(JSONArray arr, Function<String, City> lookup) {
        List<DestinationTicketCard> tickets = new ArrayList<>();
        for (int i = 0; i < arr.length(); i++) {
            tickets.add(DestinationTicketCard.fromJson(arr.getJSONObject(i), lookup));
        }
        return tickets;
    }

    private MapConfig.TrainDeckSpec parseTrainDeck(JSONObject obj) {
        int perColor = obj.getInt("perColorAmount");
        int locos = obj.getInt("locomotiveAmount");
        JSONArray coloursArr = obj.getJSONArray("colours");
        List<CardColour> colours = new ArrayList<>(coloursArr.length());
        for (int i = 0; i < coloursArr.length(); i++) {
            colours.add(CardColour.valueOf(coloursArr.getString(i)));
        }
        return new MapConfig.TrainDeckSpec(perColor, locos, colours);
    }
}
