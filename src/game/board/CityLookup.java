package board;

/**
 * Resolves a city by its name. Used by RouteJSONParser to convert
 * the string city references in JSON into the City instances
 */
@FunctionalInterface
public interface CityLookup {
    City get(String name);
}
