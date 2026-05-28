package factory;

/**
 * One selectable entry in the start-screen map dropdown.
 * Pairs a UI label with the classpath path to the map JSON.
 */
public record MapOption(String name, String mapResource) {
    @Override
    public String toString() {
        return name;
    }
}
