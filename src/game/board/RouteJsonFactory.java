package board;

import org.json.JSONObject;

/**
 * Each Route subclass exposes a static factory method matching this
 * signature and registers it with {@link RouteJSONParser}.
 * Generic so the parser preserves the concrete subtype without casts,
 * and so adding a new subtype is a one-line registry entry.
 */
@FunctionalInterface
public interface RouteJsonFactory<R extends Route> {
    R fromJson(JSONObject routeJson, City city1, City city2);
}
